package pl.vistula.customers;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FirstJavaCrudRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(FirstJavaCrudRestApplication.class, args);
    }

    // Sample data so the API is not empty on first start
    @Bean
    CommandLineRunner demoData(CustomerRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Customer("John", "Smith", "john.smith@example.com"));
                repository.save(new Customer("Anna", "Kowalska", "anna.kowalska@example.com"));
                repository.save(new Customer("Johnny", "Cash", "johnny.cash@example.com"));
            }
        };
    }
}
