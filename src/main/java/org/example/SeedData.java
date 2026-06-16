package org.example;

import org.example.entities.ClassSession;
import org.example.entities.Course;
import org.example.entities.Lecturer;
import org.example.entities.Student;
import org.hibernate.Session;

import java.time.LocalDateTime;

/**
 * Creates the initial dataset required by the assignment:
 *   4 lecturers, 4 courses, 8 students, 12 class sessions.
 * Each student is enrolled in at least 2 courses,
 * each course has at least 2 class sessions.
 */
public final class SeedData {

    private SeedData() {}

    public static void populate(Session session) {

        // ---- Lecturers ----
        Lecturer cohen   = new Lecturer("Yael",  "Cohen",   "Computer Science", "y.cohen@univ.ac.il");
        Lecturer levi    = new Lecturer("David", "Levi",    "Mathematics",      "d.levi@univ.ac.il");
        Lecturer mizrahi = new Lecturer("Rina",  "Mizrahi", "Physics",          "r.mizrahi@univ.ac.il");
        Lecturer avraham = new Lecturer("Omer",  "Avraham", "English Language", "o.avraham@univ.ac.il");

        session.save(cohen); session.save(levi);
        session.save(mizrahi); session.save(avraham);

        // ---- Courses ----
        Course introCs    = new Course("Introduction to Computer Science", 203111, 4, cohen);
        Course calculus   = new Course("Calculus 1",                       104003, 5, levi);
        Course physics    = new Course("Physics 1",                        114052, 4, mizrahi);
        Course english    = new Course("Academic English",                 999001, 3, avraham);

        session.save(introCs); session.save(calculus);
        session.save(physics); session.save(english);

        // ---- Students ----
        Student[] students = {
            new Student(101, "Amjad",    "Abed",       "amjad@students.univ.ac.il"),
            new Student(102, "Hadeel",   "Abbas",      "hadeel@students.univ.ac.il"),
            new Student(103, "Noa",      "Friedman",   "noa@students.univ.ac.il"),
            new Student(104, "Itay",     "Goldberg",   "itay@students.univ.ac.il"),
            new Student(105, "Layla",    "Khoury",     "layla@students.univ.ac.il"),
            new Student(106, "Yotam",    "Mizrahi",    "yotam@students.univ.ac.il"),
            new Student(107, "Tamar",    "Rosenberg",  "tamar@students.univ.ac.il"),
            new Student(108, "Karim",    "Saleh",      "karim@students.univ.ac.il"),
        };

        // Enrollment: each student in >= 2 courses; each course has >= 4 students.
        students[0].enrollIn(introCs);  students[0].enrollIn(calculus);
        students[1].enrollIn(introCs);  students[1].enrollIn(english);
        students[2].enrollIn(calculus); students[2].enrollIn(physics);  students[2].enrollIn(english);
        students[3].enrollIn(introCs);  students[3].enrollIn(physics);
        students[4].enrollIn(calculus); students[4].enrollIn(english);
        students[5].enrollIn(introCs);  students[5].enrollIn(physics);  students[5].enrollIn(english);
        students[6].enrollIn(calculus); students[6].enrollIn(physics);
        students[7].enrollIn(introCs);  students[7].enrollIn(calculus); students[7].enrollIn(english);

        for (Student s : students) session.save(s);

        // ---- Class sessions: 3 per course = 12 total ----
        LocalDateTime base = LocalDateTime.of(2026, 3, 2, 9, 0); // Mon 9:00

        addClasses(session, introCs, base,             "Taub 6",  "Taub 6",  "Taub 6");
        addClasses(session, calculus, base.plusDays(1), "Forchheimer 2", "Forchheimer 2", "Forchheimer 2");
        addClasses(session, physics,  base.plusDays(2), "Lewin 4", "Lewin 4", "Lewin 4");
        addClasses(session, english,  base.plusDays(3), "Hum 410", "Hum 410", "Hum 410");

        session.flush();
    }

    /** Add three weekly class sessions for a course starting from `start`. */
    private static void addClasses(Session session, Course course,
                                   LocalDateTime start, String r1, String r2, String r3) {
        ClassSession a = new ClassSession(start,                 90, r1);
        ClassSession b = new ClassSession(start.plusWeeks(1),    90, r2);
        ClassSession c = new ClassSession(start.plusWeeks(2),    90, r3);
        course.addClass(a); course.addClass(b); course.addClass(c);
        session.save(a); session.save(b); session.save(c);
    }
}
