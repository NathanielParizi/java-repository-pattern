import java.util.*;

public class RepositoryExample {
    static final class Order {
        final int id;
        final String item;
        Order(int id, String item) { this.id = id; this.item = item; }
    }
    interface Orders {
        void save(Order order);
        Optional<Order> find(int id);
    }
    static class MemoryOrders implements Orders {
        private final Map<Integer,Order> records = new HashMap<>();
        public void save(Order order) { records.put(order.id, order); }
        public Optional<Order> find(int id) { return Optional.ofNullable(records.get(id)); }
    }

    public static void main(String[] args) throws Exception {
        Orders orders = new MemoryOrders();
        orders.save(new Order(1, "book"));
        System.out.println(orders.find(1).get().item);
    }
}
