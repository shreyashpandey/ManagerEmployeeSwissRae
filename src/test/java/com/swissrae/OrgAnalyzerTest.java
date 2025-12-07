package com.swissrae;

import org.junit.Test;
import java.io.IOException;

import static org.junit.Assert.*;
public class OrgAnalyzerTest {
    @Test
    public void testLoad() throws IOException {
        EmployeeRepository repo = new EmployeeRepository("employees.csv");
        assertEquals(5, repo.all().size());
    }

    @Test
    public void testDepth() throws IOException {
        EmployeeRepository repo = new EmployeeRepository("employees.csv");
        OrgAnalyzer analyzer = new OrgAnalyzer(repo);

        Employee brett = repo.get("305");
        int depth = analyzer.computeDepth(brett);
        assertEquals(3, depth);
    }
}
