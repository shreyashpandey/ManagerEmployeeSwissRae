package com.swissrae;
import java.util.*;
public class OrgAnalyzer {
    private final EmployeeRepository repo;

    public OrgAnalyzer(EmployeeRepository repo) {
        this.repo = repo;
    }

    public void analyze() {
        checkManagerSalaries();
        checkReportingDepth();
    }

    private void checkManagerSalaries() {
        System.out.println("=== MANAGER SALARY CHECK ===");

        for (Employee m : repo.all()) {
            List<Employee> subs = repo.subordinatesOf(m.id);
            if (subs.isEmpty()) continue;

            double avg = subs.stream().mapToDouble(e -> e.salary).average().orElse(0);
            double min = avg * 1.20;
            double max = avg * 1.50;

            if (m.salary < min) {
                System.out.printf("%s earns LESS than expected by %.2f\n",
                        m.fullName(), (min - m.salary));
            } else if (m.salary > max) {
                System.out.printf("%s earns MORE than expected by %.2f\n",
                        m.fullName(), (m.salary - max));
            }
        }
    }

    private void checkReportingDepth() {
        System.out.println("\n=== REPORTING DEPTH CHECK ===");

        for (Employee e : repo.all()) {
            int depth = computeDepth(e);
            if (depth > 4) {
                System.out.printf("%s reporting too long by %d levels\n",
                        e.fullName(), depth - 4);
            }
        }
    }

    public int computeDepth(Employee e) {
        int depth = 0;
        while (e.managerId != null) {
            depth++;
            e = repo.get(e.managerId);
            if (e == null) break;
        }
        return depth;
    }
}
