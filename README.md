# Experiment 5 – Spring Autowiring Demo using @Autowired

## Overview
Demonstrates Spring's **automatic dependency injection** via `@Autowired`, `@Component`, and component scanning. A `Student` bean receives a `Certification` bean injected automatically by the Spring IoC container.

---

## Project Structure
```
src/main/java/com/experiment/autowiring/
├── AutowiringDemoApplication.java        # Entry point – Tasks 6 & 7
├── config/
│   └── AppConfig.java                    # Task 5 – @ComponentScan
├── model/
│   ├── Certification.java                # Task 1 & 3 – @Component
│   └── Student.java                      # Task 2, 3, 4 – @Component + @Autowired
└── runner/
    └── AutowiringDemoController.java     # REST endpoints for live inspection
```

---

## Key Annotations Explained

| Annotation | Location | What It Does |
|---|---|---|
| `@Component` | `Certification`, `Student` | Registers class as a Spring bean |
| `@Autowired` | `Student` constructor | Injects `Certification` bean automatically |
| `@ComponentScan` | `AppConfig` | Tells Spring which package to scan |
| `@Configuration` | `AppConfig` | Marks class as a bean-definition source |
| `@Value` | Fields in both classes | Injects values from `application.properties` |
| `@SpringBootApplication` | Main class | Combines `@Configuration` + `@ComponentScan` + `@EnableAutoConfiguration` |

---

## Three Styles of @Autowired

### 1. Field Injection (simple, not recommended)
```java
@Autowired
private Certification certification;
```

### 2. Setter Injection (optional dependencies)
```java
@Autowired
public void setCertification(Certification certification) {
    this.certification = certification;
}
```

### 3. Constructor Injection ← Used in this project (recommended)
```java
@Autowired
public Student(Certification certification) {
    this.certification = certification;
}
```

---

## How Spring Wires the Beans (Step by Step)

```
SpringApplication.run()
        │
        ▼
ApplicationContext created
        │
        ▼
@ComponentScan → scans "com.experiment.autowiring"
        │
        ├──► Finds @Component Certification → registers bean
        │
        └──► Finds @Component Student
                   │
                   └──► Constructor needs Certification
                              │
                              ▼
                        Spring injects Certification bean ← @Autowired
                              │
                              ▼
                        Student bean fully constructed
                              │
                              ▼
                   Both beans available in ApplicationContext
```

---

## How to Run
```bash
mvn spring-boot:run
```
**Console output** shows the student details table printed by `displayDetails()`.

**Server:** `http://localhost:8080`

---

## Postman / Browser Endpoints

| Method | URL | Description |
|---|---|---|
| GET | `/demo/student` | Student bean + injected Certification |
| GET | `/demo/certification` | Certification bean |
| GET | `/demo/context` | Spring container info + bean count |
| GET | `/demo/wiring` | Step-by-step autowiring explanation |

### Sample Response – GET /demo/student
```json
{
  "studentId": "STU-001",
  "name": "Alice Johnson",
  "age": 21,
  "email": "alice@university.edu",
  "course": "Computer Science",
  "gpa": 3.85,
  "certification": {
    "certificationName": "AWS Certified Solutions Architect",
    "issuingBody": "Amazon Web Services",
    "level": "Associate",
    "validityYears": 3,
    "score": 92.5
  }
}
```

### Sample Response – GET /demo/context
```json
{
  "contextType": "AnnotationConfigServletWebServerApplicationContext",
  "totalBeans": 127,
  "studentBean": true,
  "certBean": true,
  "isSingleton": {
    "student": true,
    "certification": true
  }
}
```

---

## GitHub
```bash
git init
git add .
git commit -m "Experiment 5: Spring Autowiring Demo using @Autowired"
git remote add origin <your-repo-url>
git push -u origin main
```
