package org.example.model.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class RoomDTO {
    private String id;
    private String roomType;
    private double pricePerNight;
    private String description;
    private String roomStatus;

}
