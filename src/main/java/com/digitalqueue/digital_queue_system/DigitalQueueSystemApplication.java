package com.digitalqueue.digital_queue_system;

import com.digitalqueue.model.QueueEntity;
import com.digitalqueue.service.QueueService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.digitalqueue.model")
@ComponentScan(basePackages = {"com.digitalqueue"})
@EnableJpaRepositories(basePackages = "com.digitalqueue.repository")
public class DigitalQueueSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(DigitalQueueSystemApplication.class, args);
        System.out.println("\n✅ Spring Boot connected to PostgreSQL successfully!");
    }

    // ✅ Test your QueueService (DB + logic)
    @Bean
    public CommandLineRunner testQueueService(QueueService queueService) {
        return args -> {
            try {
                QueueEntity queue = new QueueEntity("Hospital Queue", "Block-A", "ACTIVE");
                queueService.saveQueue(queue);

                System.out.println("\n✅ Queues currently in database:");
                queueService.getAllQueues().forEach(System.out::println);
            } catch (Exception e) {
                System.out.println("⚠️ Error while running test: " + e.getMessage());
            }
        };
    }
}
