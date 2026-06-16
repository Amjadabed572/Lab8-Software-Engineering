package org.example.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * A single class meeting. Named ClassSession rather than "Class" to
 * avoid clashing with java.lang.Class. The DB table is "classes".
 */
@Entity
@Table(name = "classes")
public class ClassSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "class_date", nullable = false)
    private LocalDateTime classDate;

    @Column(name = "duration_minutes", nullable = false)
    private int durationMinutes;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(nullable = false)
    private String classroom;

    protected ClassSession() {}

    public ClassSession(LocalDateTime classDate, int durationMinutes, String classroom) {
        this.classDate = classDate;
        this.durationMinutes = durationMinutes;
        this.classroom = classroom;
    }

    public int getId() { return id; }
    public LocalDateTime getClassDate() { return classDate; }
    public int getDurationMinutes() { return durationMinutes; }
    public Course getCourse() { return course; }
    public String getClassroom() { return classroom; }

    public void setClassDate(LocalDateTime classDate) { this.classDate = classDate; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public void setCourse(Course course) { this.course = course; }
    public void setClassroom(String classroom) { this.classroom = classroom; }
}
