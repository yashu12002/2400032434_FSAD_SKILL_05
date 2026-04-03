package com.experiment.autowiring;

import com.experiment.autowiring.model.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  TASK 6 – Load the Spring Container                             ║
 * ║  TASK 7 – Retrieve the Student bean and display details         ║
 * ╚══════════════════════════════════════════════════════════════════╝
 *
 * @SpringBootApplication
 * ──────────────────────
 * A convenience annotation that combines three annotations:
 *
 *   @Configuration      → this class can define @Bean methods
 *   @EnableAutoConfiguration → Spring Boot auto-configures the app
 *   @ComponentScan      → scans this package and sub-packages
 *                         (covers our AppConfig + all @Component classes)
 *
 * SpringApplication.run()
 * ───────────────────────
 * TASK 6: Loads and starts the Spring IoC container
 * (ApplicationContext).  At this point Spring:
 *   1. Scans for @Component classes
 *   2. Creates Certification bean
 *   3. Creates Student bean, injects Certification via @Autowired
 *   4. All beans are ready in the context
 */
@SpringBootApplication
public class AutowiringDemoApplication {

    public static void main(String[] args) {
        /*
         * TASK 6 – Load the Spring container.
         *
         * SpringApplication.run() bootstraps the ApplicationContext,
         * triggers component scanning, and wires all dependencies.
         * The returned context gives direct programmatic access to beans.
         */
        ApplicationContext context = SpringApplication.run(AutowiringDemoApplication.class, args);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("  Spring Container loaded successfully!");
        System.out.println("  Total beans registered: " + context.getBeanDefinitionCount());
        System.out.println("=".repeat(60) + "\n");
    }

    /**
     * TASK 7 – Retrieve the Student bean from the container and
     *          display its details (including the injected Certification).
     *
     * CommandLineRunner runs once after the context is fully initialised.
     * The Student bean is injected here via the method parameter —
     * another example of @Autowired (Spring injects @Bean method params).
     */
    @Bean
    public CommandLineRunner displayStudentDetails(Student student, ApplicationContext context) {
        return args -> {
            System.out.println("\n>>> Retrieving Student bean from ApplicationContext...");
            System.out.println(">>> Bean class : " + student.getClass().getName());
            System.out.println(">>> Is singleton: " + (context.isSingleton("student")));
            System.out.println();

            // TASK 7 – Display all student + certification details
            student.displayDetails();

            System.out.println("\n>>> Summary:");
            System.out.println("    " + student.getFullSummary());
            System.out.println();
        };
    }
}
