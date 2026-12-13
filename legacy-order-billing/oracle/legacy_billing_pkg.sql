-- Legacy Oracle PL/SQL Billing Package (Target for Day 5 Migration Lab)
CREATE OR REPLACE PACKAGE PKG_LEGACY_BILLING AS
    PROCEDURE SP_SETTLE_PENDING_ORDERS(p_region IN VARCHAR2, p_limit IN NUMBER);
    FUNCTION FN_CALC_NET_PAYOUT(p_gross IN NUMBER, p_tier IN VARCHAR2) RETURN NUMBER;
END PKG_LEGACY_BILLING;
/

CREATE OR REPLACE PACKAGE BODY PKG_LEGACY_BILLING AS

    FUNCTION FN_CALC_NET_PAYOUT(p_gross IN NUMBER, p_tier IN VARCHAR2) RETURN NUMBER IS
        v_fee_rate NUMBER(5, 4);
    BEGIN
        v_fee_rate := DECODE(NVL(p_tier, 'STANDARD'),
                             'VIP',      0.0150,
                             'GOLD',     0.0225,
                             'STANDARD', 0.0300,
                             0.0350);
        RETURN ROUND(NVL(p_gross, 0) * (1 - v_fee_rate), 2);
    END FN_CALC_NET_PAYOUT;

    PROCEDURE SP_SETTLE_PENDING_ORDERS(p_region IN VARCHAR2, p_limit IN NUMBER) IS
    BEGIN
        INSERT INTO LEGACY_SETTLEMENTS (SETTLEMENT_ID, ORDER_ID, CUSTOMER_CODE, GROSS_AMT, FEE_AMT, NET_AMT, STATUS_CODE, SETTLED_ON)
        SELECT
            SEQ_LEGACY_INVOICE.NEXTVAL,
            o.order_id,
            'CUST-' || TO_CHAR(o.customer_id),
            o.total_amount,
            ROUND(o.total_amount * 0.025, 2),
            FN_CALC_NET_PAYOUT(o.total_amount, c.tier),
            'SETTLED',
            SYSDATE
        FROM orders o, customers c
        WHERE o.customer_id = c.customer_id(+)
          AND NVL(c.region, 'US-EAST') = p_region
          AND o.status = 'CREATED'
          AND ROWNUM <= NVL(p_limit, 100);
        COMMIT;
    END SP_SETTLE_PENDING_ORDERS;

END PKG_LEGACY_BILLING;
/
