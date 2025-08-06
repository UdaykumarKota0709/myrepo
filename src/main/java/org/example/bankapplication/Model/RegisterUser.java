package org.example.bankapplication.Model;

import lombok.Data;

@Data
public class RegisterUser {
    private String name;
    private String email;
    private String accountNumber;
    private String balance;
    private Long mobileNumber;
    private String creditCardNumber;
    private Long CustomerId;
}
