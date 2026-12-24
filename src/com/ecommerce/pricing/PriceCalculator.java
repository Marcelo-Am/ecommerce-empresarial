package com.ecommerce.pricing;

public class PriceCalculator {

    public static int calculoSubtotal(int precioU, int cantidad){
        if (precioU > 0 && cantidad > 0){
            return precioU * cantidad;
        }else {
            return 0;
        }
    }
}
