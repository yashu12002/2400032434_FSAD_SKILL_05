package com.experiment.autowiring.runner;

import com.experiment.autowiring.model.Certification;
import com.experiment.autowiring.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * AutowiringDemoController
 *
 * Exposes the autowired beans over HTTP so you can inspect them in
 * a browser or Postman — shows the same wiring at runtime.
 *
 * Endpoints:
 *   GET /demo/student         → Student bean details + injected Certification
 *   GET /demo/certification   → Certification bean details
 *   GET /demo/context         → Spring container info
 *   GET /demo/wiring          → Full autowiring explanation
 */
@RestController
@RequestMapping("/demo")
public class AutowiringDemoController {

    /*
     * Field injection shown here for contrast with constructor injection
     * used in the Student class.  In production code, constructor injection
     * is always preferred.
     */
    @Autowired
    private Student student;

    @Autowired
    private Certification certification;

    @Autowired
    private ApplicationContext applicationContext;

    /**
     * GET /demo/student
     * Returns the auto-wired Student bean (including its Certification).
     */
    @GetMapping("/student")
    public ResponseEntity<Map<String, Object>> getStudent() {
        Map<String, Object> certMap = new LinkedHashMap<>();
        certMap.put("certificationName", certification.getCertificationName());
        certMap.put("issuingBody",       certification.getIssuingBody());
        certMap.put("level",             certification.getLevel());
        certMap.put("validityYears",     certification.getValidityYears());
        certMap.put("score",             certification.getScore());
        certMap.put("summary",           certification.getSummary());

        Map<String, Object> studentMap = new LinkedHashMap<>();
        studentMap.put("studentId",      student.getStudentId());
        studentMap.put("name",           student.getName());
        studentMap.put("age",            student.getAge());
        studentMap.put("email",          student.getEmail());
        studentMap.put("course",         student.getCourse());
        studentMap.put("gpa",            student.getGpa());
        studentMap.put("certification",  certMap);   // ← injected dependency
        studentMap.put("fullSummary",    student.getFullSummary());

        return ResponseEntity.ok(studentMap);
    }

    /**
     * GET /demo/certification
     * Returns the standalone Certification bean.
     */
    @GetMapping("/certification")
    public ResponseEntity<Map<String, Object>> getCertification() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("certificationName", certification.getCertificationName());
        map.put("issuingBody",       certification.getIssuingBody());
        map.put("level",             certification.getLevel());
        map.put("validityYears",     certification.getValidityYears());
        map.put("score",             certification.getScore());
        map.put("summary",           certification.getSummary());
        return ResponseEntity.ok(map);
    }

    /**
     * GET /demo/context
     * Returns metadata about the loaded Spring ApplicationContext.
     */
    @GetMapping("/context")
    public ResponseEntity<Map<String, Object>> getContextInfo() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("contextType",    applicationContext.getClass().getSimpleName());
        map.put("totalBeans",     applicationContext.getBeanDefinitionCount());
        map.put("studentBean",    applicationContext.containsBean("student"));
        map.put("certBean",       applicationContext.containsBean("certification"));
        map.put("isSingleton",    Map.of(
                "student",       applicationContext.isSingleton("student"),
                "certification", applicationContext.isSingleton("certification")
        ));
        return ResponseEntity.ok(map);
    }

    /**
     * GET /demo/wiring
     * Explains the autowiring flow for this experiment.
     */
    @GetMapping("/wiring")
    public ResponseEntity<Map<String, Object>> getWiringExplanation() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("experiment",   "Experiment 5 – Spring Autowiring Demo using @Autowired");
        map.put("step1",        "@Component on Certification → Spring registers it as a bean");
        map.put("step2",        "@Component on Student → Spring registers it as a bean");
        map.put("step3",        "@Autowired on Student constructor → Spring injects Certification");
        map.put("step4",        "@ComponentScan in AppConfig → Spring scans the package");
        map.put("step5",        "SpringApplication.run() → Spring container loaded");
        map.put("step6",        "context.getBean(Student.class) → retrieve and use the bean");
        map.put("injectionType","Constructor Injection (recommended)");
        map.put("beanScope",    "Singleton (default) – one shared instance per container");
        map.put("status",       "✅  All dependencies injected successfully");
        return ResponseEntity.ok(map);
    }
}
