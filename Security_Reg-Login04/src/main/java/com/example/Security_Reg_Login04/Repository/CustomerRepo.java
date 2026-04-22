package com.example.Security_Reg_Login04.Repository;

import com.example.Security_Reg_Login04.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends JpaRepository<Customer,Integer> {

    public  Customer findByEmail(String email);
}
