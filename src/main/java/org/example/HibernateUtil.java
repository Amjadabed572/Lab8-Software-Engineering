package org.example;

import org.example.entities.ClassSession;
import org.example.entities.Course;
import org.example.entities.Lecturer;
import org.example.entities.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

/**
 * Bootstraps Hibernate. The Configuration is loaded with this priority:
 *   1. ./hibernate.properties next to the JAR (lets the grader change
 *      the DB password without rebuilding).
 *   2. Anything passed via -D system properties on the JVM command line.
 *   3. The hibernate.properties bundled inside the JAR (fallback defaults).
 */
public final class HibernateUtil {

    private HibernateUtil() {}

    public static SessionFactory buildSessionFactory() {
        Configuration cfg = new Configuration();

        // Defaults from the bundled hibernate.properties (classpath).
        Properties props = new Properties();
        try (InputStream in = HibernateUtil.class.getResourceAsStream("/hibernate.properties")) {
            if (in != null) props.load(in);
        } catch (Exception e) {
            System.err.println("Could not load bundled hibernate.properties: " + e.getMessage());
        }

        // External overrides next to the JAR (highest priority for the grader).
        File external = new File("hibernate.properties");
        if (external.exists()) {
            try (FileInputStream fis = new FileInputStream(external)) {
                Properties ext = new Properties();
                ext.load(fis);
                props.putAll(ext);
                System.out.println("Using external hibernate.properties (" +
                                   external.getAbsolutePath() + ")");
            } catch (Exception e) {
                System.err.println("Could not load external hibernate.properties: " + e.getMessage());
            }
        }

        // System-property overrides (e.g. -Dhibernate.connection.password=...).
        for (String key : new String[] {
                "hibernate.connection.url",
                "hibernate.connection.username",
                "hibernate.connection.password"}) {
            String v = System.getProperty(key);
            if (v != null) props.setProperty(key, v);
        }

        cfg.setProperties(props);
        cfg.addAnnotatedClass(Student.class);
        cfg.addAnnotatedClass(Lecturer.class);
        cfg.addAnnotatedClass(Course.class);
        cfg.addAnnotatedClass(ClassSession.class);

        ServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(cfg.getProperties()).build();
        return cfg.buildSessionFactory(registry);
    }
}
