package org.example.bankapplication.RestController;

import org.example.bankapplication.Model.RegisterResponse;
import org.example.bankapplication.Model.RegisterUser;
import org.example.bankapplication.Service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/application")
public class Controller {
    @Autowired
    private RegisterService registerService;
    @PostMapping("/register")
    public RegisterResponse newUser(@RequestBody RegisterUser registerUser) throws Exception {
        return registerService.addUser(registerUser);
    }

    @GetMapping("/fetch-balance")
    public RegisterResponse getBalance(@RequestParam Long mobileNumber) {
        return registerService.fetchBalance(mobileNumber);
    }

    @GetMapping("all-customers")
    public List<RegisterUser> getAllCustomers() {
        return registerService.fetchAllCustomers();
    }

    @DeleteMapping("delete-customer")
    public String deleteCustomer(@RequestParam Long mobileNumber) {
        return registerService.deleteCustomer(mobileNumber);
    }
}
