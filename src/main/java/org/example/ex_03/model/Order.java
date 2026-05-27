package org.example.ex_03.model;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Order {

    private Long id;
    private String customerName;
    private String product;
    private Integer quantity;
    private Double totalAmount;

}