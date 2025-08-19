package NET.TP2.Web;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringMVC {
    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(SpringMVCApplication.class, args);        )
        @Bean
        public CommandLineRunner star(ProductRepository productRepository ){
            return args -> {
                ProductRepository.save(Product.builder()
                        .name("computer")
                        .price(5400)
                        .quantity(100)
                        .build());
                ProductRepository.save(Product.builder()
                        .name("phone")
                        .price(9000)
                        .quantity(50)
                        .build());
                ProductRepository.findAll().forEach(product ->
                        System.out.println(product.toString()));
            };
    }
}
