package org.example.ex_03.service;

import org.example.ex_03.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setup(){

        orderService=
                new OrderService();

        orderService.add(
                new Order(
                        null,
                        "Huy",
                        "Laptop",
                        2,
                        3000.0
                )
        );
    }


    @Test
    void getAllOrders_ReturnNonEmptyList(){

        assertFalse(
                orderService
                        .getAll()
                        .isEmpty()
        );
    }


    @Test
    void getOrderById_Found(){

        Order order=
                orderService.getById(1L);

        assertEquals(
                "Laptop",
                order.getProduct()
        );
    }


    @Test
    void getOrderById_NotFound_ThrowException(){

        assertThrows(
                RuntimeException.class,
                ()->orderService.getById(
                        100L
                )
        );
    }


    @Test
    void addOrder_Success(){

        Order order=
                orderService.add(
                        new Order(
                                null,
                                "Nam",
                                "Phone",
                                1,
                                500.0
                        )
                );

        assertNotNull(
                order.getId()
        );
    }


    @Test
    void updateOrder_Success(){

        Order update=
                new Order(
                        null,
                        "Huy",
                        "Mouse",
                        3,
                        200.0
                );

        Order result=
                orderService.update(
                        1L,
                        update
                );

        assertEquals(
                "Mouse",
                result.getProduct()
        );
    }


    @Test
    void deleteOrder_RemovesElement(){

        int before=
                orderService
                        .getAll()
                        .size();

        orderService.delete(
                1L
        );

        int after=
                orderService
                        .getAll()
                        .size();

        assertEquals(
                before-1,
                after
        );
    }

}