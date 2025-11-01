package org.example.service;

import org.example.model.DTO.CustomerDTO;
import org.example.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository = new CustomerRepository();

    public List<CustomerDTO> getAll() {
        List<CustomerDTO> customerList = new ArrayList<>();

        try {
            ResultSet all = customerRepository.getAll();
            while (all.next()) {
                customerList.add(new CustomerDTO(
                        all.getString("id"),
                        all.getString("name"),
                        all.getString("address"),
                        all.getDouble("salary")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return customerList;
    }

    public boolean addCustomer(CustomerDTO customerDTO) {
        try {
            return customerRepository.addCustomer(customerDTO);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public CustomerDTO searchCustomer(String id) {
        try {
            ResultSet rst = customerRepository.searchCustomer(id);
            if (rst.next()) {
                return new CustomerDTO(
                        rst.getString("id"),
                        rst.getString("name"),
                        rst.getString("address"),
                        rst.getDouble("salary")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean deleteCustomer(String id) {
        try {
            return customerRepository.deleteCustomer(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateCustomer(String id, CustomerDTO customerDTO) {
        try {
            return customerRepository.updateCustomer(id, customerDTO);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
