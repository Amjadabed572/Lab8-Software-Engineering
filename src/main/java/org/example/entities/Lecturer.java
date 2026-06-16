package org.example.entities;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * A lecturer. One-to-many with Course; mapped by the Course.responsibleLecturer
 * field (Course owns the foreign key).
 */
@Entity
@Table(name = "lecturers")
public class Lecturer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String specialization;

    @Column(nullable = false)
    private String email;

    @OneToMany(mappedBy = "responsibleLecturer", fetch = FetchType.LAZY)
    private List<Course> courses = new ArrayList<>();

    protected Lecturer() {}

    public Lecturer(String firstName, String lastName, String specialization, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.email = email;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getSpecialization() { return specialization; }
    public String getEmail() { return email; }
    public List<Course> getCourses() { return courses; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
