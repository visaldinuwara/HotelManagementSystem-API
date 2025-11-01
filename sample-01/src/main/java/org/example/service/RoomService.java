package org.example.service;

import org.example.model.DTO.RoomDTO;
import java.util.ArrayList;
import java.util.List;

public class RoomService {

    public List<RoomDTO> Rgetall(){

        List<RoomDTO> Room = new ArrayList<>();

        Room.add(new RoomDTO("R001", "Kasun R", 25, "990123456V", "0711234567"));
        Room.add(new RoomDTO("R002", "Nimali R", 22, "200011223V", "0779876543"));
        Room.add(new RoomDTO("R003", "Tharindu R", 28, "981234567V", "0755554321"));

        System.out.println("CService");

        return Room;

    }
}
