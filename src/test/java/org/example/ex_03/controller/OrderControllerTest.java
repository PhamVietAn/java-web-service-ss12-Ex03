package org.example.ex_03.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.ex_03.model.Order;
import org.example.ex_03.service.OrderService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void getAllOrders() throws Exception {

        when(orderService.getAll())
                .thenReturn(
                        List.of(
                                new Order(
                                        1L,
                                        "Huy",
                                        "Laptop",
                                        2,
                                        3000.0
                                )
                        )
                );

        mockMvc.perform(
                        get("/api/orders")
                )
                .andExpect(
                        status().isOk()
                )
                .andExpect(
                        jsonPath("$").isArray()
                );
    }


    @Test
    void getOrderById_Found() throws Exception {

        when(orderService.getById(1L))
                .thenReturn(
                        new Order(
                                1L,
                                "Huy",
                                "Laptop",
                                2,
                                3000.0
                        )
                );

        mockMvc.perform(
                        get("/api/orders/1")
                )
                .andExpect(
                        status().isOk()
                )
                .andExpect(
                        jsonPath("$.id").value(1)
                );
    }


    @Test
    void getOrderById_NotFound() throws Exception {

        when(orderService.getById(99L))
                .thenThrow(
                        new RuntimeException()
                );

        mockMvc.perform(
                        get("/api/orders/99")
                )
                .andExpect(
                        status().isNotFound()
                );
    }


    @Test
    void addOrder() throws Exception {

        Order order =
                new Order(
                        1L,
                        "Huy",
                        "Laptop",
                        2,
                        3000.0
                );

        when(
                orderService.add(
                        any()
                )
        )
                .thenReturn(order);

        mockMvc.perform(
                        post("/api/orders")
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(
                                        objectMapper
                                                .writeValueAsString(order)
                                )
                )
                .andExpect(
                        status().isCreated()
                )
                .andExpect(
                        jsonPath("$.id").exists()
                );
    }

}