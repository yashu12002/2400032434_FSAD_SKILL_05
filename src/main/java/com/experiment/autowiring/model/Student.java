package com.experiment.autowiring.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  TASK 2 – Create the Student class containing a Certification   ║
 * ║  TASK 3 – Annotate with @Component                              ║
 * ║  TASK 4 – Use @Autowired to inject the Certification dependency  ║
 * ╚══════════════════════════════════════════════════════════════════╝
 *
 * ─────────────────────────────────────────────────────────────────
 *  THREE STYLES OF @Autowired — all demonstrated in this class
 * ─────────────────────────────────────────────────────────────────
 *
 *  1. FIELD INJECTION     – simplest; Spring sets the field directly
 *                           via reflection after object creation.
 *
 *  2. SETTER INJECTION    – Spring calls the setter method.
 *                           Allows re-injection / optional deps.
 *
 *  3. CONSTRUCTOR INJECTION (preferred / recommended)
 *                         – Spring passes the dependency through the
 *                           constructor; makes the class immutable
 *                           and easier to unit-test.
 *
 *  This demo uses CONSTRUCTOR INJECTION as the primary method
 *  (the field and setter examples are shown but commented out).
 */
@Component
public class Student {

    // ── Simple scalar fields injected from application.properties ──

    @Value("${student.id:STU-001}")
    private String studentId;

    @Value("${student.name:Alice Johnson}")
    private String name;

    @Value("${student.age:21}")
    private int age;

    @Value("${student.email:alice@university.edu}")
    private String email;

    @Value("${student.course:Computer Science}")
    private String course;

    @Value("${student.gpa:3.85}")
    private double gpa;

    // ─────────────────────────────────────────────────────────────
    //  STYLE 1 – FIELD INJECTION  (shown for reference)
    //
    //  @Autowired
    //  private Certification certification;
    //
    //  Pros : concise
    //  Cons : cannot write true unit tests without a Spring context;
    //         hides the dependency in the class body
    // ─────────────────────────────────────────────────────────────

    // ─────────────────────────────────────────────────────────────
    //  STYLE 2 – SETTER INJECTION  (shown for reference)
    //
    //  private Certification certification;
    //
    //  @Autowired
    //  public void setCertification(Certification certification) {
    //      this.certification = certification;
    //  }
    //
    //  Pros : dependency is optional; can be changed post-construction
    //  Cons : object may be used before injection completes
    // ─────────────────────────────────────────────────────────────

    // ─────────────────────────────────────────────────────────────
    //  STYLE 3 – CONSTRUCTOR INJECTION  ← ACTIVE in this demo
    //
    //  The Certification bean is passed by Spring when it constructs
    //  the Student bean.  This is the recommended Spring best practice.
    // ─────────────────────────────────────────────────────────────

    /**
     * TASK 4 – @Autowired on the constructor.
     *
     * Spring sees that Student needs a Certification.
     * It looks up the ApplicationContext, finds the @Component-registered
     * Certification bean, and passes it in here automatically.
     *
     * NOTE: When there is only ONE constructor, @Autowired is optional
     *       (Spring 4.3+) — it is included here explicitly for clarity.
     */
    private final Certification certification;

    @Autowired
    public Student(Certification certification) {
        this.certification = certification;
    }

    // ─── Business Methods ──────────────────────────────────────────

    /**
     * TASK 7 – Display all Student + Certification details.
     */
    public void displayDetails() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║              STUDENT DETAILS                         ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf ("║  Student ID  : %-36s ║%n", studentId);
        System.out.printf ("║  Name        : %-36s ║%n", name);
        System.out.printf ("║  Age         : %-36s ║%n", age);
        System.out.printf ("║  Email       : %-36s ║%n", email);
        System.out.printf ("║  Course      : %-36s ║%n", course);
        System.out.printf ("║  GPA         : %-36s ║%n", gpa);
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║              CERTIFICATION (Auto-wired)              ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf ("║  Cert Name   : %-36s ║%n", certification.getCertificationName());
        System.out.printf ("║  Issuing Body: %-36s ║%n", certification.getIssuingBody());
        System.out.printf ("║  Level       : %-36s ║%n", certification.getLevel());
        System.out.printf ("║  Valid (yrs) : %-36s ║%n", certification.getValidityYears());
        System.out.printf ("║  Score       : %-35s%% ║%n", certification.getScore());
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }

    public String getFullSummary() {
        return String.format(
            "Student[%s | %s | %s | GPA: %.2f] — Certification: %s",
            studentId, name, course, gpa, certification.getSummary());
    }

    // ─── Getters & Setters ─────────────────────────────────────────

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public Certification getCertification() { return certification; }

    @Override
    public String toString() {
        return "Student{" +
               "studentId='"   + studentId      + '\'' +
               ", name='"      + name           + '\'' +
               ", age="        + age            +
               ", course='"    + course         + '\'' +
               ", gpa="        + gpa            +
               ", certification=" + certification +
               '}';
    }
}
