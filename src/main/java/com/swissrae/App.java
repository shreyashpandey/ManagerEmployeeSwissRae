package com.swissrae;
public class App 
{
    public static void main( String[] args ) throws Exception
    {
        EmployeeRepository repo = new EmployeeRepository("employees.csv");
        OrgAnalyzer analyzer = new OrgAnalyzer(repo);
        analyzer.analyze();
    }
}
