package org.produit.customerservice;

import org.produit.customerservice.entites.Customer;
import org.produit.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CustomerRepository customerRepository){
        return args -> {
            customerRepository.save(
                    new Customer(null, "Root", "root@gmail.com"));
            customerRepository.save(Customer.builder()
                            .name("Control")
                            .email("c@gmail.com")
                    .build());
            customerRepository.save(Customer.builder()
                    .name("Xalil")
                    .email("x@gmail.com")
                    .build());
        };
    }

}
