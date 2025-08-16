package com.example.lesson1_2.listeners;

import com.example.lesson1_2.events.OrderEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AnalyticsService {
    int sumOfOrders = 0;
    List<String> customers = new ArrayList<>();
    Map<String, Integer> boughtProducts = new HashMap<>();

    @EventListener
    public void analytic(OrderEvent event) {
        sumOfOrders += event.getOrder().getSum();
        customers.add(event.getOrder().getCustomer());

        List<String> products = event.getOrder().getProducts();
        for (String product : products) {
            if (boughtProducts.containsKey(product)) {
                boughtProducts.put(product, boughtProducts.get(product) + 1);
            } else {
                boughtProducts.put(product, 0);
            }
        }
    }

    @Override
    public String toString() {
        return "AnalyticsService{" +
                "sumOfOrders=" + sumOfOrders +
                ", customers=" + customers +
                ", boughtProducts=" + boughtProducts +
                '}';
    }
}
