package com.example.lesson1_2.models;

import com.example.lesson1_2.enums.OrderStatus;
import com.example.lesson1_2.events.OrderCreatedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component("Order")
public class Order {
    private final int id;
    @Autowired
    private ApplicationEventPublisher eventPublisher;
    private final String customer;
    private List<String> products;
    private int sum;
    private LocalDateTime deliveringTime;
    private OrderStatus status;
    private final LocalDateTime createdOn;

    public Order() {

    }

    public Order(int id, String customer, List<String> products, int sum, OrderStatus status, LocalDateTime createdOn) {
        this.id = id;
        this.customer = customer;
        this.products = products;
        this.sum = sum;
        this.status = OrderStatus.NEW;
        this.createdOn = LocalDateTime.now();
        eventPublisher.publishEvent(new OrderCreatedEvent(this, this));
    }

    public Order(Order order) {
        this.id = order.getId();
        this.customer = order.getCustomer();
        this.products = List.copyOf(order.getProducts());
        this.sum = order.getSum();
        this.deliveringTime = order.getDeliveringTime();
        this.status = order.getStatus();
        this.createdOn = LocalDateTime.now();
        eventPublisher.publishEvent(new OrderCreatedEvent(this, this));
    }

    public int getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public List<String> getProducts() {
        return products;
    }

    public void setProducts(List<String> products) {
        this.products = products;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public LocalDateTime getDeliveringTime() {
        return deliveringTime;
    }

    public void setDeliveringTime(LocalDateTime time) {
        this.deliveringTime = time;
    }

    @Override
    public String toString() {
        return "Order{" +
                "customer='" + customer + '\'' +
                ", products=" + products +
                ", sum=" + sum +
                ", deliveringTime=" + deliveringTime +
                ", status=" + status +
                ", createdOn=" + createdOn +
                ", id=" + id +
                '}';
    }
}
