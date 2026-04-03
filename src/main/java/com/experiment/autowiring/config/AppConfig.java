package com.experiment.autowiring.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  TASK 5 – Configure Component Scanning                          ║
 * ╚══════════════════════════════════════════════════════════════════╝
 *
 * @Configuration
 * ──────────────
 * Marks this class as a source of bean definitions.
 * Equivalent to Spring's old applicationContext.xml file.
 *
 * @ComponentScan
 * ──────────────
 * Tells Spring where to look for classes annotated with:
 *   @Component, @Service, @Repository, @Controller, etc.
 *
 * Spring scans the specified base package and ALL sub-packages,
 * registers every annotated class as a bean, and resolves all
 * @Autowired injection points automatically.
 *
 * Flow:
 *   1. Spring scans "com.experiment.autowiring"
 *   2. Finds @Component Certification  → registers as bean
 *   3. Finds @Component Student        → sees constructor needs Certification
 *   4. Injects the Certification bean into Student's constructor  (@Autowired)
 *   5. Both beans are now managed and available via ApplicationContext
 */
@Configuration
@ComponentScan(basePackages = "com.experiment.autowiring")
public class AppConfig {
    /*
     * No explicit @Bean methods are needed here because
     * @ComponentScan + @Component handle discovery automatically.
     *
     * You could add @Bean methods for classes you do NOT own
     * (third-party libs) or for beans that need complex setup.
     *
     * Example (not needed here, shown for reference):
     *
     *   @Bean
     *   public Certification premiumCertification() {
     *       return new Certification("Oracle Java SE 17", "Oracle", "Professional", 5, 88.0);
     *   }
     */
}
