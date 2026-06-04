package com.supermarket.pricing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.supermarket.model.*;

import static org.junit.jupiter.api.Assertions.*;

public class BillCalculatorTest {

    private BillCalculator billCalculator;
    private PricingPolicy pricingPolicy;
    
    private Category fruits;
    private Category dairy;
    
    private Item apple;
    private Item milk;
    private Cart cart;

    @BeforeEach
    public void setUp() {
        pricingPolicy = new PricingPolicy();
        billCalculator = new BillCalculator(pricingPolicy);

        fruits = new Category("Fruits");
        dairy = new Category("Dairy");

        apple = new Item("Apple", fruits, 2.0, 0.2);  
        milk = new Item("Milk", dairy, 1.5, 1.0); 

        cart = new Cart();
    }

    @Test
    public void testBillNoDiscounts() {
        Customer customer = new Customer("Alice", "Smith");
        customer.setPlan(new NormalPlan());

        cart.addItem(apple, 2);
        cart.addItem(milk, 2);

        double finalBill = billCalculator.computeFinalBill(cart, customer);

        assertEquals(7.0, finalBill, 0.001);
    }

    @Test
    public void testBillCategoryDiscount() {
        Customer customer = new Customer("Alice", "Smith");
        customer.setPlan(new NormalPlan());

        pricingPolicy.setCategoryDiscount(fruits, 10.0);

        cart.addItem(apple, 10);

        double finalBill = billCalculator.computeFinalBill(cart, customer);

        assertEquals(18.0, finalBill, 0.001);
    }

    @Test
    public void testBillPrimePlanBelow() {
        Customer customer = new Customer("Alice", "Smith");
        customer.setPlan(new PrimePlan());

        cart.addItem(milk, 10);

        double finalBill = billCalculator.computeFinalBill(cart, customer);

        assertEquals(15.0, finalBill, 0.001);
    }

    @Test
    public void testBillPrimePlanAbove() {
        Customer customer = new Customer("Alice", "Smith");
        customer.setPlan(new PrimePlan());

        cart.addItem(milk, 40);

        double finalBill = billCalculator.computeFinalBill(cart, customer);

        assertEquals(48.0, finalBill, 0.001);
    }

    @Test
    public void testBillPlatinumPlan() {
        Customer customer = new Customer("Alice", "Smith");
        customer.setPlan(new PlatinumPlan());

        cart.addItem(apple, 10);

        double finalBill = billCalculator.computeFinalBill(cart, customer);

        assertEquals(14.0, finalBill, 0.001);
    }

    @Test
    public void testBillCumulativeDiscounts() {
        Customer customer = new Customer("Alice", "Smith");
        customer.setPlan(new PlatinumPlan());

        pricingPolicy.setCategoryDiscount(dairy, 20.0);

        cart.addItem(milk, 10);

        double finalBill = billCalculator.computeFinalBill(cart, customer);

        assertEquals(8.40, finalBill, 0.001);
    }

    @Test
    public void testBillWithNullParameters() {
        Customer customer = new Customer("Ghost", "User");
        
        assertEquals(0.0, billCalculator.computeFinalBill(null, customer), 0.001);
        assertEquals(0.0, billCalculator.computeFinalBill(cart, null), 0.001);
    }
}