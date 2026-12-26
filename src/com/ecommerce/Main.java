package com.ecommerce;
import com.ecommerce.pricing.PriceCalculator;
import com.ecommerce.format.AmountFormat;

public class Main {
    public static void main(String[] args) {
        System.out.println("E-Commerce inicializado");

        int subtotal1 = PriceCalculator.calculoSubtotal(2499,4);
        int subtotal2 = PriceCalculator.calculoSubtotal(0,6);

        System.out.println("Subtotal 1: " + AmountFormat.formatearSoles(subtotal1));
        System.out.println("Subtotal 2: " + AmountFormat.formatearSoles(subtotal2));
    }
}