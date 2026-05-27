package org.example.ex_03.controller;

import lombok.RequiredArgsConstructor;
import org.example.ex_03.model.Order;
import org.example.ex_03.service.OrderService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<?> getAll(){

        return ResponseEntity.ok(
                orderService.getAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable Long id
    ){

        try{

            return ResponseEntity.ok(
                    orderService.getById(id)
            );

        }catch(RuntimeException e){

            return ResponseEntity
                    .notFound()
                    .build();
        }

    }

    @PostMapping
    public ResponseEntity<?> add(
            @RequestBody Order order
    ){

        Order created=
                orderService.add(order);

        return ResponseEntity
                .created(
                        URI.create(
                                "/api/orders/"
                                        +created.getId()
                        )
                )
                .body(created);

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Order order
    ){

        try{

            Order updated=
                    orderService.update(
                            id,
                            order
                    );

            return ResponseEntity.ok(
                    updated
            );

        }catch(RuntimeException e){

            return ResponseEntity
                    .notFound()
                    .build();
        }

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id
    ){

        try{

            orderService.delete(id);

            return ResponseEntity
                    .noContent()
                    .build();

        }catch(RuntimeException e){

            return ResponseEntity
                    .notFound()
                    .build();
        }

    }
}