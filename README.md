# Lab 8 — Hibernate / JPA / MySQL

University course-management system. Four entities (Student, Lecturer,
Course, ClassSession), one many-to-many and two many-to-one
relationships, seed data, four printouts.

## 1. Prerequisites

- **JDK 17** (or higher).
- **Maven 3.6+**.
- **MySQL 8.x** running locally (or reachable over the network).

## 2. Create the database

Open MySQL Workbench (or the `mysql` command-line client) and run:

```sql
CREATE DATABASE myFirstDataBase
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

The database **must** be named `myFirstDataBase` exactly (matching the
assignment spec, item 2). Hibernate will create the tables inside it
automatically thanks to `hibernate.hbm2ddl.auto=create`.

> Running the app a second time will DROP and recreate the tables.
> That's fine for this lab. If you'd rather keep data between runs,
> change `create` to `update` in `src/main/resources/hibernate.properties`.

## 3. Set your password

You have three options. Pick whichever is easiest.

### Option A — edit the bundled file (dev workflow)

Edit `src/main/resources/hibernate.properties` and change:
```
hibernate.connection.username=root
hibernate.connection.password=password
```
to your real MySQL username and password. Rebuild.

### Option B — external file next to the JAR (grader workflow)

After building, copy `hibernate.properties.template` from the project
root and rename it to `hibernate.properties`. Put it in the **same
folder as the JAR**. Edit only the password line. The app will pick
it up automatically and print:
```
Using external hibernate.properties (...)
```

### Option C — JVM command-line

```bash
java -Dhibernate.connection.password=YOUR_PASSWORD -jar lab8-1.0.0.jar
```

## 4. Build

```bash
cd lab8
mvn clean package
```

Produces `target/lab8-1.0.0.jar` — a runnable fat JAR containing
Hibernate, the MySQL driver, all classes, and the `.java` source
files (the lab requires the sources to be inside the JAR).

## 5. Run

```bash
java -jar target/lab8-1.0.0.jar
```

Expected output (abbreviated):

```
Hibernate: drop table if exists ...
Hibernate: create table ...
...

----------------------------------------------------------------------
  All courses
----------------------------------------------------------------------
  id=1  code=203111  Introduction to Computer Science   credits=4   lecturer=Yael Cohen
  id=2  code=104003  Calculus 1                         credits=5   lecturer=David Levi
  ...

----------------------------------------------------------------------
  All students
----------------------------------------------------------------------
  id=1  #101   Amjad Abed             amjad@students.univ.ac.il
            courses: Introduction to Computer Science, Calculus 1
  ...

----------------------------------------------------------------------
  Class sessions per course
----------------------------------------------------------------------
  Introduction to Computer Science (#203111)
      Mon 2026-03-02 09:00    90 min   room: Taub 6
      ...

----------------------------------------------------------------------
  All lecturers
----------------------------------------------------------------------
  id=1  Yael Cohen             Computer Science     y.cohen@univ.ac.il   courses managed: 1
  ...

Done. All data committed.
```

## 6. What's inside

```
lab8/
├── pom.xml
├── hibernate.properties.template            # for the grader
├── src/main/
│   ├── java/org/example/
│   │   ├── App.java                         # main()
│   │   ├── HibernateUtil.java               # session factory + external props
│   │   ├── SeedData.java                    # 4 lecturers, 4 courses, 8 students, 12 classes
│   │   ├── Printer.java                     # the four required listings
│   │   └── entities/
│   │       ├── Student.java                 # @Entity, M:N with Course (owning side)
│   │       ├── Lecturer.java                # @Entity, 1:N with Course (inverse side)
│   │       ├── Course.java                  # @Entity, M:1 Lecturer, M:N Student, 1:N Class
│   │       └── ClassSession.java            # @Entity, M:1 with Course
│   └── resources/
│       └── hibernate.properties             # default DB config (bundled into JAR)
└── target/
    └── lab8-1.0.0.jar                       # runnable JAR (after `mvn package`)
```

## 7. Common errors

| Symptom | Cause | Fix |
|---|---|---|
| `Access denied for user 'root'@'localhost'` | Wrong password | Edit `hibernate.properties` (or use `-D...`) |
| `Unknown database 'myFirstDataBase'` | DB not created | Run the `CREATE DATABASE` in section 2 |
| `Communications link failure` | MySQL not running | Start the MySQL service |
| `Public Key Retrieval is not allowed` | MySQL 8 default auth | The URL already includes `allowPublicKeyRetrieval=true` — verify nothing stripped it |
| `org.hibernate.MappingException` after edits | An entity isn't registered | All four are registered in `HibernateUtil.buildSessionFactory()`; if you add more, add them there too |

## 8. Submission

Per the assignment spec:

- ZIP file: `<ID1>_<ID2>.zip` containing:
  - `<ID1>_<ID2>.pdf` — answers to Task 1 and Task 2 (the theory questions).
    A draft is included as `Lab8_Tasks_1_and_2.pdf` in this folder.
  - `lab8-1.0.0.jar` — the runnable JAR (built by `mvn clean package`).
    The `.java` source files are bundled inside it as required.

Optionally also include `hibernate.properties.template` so the grader
can edit their password without rebuilding.
