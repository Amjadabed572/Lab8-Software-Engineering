package org.example.entities;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A course. Many-to-one with Lecturer (the responsible one).
 * Many-to-many with Student (inverse side -- Student owns the join table).
 * One-to-many with ClassSession (Class is the owning side).
 */
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "course_name", nullable = false)
    private String courseName;

    @Column(name = "course_code", nullable = false)
    private int courseCode;

    @Column(nullable = false)
    private int credits;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "lecturer_id", nullable = false)
    private Lecturer responsibleLecturer;

    @ManyToMany(mappedBy = "courses", fetch = FetchType.LAZY)
    private Set<Student> students = new HashSet<>();

    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY,
               cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ClassSession> classes = new ArrayList<>();

    protected Course() {}

    public Course(String courseName, int courseCode, int credits, Lecturer lecturer) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
        this.responsibleLecturer = lecturer;
    }

    public int getId() { return id; }
    public String getCourseName() { return courseName; }
    public int getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }
    public Lecturer getResponsibleLecturer() { return responsibleLecturer; }
    public Set<Student> getStudents() { return students; }
    public List<ClassSession> getClasses() { return classes; }

    public void setCourseName(String courseName) { this.courseName = courseName; }
    public void setCourseCode(int courseCode) { this.courseCode = courseCode; }
    public void setCredits(int credits) { this.credits = credits; }
    public void setResponsibleLecturer(Lecturer responsibleLecturer) {
        this.responsibleLecturer = responsibleLecturer;
    }

    public void addClass(ClassSession session) {
        classes.add(session);
        session.setCourse(this);
    }
}
