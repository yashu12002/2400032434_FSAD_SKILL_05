package com.experiment.autowiring;

import com.experiment.autowiring.model.Certification;
import com.experiment.autowiring.model.Student;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests verifying:
 *  – Spring container loads successfully
 *  – @Autowired injection works (Certification injected into Student)
 *  – All beans are singletons
 *  – REST endpoints return correct JSON
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AutowiringDemoApplicationTests {

    @Autowired ApplicationContext context;
    @Autowired Student            student;
    @Autowired Certification      certification;
    @Autowired MockMvc            mockMvc;

    // ── Task 6: Container loads ────────────────────────────────────

    @Test @Order(1)
    void contextLoads() {
        assertThat(context).isNotNull();
        assertThat(context.getBeanDefinitionCount()).isGreaterThan(0);
    }

    // ── Task 1 & 3: Certification bean is registered ───────────────

    @Test @Order(2)
    void certificationBeanExists() {
        assertThat(context.containsBean("certification")).isTrue();
        assertThat(certification).isNotNull();
        assertThat(certification.getCertificationName()).isNotBlank();
        assertThat(certification.getIssuingBody()).isNotBlank();
    }

    // ── Task 2 & 3: Student bean is registered ─────────────────────

    @Test @Order(3)
    void studentBeanExists() {
        assertThat(context.containsBean("student")).isTrue();
        assertThat(student).isNotNull();
        assertThat(student.getName()).isNotBlank();
    }

    // ── Task 4: @Autowired injection worked ────────────────────────

    @Test @Order(4)
    void certificationIsInjectedIntoStudent() {
        // The Certification inside Student must NOT be null
        assertThat(student.getCertification()).isNotNull();
        // It must be the same bean instance (singleton)
        assertThat(student.getCertification()).isSameAs(certification);
    }

    // ── Singleton scope check ──────────────────────────────────────

    @Test @Order(5)
    void beansAreSingletons() {
        Student      s1 = context.getBean(Student.class);
        Student      s2 = context.getBean(Student.class);
        Certification c1 = context.getBean(Certification.class);
        Certification c2 = context.getBean(Certification.class);

        assertThat(s1).isSameAs(s2);
        assertThat(c1).isSameAs(c2);
    }

    // ── Task 7: Display details doesn't throw ─────────────────────

    @Test @Order(6)
    void displayDetailsRunsWithoutError() {
        assertThat(student.getFullSummary()).isNotBlank();
        student.displayDetails();   // must not throw
    }

    // ── REST endpoint tests ────────────────────────────────────────

    @Test @Order(7)
    void endpoint_student_returns200() throws Exception {
        mockMvc.perform(get("/demo/student"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").isNotEmpty())
                .andExpect(jsonPath("$.certification").exists())
                .andExpect(jsonPath("$.certification.certificationName").isNotEmpty());
    }

    @Test @Order(8)
    void endpoint_certification_returns200() throws Exception {
        mockMvc.perform(get("/demo/certification"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.certificationName").isNotEmpty())
                .andExpect(jsonPath("$.issuingBody").isNotEmpty());
    }

    @Test @Order(9)
    void endpoint_context_showsBeans() throws Exception {
        mockMvc.perform(get("/demo/context"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentBean").value(true))
                .andExpect(jsonPath("$.certBean").value(true));
    }

    @Test @Order(10)
    void endpoint_wiring_returns200() throws Exception {
        mockMvc.perform(get("/demo/wiring"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.injectionType").value("Constructor Injection (recommended)"))
                .andExpect(jsonPath("$.status").isNotEmpty());
    }
}
