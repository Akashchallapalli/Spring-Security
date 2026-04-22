package com.example.Security_Reg_Login04.Controller;

import com.example.Security_Reg_Login04.Entity.Customer;
import com.example.Security_Reg_Login04.Repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerRestController {

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/Login")
    public ResponseEntity<String> LoginCheck(@RequestBody Customer customer){

        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(customer.getEmail(),customer.getPwd());
        Authentication authentication = authenticationManager.authenticate(authenticationToken);
        try {
            if(authentication.isAuthenticated()){
                return new ResponseEntity<>("Welcome",HttpStatus.OK);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        return  new ResponseEntity<>("Invalid",HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/Register")
    public ResponseEntity<String> saveCustomer(@RequestBody Customer customer){
        String encoder = passwordEncoder.encode(customer.getPwd());
        customer.setPwd(encoder);

        customerRepo.save(customer);
        return  new ResponseEntity<>("customer register succesfully", HttpStatus.CREATED);

    }
}
