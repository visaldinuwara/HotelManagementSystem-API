package org.example.controller;


import org.example.model.DTO.RoomDTO;
import org.example.service.RoomService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@ResponseBody
@RequestMapping("Room")
public class RoomController {

    //http://localhost:8080/Room/getAll
    @GetMapping("/getAll")
    public RoomDTO getAllRooms() {
        return new RoomDTO("R001", "Single Room", 8500.00, "Comfortable single bed with AC", "Available");
    }

    //http://localhost:8080/Room/RAll
    @GetMapping("RAll")
    public List<RoomDTO> RgetAll() {
        RoomService roomService = new RoomService();
        return roomService.Rgetall();
    }

    // http://localhost:8080/Room/save
    @PostMapping("/save")
    public void saveRoom(@RequestBody RoomDTO room) {
        System.out.println("Room Saved: " + room);
    }
}
