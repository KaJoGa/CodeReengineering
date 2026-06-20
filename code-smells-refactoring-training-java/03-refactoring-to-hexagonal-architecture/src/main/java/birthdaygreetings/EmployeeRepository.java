package birthdaygreetings;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

// Fix: Divergent Change and Inappropriate Intimacy
// This class is now the single source of truth for reading the employee CSV file.
// BirthdayService no longer needs to know how to parse comma-separated strings
// or interact with the file system.
public class EmployeeRepository {
    private final String fileName;

    public EmployeeRepository(String fileName) {
        this.fileName = fileName;
    }

    public List<Employee> getEmployees() throws IOException, ParseException {
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
            String str;
            in.readLine(); // skip header
            while ((str = in.readLine()) != null) {
                String[] employeeData = str.split(", ");
                Employee employee = new Employee(employeeData[1], employeeData[0],
                        employeeData[2], employeeData[3]);
                employees.add(employee);
            }
        }
        return employees;
    }
}
