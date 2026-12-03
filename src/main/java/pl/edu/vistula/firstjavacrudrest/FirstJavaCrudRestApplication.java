package pl.edu.vistula.firstjavacrudrest;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Customers API for Vistula", version = "1.0.0", description = "Customer CRUD REST API"))
public class FirstJavaCrudRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(FirstJavaCrudRestApplication.class, args);
    }
}
