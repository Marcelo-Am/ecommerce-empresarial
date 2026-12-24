package com.ecommerce;
import com.ecommerce.pricing.PriceCalculator;

public class Main {
    public static void main(String[] args) {
        System.out.println("E-Commerce inicializado");

        System.out.println("Subtotal 1: S/" + (PriceCalculator.calculoSubtotal(10, 3)/100.00));
        System.out.println("Subtotal 2: S/" + (PriceCalculator.calculoSubtotal(0, 3)/100.00));
    }
}