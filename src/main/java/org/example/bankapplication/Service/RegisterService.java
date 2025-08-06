package org.example.bankapplication.Service;

import jakarta.transaction.Transactional;
import org.example.bankapplication.Entity.Customer;
import org.example.bankapplication.Model.RegisterResponse;
import org.example.bankapplication.Model.RegisterUser;
import org.example.bankapplication.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class RegisterService {
    @Autowired
    private CustomerRepository customerRepository;

    public RegisterResponse addUser(RegisterUser registerUser) throws Exception {
        RegisterResponse registerResponse = new RegisterResponse();
        Optional<Customer> optionalData = customerRepository.findByCustomerId(registerUser.getMobileNumber());
        if (!optionalData.isPresent()) {
            customerMapping(registerUser);
            registerResponse.setResponse("registered Successfully");
        } else {
            throw new Exception("User already exists");
        }
        return registerResponse;
    }

    private void customerMapping(RegisterUser registerUser) {
        Customer customer = new Customer();
        customer.setName(registerUser.getName());
        customer.setEmail(registerUser.getEmail());
        customer.setCustomerId(registerUser.getCustomerId());
        customer.setBalance(registerUser.getBalance());
        customer.setCreditCardNumber(registerUser.getCreditCardNumber());
        customer.setMobileNumber(registerUser.getMobileNumber());
        customerRepository.save(customer);
    }


    public RegisterResponse fetchBalance(Long mobileNumber) {
        RegisterResponse registerResponse = new RegisterResponse();
        Optional<Customer> optionalData = customerRepository.findByCustomerId(mobileNumber);
        optionalData.ifPresent(customer -> registerResponse.setResponse("fetched balance successfully :" + customer.getBalance()));
        return registerResponse;
    }

    public List<RegisterUser> fetchAllCustomers() {
        List<RegisterUser> list = new ArrayList<>();
        List<Customer> customerList = customerRepository.findAll();
        customerList.forEach(customer -> {
            RegisterUser customer1= new RegisterUser();
            customer1.setCustomerId(customer.getCustomerId());
            customer1.setName(customer.getName());
            customer1.setEmail(customer.getEmail());
            customer1.setBalance(customer.getBalance());
            customer1.setCreditCardNumber(customer.getCreditCardNumber());
            list.add(customer1);
        });
        return list;
    }

    @Transactional
    public String deleteCustomer(Long mobileNumber) {
        Optional<Customer> optionalData = customerRepository.findByCustomerId(mobileNumber);
        optionalData.ifPresent(deleteCustomer -> customerRepository.deleteByCustomerId(mobileNumber));
        return "Customer deleted successfully";
    }
}
