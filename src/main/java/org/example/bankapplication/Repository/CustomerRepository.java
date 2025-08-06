package org.example.bankapplication.Repository;

import org.example.bankapplication.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    @Query(value = "select customer from Customer customer where customer.mobileNumber = :mobileNumber")
    Optional<Customer> findByCustomerId(long mobileNumber);

    @Query(value = "select customer from Customer customer")
    List<Customer> findAll();

    @Modifying
    @Query("DELETE FROM Customer c WHERE c.mobileNumber = :mobileNumber")
    void deleteByCustomerId(@Param("mobileNumber") Long mobileNumber);

}
