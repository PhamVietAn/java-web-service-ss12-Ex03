package org.example.ex_03.service;
import org.example.ex_03.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private List<Order> orders=new ArrayList<>();

    private Long currentId=1L;

    public List<Order> getAll(){

        return orders;
    }

    public Order getById(Long id){

        return orders.stream()
                .filter(o->o.getId().equals(id))
                .findFirst()
                .orElseThrow(
                        ()->new RuntimeException(
                                "Order not found"
                        )
                );
    }

    public Order add(Order order){

        order.setId(currentId++);

        orders.add(order);

        return order;
    }

    public Order update(
            Long id,
            Order newOrder
    ){

        Order old=getById(id);

        old.setCustomerName(
                newOrder.getCustomerName()
        );

        old.setProduct(
                newOrder.getProduct()
        );

        old.setQuantity(
                newOrder.getQuantity()
        );

        old.setTotalAmount(
                newOrder.getTotalAmount()
        );

        return old;
    }

    public void delete(Long id){

        orders.remove(getById(id));
    }

}
