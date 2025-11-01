package org.example.model.DTO;

import lombok.*;

@ToString
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CustomerDTO {
    private String cust_id;
    private String name;
    private String address;
    private double salary;

}
