package com.lynmart.core;

public class CheckRules {
    private static void check(boolean valid, String name) {
        if (!valid) throw new AssertionError(name);
    }
    public static void main(String[] args) {
        check(Money.parse("25.000đ") == 25000, "Money input");
        check(Money.parse("-1") == -1, "Negative amount");
        check(Money.format(1250000).equals("1.250.000đ"), "Currency formatting");
        check(Money.percentOf(33335, 10) == 3333, "Rounding");
        check(Money.percentOf(5000, 120) == 5000, "Discount cap");
        check(OrderStatus.PENDING.canMoveTo(OrderStatus.DELIVERING), "Delivery");
        check(!OrderStatus.PENDING.canMoveTo(OrderStatus.DELIVERED), "Skipped step");
        check(!OrderStatus.CANCELLED.canMoveTo(OrderStatus.PENDING), "Cancelled order");
        check(!OrderStatus.DELIVERED.canMoveTo(OrderStatus.CANCELLED), "Completed order");
        System.out.println("PASS: 9 business rules");
    }
}
