package org.produit.billingservice;

import org.produit.billingservice.entites.Bill;
import org.produit.billingservice.entites.ProductItem;
import org.produit.billingservice.feign.CustomerRestClient;
import org.produit.billingservice.feign.ProductRestClient;
import org.produit.billingservice.model.Customer;
import org.produit.billingservice.model.Product;
import org.produit.billingservice.repository.BillRepository;
import org.produit.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(BillRepository bRepo, ProductItemRepository pIRepo,
            CustomerRestClient cRClient, ProductRestClient pRClient){

        return args -> {
            Collection<Customer> customers = cRClient.getAllCustomers().getContent();
            Collection<Product> products = pRClient.getAllProducts().getContent();

            customers.forEach(customer -> {
                Bill bill = Bill.builder()
                        .billingDate(new Date())
                        .customerId(customer.getId())
                        .build();
                bRepo.save(bill);
                products.forEach(product -> {
                    if (product.getId() != null) {
                        ProductItem productItem = ProductItem.builder()
                                .bill(bill)
                                .productId(product.getId())
                                .quantity(1 + new Random().nextInt(10))
                                .unitPrice(product.getPrice())
                                .build();
                        pIRepo.save(productItem);
                    } else {
                        System.out.println("Customers not found");
                    }
                });
            });
        };
    }
}
