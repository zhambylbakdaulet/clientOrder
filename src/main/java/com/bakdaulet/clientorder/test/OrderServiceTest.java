package com.bakdaulet.clientorder;

@SpringBootTest
public class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Test
    void testSaveOrder() {
        OrderPO order = new OrderPO();
        order.setCreator("JANA");
        order.setCreateTime(new Date());

        Cargo cargo1 = new Cargo();
        cargo1.setName("CAR armrest box");
        cargo1.setCategoryName("Accessories");
        cargo1.setQuantity(2);

        Cargo cargo2 = new Cargo();
        cargo2.setName("Steering wheel cover");
        cargo2.setCategoryName("Accessories");
        cargo2.setQuantity(1);

        order.setCargoList(List.of(cargo1, cargo2));

        OrderPO savedOrder = orderService.saveOrder(order);

        System.out.println("Saved Order ID: " + savedOrder.getId());
        assertNotNull(savedOrder.getId());
    }
}