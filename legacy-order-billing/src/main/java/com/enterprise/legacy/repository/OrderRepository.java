package com.enterprise.legacy.repository;

import com.enterprise.legacy.config.DatabaseConfig;
import com.enterprise.legacy.model.Order;
import com.enterprise.legacy.model.OrderItem;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * DEBT HOTSPOT:
 * 1. Mixes in-memory store with raw JDBC Statement string concatenation (SQL injection risk).
 * 2. Simulated N+1 item lookup pattern inside findOrdersByStatus().
 */
public class OrderRepository {
    private final AtomicLong idGenerator = new AtomicLong(1000);
    private final Map<Long, Order> memoryStore = new ConcurrentHashMap<>();

    public Order save(Order order) {
        if (order.getOrderId() == 0) {
            order.setOrderId(idGenerator.incrementAndGet());
        }
        memoryStore.put(order.getOrderId(), order);
        return order;
    }

    public List<Order> findAll() {
        return new ArrayList<>(memoryStore.values());
    }

    public List<Order> findOrdersByStatusFromDb(String status) {
        List<Order> results = new ArrayList<>();
        // DEBT: String concatenation in SQL (vulnerable to SQL injection) + N+1 loop below
        String sql = "SELECT order_id, customer_id, total_amount, status FROM orders WHERE status = '" + status + "'";
        try (Connection conn = DatabaseConfig.openConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getLong("order_id"));
                o.setCustomerId(rs.getLong("customer_id"));
                o.setTotalAmount(rs.getBigDecimal("total_amount"));
                o.setStatus(rs.getString("status"));
                // N+1 anti-pattern: separate query per order row
                o.setItems(loadItemsForOrder(conn, o.getOrderId()));
                results.add(o);
            }
        } catch (Exception ignored) {
            // DEBT: Silent catch block swallows database connectivity errors!
        }
        return results;
    }

    private List<OrderItem> loadItemsForOrder(Connection conn, long orderId) {
        List<OrderItem> items = new ArrayList<>();
        String itemSql = "SELECT sku, quantity, unit_price FROM order_items WHERE order_id = " + orderId;
        try (Statement s = conn.createStatement(); ResultSet rs = s.executeQuery(itemSql)) {
            while (rs.next()) {
                items.add(new OrderItem(rs.getString("sku"), rs.getInt("quantity"), rs.getBigDecimal("unit_price")));
            }
        } catch (Exception ignored) {
            // Silent catch
        }
        return items;
    }
}
