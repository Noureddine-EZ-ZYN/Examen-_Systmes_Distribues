package net.noureddine.customerservice;

import net.noureddine.customerservice.entities.Customer;
import net.noureddine.customerservice.repository.CustomerRepository;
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
            customerRepository.save(Customer.builder().
                    name("Mohammed")
                    .email("mohammed@gmail.com")
                    .adresse("rue de souss")
                    .phone("+212 766654013")
                    .build());
            customerRepository.save(Customer.builder()
                    .name("amine")
                    .email("amine@gmail.com")
                    .adresse("rue de souss2")
                    .phone("+212 766654013")
                    .build());
        };
    }
}
