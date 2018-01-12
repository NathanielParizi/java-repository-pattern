public class PatternTest extends RepositoryExample {
    public static void main(String[] args) throws Exception {
        Orders orders = new MemoryOrders();
        assert !orders.find(1).isPresent();
        orders.save(new Order(1, "first")); orders.save(new Order(1, "updated"));
        assert orders.find(1).get().item.equals("updated");
        System.out.println("Tests passed");
    }
}
