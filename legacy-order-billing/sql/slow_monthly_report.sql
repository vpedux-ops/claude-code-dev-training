-- Intentionally unoptimized query for Day 4 SQL Tuning Lab
-- Issues: SELECT *, function on indexed/filtered column UPPER(o.status), correlated subquery per row
SELECT
    o.*,
    c.full_name,
    c.tier,
    (SELECT COUNT(*) FROM order_items oi WHERE oi.order_id = o.order_id) AS item_count,
    (SELECT COALESCE(SUM(oi.quantity * oi.unit_price), 0) FROM order_items oi WHERE oi.order_id = o.order_id) AS raw_line_total
FROM orders o
JOIN customers c ON c.customer_id = o.customer_id
WHERE UPPER(o.status) = 'COMPLETED'
  AND EXTRACT(YEAR FROM o.created_at) = 2026
ORDER BY o.created_at DESC;
