package com.naveen.oop.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <b>JDBC: merge two tables in Java using a {@link HashMap}.</b>
 *
 * <p>Reads {@code (mobile, name)} rows from {@code primarytable} into a map keyed by mobile
 * number, then streams {@code (mobile, address)} rows from {@code secondarytable} and joins
 * each one with an O(1) map lookup, building {@link Person} objects. (In production you would
 * normally let the database do this with {@code JOIN}; the point here is JDBC plus
 * collections.)
 *
 * <p>Connection settings come from environment variables, never from source code:
 * <ul>
 *   <li>{@code DB_URL} e.g. {@code jdbc:mysql://localhost:3306/oop_demo}</li>
 *   <li>{@code DB_USER}</li>
 *   <li>{@code DB_PASSWORD}</li>
 * </ul>
 * The JDBC driver (e.g. MySQL Connector/J) must be on the classpath at run time.
 * See {@code sql/merge-tables.sql} for the schema and sample data.
 */
public class MergeTablesDemo {

    public static void main(String[] args) {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (isBlank(url) || isBlank(user) || password == null) {
            System.out.println("Database settings missing. Set the environment variables "
                    + "DB_URL, DB_USER and DB_PASSWORD (see .env.example), e.g.");
            System.out.println("  DB_URL=jdbc:mysql://localhost:3306/oop_demo");
            return;
        }

        try {
            List<Person> people = mergeTables(url, user, password);
            people.forEach(System.out::println);
            System.out.println(people.size() + " merged row(s)");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            System.out.println("Check that the database is running, the JDBC driver jar is on "
                    + "the classpath and the tables from sql/merge-tables.sql exist.");
        }
    }

    static List<Person> mergeTables(String url, String user, String password) throws SQLException {
        List<Person> merged = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement statement = conn.createStatement()) {

            // 1. Load primarytable into a map: mobile -> Contact
            Map<String, Contact> contactsByMobile = new HashMap<>();
            try (ResultSet rs = statement.executeQuery("SELECT mobile, name FROM primarytable")) {
                while (rs.next()) {
                    Contact c = new Contact();
                    c.setMobile(rs.getString("mobile"));
                    c.setName(rs.getString("name"));
                    contactsByMobile.put(c.getMobile(), c);
                }
            }

            // 2. Stream secondarytable and join on mobile
            try (ResultSet rs = statement.executeQuery("SELECT mobile, address FROM secondarytable")) {
                while (rs.next()) {
                    String mobile = rs.getString("mobile");
                    Contact contact = contactsByMobile.get(mobile);
                    if (contact != null) {
                        Person p = new Person();
                        p.setMobile(mobile);
                        p.setName(contact.getName());
                        p.setAddress(rs.getString("address"));
                        merged.add(p);
                    }
                }
            }
        }
        return merged;
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
