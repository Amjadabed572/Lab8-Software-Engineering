package org.example;

import org.example.entities.ClassSession;
import org.example.entities.Course;
import org.example.entities.Lecturer;
import org.example.entities.Student;
import org.hibernate.Session;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implements the four required printouts (assignment item 7).
 */
public final class Printer {

    private static final String LINE  = "----------------------------------------"
                                      + "----------------------------------------";
    private static final DateTimeFormatter DT =
            DateTimeFormatter.ofPattern("EEE yyyy-MM-dd HH:mm");

    private Printer() {}

    /** 7a) All courses, including the responsible lecturer's name. */
    public static void printAllCourses(Session session) {
        header("All courses");
        for (Course c : queryAll(session, Course.class)) {
            System.out.printf("  id=%-2d code=%-6d  %-40s  credits=%-2d  lecturer=%s%n",
                    c.getId(), c.getCourseCode(), c.getCourseName(),
                    c.getCredits(), c.getResponsibleLecturer().getFullName());
        }
    }

    /** 7b) All students, including the list of courses each is enrolled in. */
    public static void printAllStudents(Session session) {
        header("All students");
        for (Student s : queryAll(session, Student.class)) {
            String enrolled = s.getCourses().isEmpty()
                    ? "(none)"
                    : s.getCourses().stream().map(Course::getCourseName)
                                   .collect(Collectors.joining(", "));
            System.out.printf("  id=%-2d #%-4d  %-20s  %-30s%n",
                    s.getId(),
                    s.getStudentNumber(),
                    s.getFirstName() + " " + s.getLastName(),
                    s.getEmail());
            System.out.println("            courses: " + enrolled);
        }
    }

    /** 7c) For every course, list its class sessions with date, time, room. */
    public static void printClassesPerCourse(Session session) {
        header("Class sessions per course");
        for (Course c : queryAll(session, Course.class)) {
            System.out.println("  " + c.getCourseName() + " (#" + c.getCourseCode() + ")");
            if (c.getClasses().isEmpty()) {
                System.out.println("      (no sessions scheduled)");
                continue;
            }
            for (ClassSession cs : c.getClasses()) {
                System.out.printf("      %s   %3d min   room: %s%n",
                        cs.getClassDate().format(DT),
                        cs.getDurationMinutes(),
                        cs.getClassroom());
            }
        }
    }

    /** 7d) All lecturers, plus the count of courses each is responsible for. */
    public static void printAllLecturers(Session session) {
        header("All lecturers");
        for (Lecturer l : queryAll(session, Lecturer.class)) {
            System.out.printf("  id=%-2d  %-22s  %-20s  %-30s  courses managed: %d%n",
                    l.getId(), l.getFullName(), l.getSpecialization(),
                    l.getEmail(), l.getCourses().size());
        }
    }

    // ---- helpers ----

    /** Generic "select * from T" using the JPA Criteria API. */
    public static <T> List<T> queryAll(Session session, Class<T> type) {
        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<T> q = cb.createQuery(type);
        Root<T> root = q.from(type);
        q.select(root);
        return session.createQuery(q).getResultList();
    }

    private static void header(String title) {
        System.out.println();
        System.out.println(LINE);
        System.out.println("  " + title);
        System.out.println(LINE);
    }
}
