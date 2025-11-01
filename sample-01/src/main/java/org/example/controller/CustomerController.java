package org.example.controller;

import org.example.model.DTO.CustomerDTO;
import org.example.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("customers") //localhost:8080/customers
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public CustomerDTO getCustomer() {
        return new CustomerDTO("C001", "Chamod", "Kurunegala", 100000.0);
    }

    @GetMapping("all")
    public List<CustomerDTO> getAll() {
        return customerService.getAll();
    }

    @GetMapping("{id}")
    public ResponseEntity<CustomerDTO> searchCustomer(@PathVariable String id) {
        CustomerDTO customer = customerService.searchCustomer(id);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/add")
    public ResponseEntity<String> addCustomer(@RequestBody CustomerDTO customerDTO) {
        boolean added = customerService.addCustomer(customerDTO);
        if (added) {
            return ResponseEntity.ok("Customer added successfully!");
        } else {
            return ResponseEntity.internalServerError().body("Failed to add customer.");
        }
    }

    @PutMapping("update/{id}")
    public ResponseEntity<String> updateCustomer(@PathVariable String id, @RequestBody CustomerDTO customerDTO) {
        boolean updated = customerService.updateCustomer(id, customerDTO);
        if (updated) {
            return ResponseEntity.ok("Customer updated successfully!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable String id) {
        boolean deleted = customerService.deleteCustomer(id);
        if (deleted) {
            return ResponseEntity.ok("Customer deleted successfully!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
