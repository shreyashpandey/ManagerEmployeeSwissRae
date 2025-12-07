package com.swissrae;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

/**
 * Loads employees from a CSV on the classpath.
 * Expected CSV header: Id,firstName,lastName,salary,managerId
 *
 * NOTE: This is a simple CSV loader and does not support quoted fields containing commas.
 */
public class EmployeeRepository {

    private final Map<String, Employee> employees = new HashMap<>();

    /**
     * Load CSV resource from classpath (e.g. "employees.csv").
     *
     * @param resourceName resource name on classpath (no leading slash), e.g. "employees.csv"
     */
    public EmployeeRepository(String resourceName) {
        InputStream input = getClass().getClassLoader().getResourceAsStream(resourceName);
        if (input == null) {
            throw new IllegalArgumentException("Resource not found on classpath: " + resourceName);
        }
        try {
            load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load employees from resource: " + resourceName, e);
        } finally {
            try {
                input.close();
            } catch (IOException ignored) { }
        }
    }

    private void load(InputStream input) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input))) {
            String line = reader.readLine();
            if (line == null) return; // empty file

            // If header line present, we skip it if it contains non-digit 'Id' etc.
            if (isHeader(line)) {
                // skip header, read next
                line = reader.readLine();
            }

            while (line != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] f = line.split(",", -1); // -1 preserves empty trailing fields
                    if (f.length < 4) {
                        // malformed line, skip or throw; here we skip with a warning
                        System.err.println("Skipping malformed CSV line: " + line);
                    } else {
                        String id = f[0].trim();
                        String first = safeGet(f,1).trim();
                        String last  = safeGet(f,2).trim();

                        double salary;
                        try {
                            salary = Double.parseDouble(safeGet(f,3).trim());
                        } catch (NumberFormatException nfe) {
                            // Skip or default to 0; better to throw; here we throw so caller notices bad data.
                            throw new IOException("Invalid salary value for id=" + id + ": " + safeGet(f,3));
                        }

                        String managerId = null;
                        if (f.length > 4) {
                            String m = f[4].trim();
                            if (!m.isEmpty()) managerId = m;
                        }

                        Employee e = new Employee(); // or use your constructor
                        e.id = id;
                        e.firstName = first;
                        e.lastName = last;
                        e.salary = salary;
                        e.managerId = managerId;

                        employees.put(e.id, e);
                    }
                }
                line = reader.readLine();
            }
        }
    }

    private boolean isHeader(String line) {
        String lower = line.toLowerCase();
        return lower.contains("id") && lower.contains("firstname") && lower.contains("salary");
    }

    private String safeGet(String[] arr, int idx) {
        if (idx < arr.length) return arr[idx];
        return "";
    }

    // Public API
    public Collection<Employee> all() {
        return Collections.unmodifiableCollection(employees.values());
    }

    public Employee get(String id) {
        return employees.get(id);
    }

    public List<Employee> subordinatesOf(String managerId) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees.values()) {
            if (managerId != null && managerId.equals(e.managerId)) {
                result.add(e);
            }
        }
        return result;
    }

    // helpful for tests
    public int size() {
        return employees.size();
    }
}