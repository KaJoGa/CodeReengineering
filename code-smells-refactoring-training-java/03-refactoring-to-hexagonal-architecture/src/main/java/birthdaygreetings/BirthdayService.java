package birthdaygreetings;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import javax.mail.MessagingException;

// Fix: Divergent Change, Long Method, and Feature Envy
// BirthdayService now acts solely as an orchestrator (a Use Case).
// It delegates data access to EmployeeRepository and network logic to EmailService.
// The Long Parameter List in sendGreetings is eliminated since dependencies are injected.
public class BirthdayService {

    private final EmployeeRepository repository;
    private final EmailService emailService;

    public BirthdayService(EmployeeRepository repository, EmailService emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    public void sendGreetings(OurDate ourDate) throws IOException, ParseException, MessagingException {
        List<Employee> employees = repository.getEmployees();
        
        for (Employee employee : employees) {
            if (employee.isBirthday(ourDate)) {
                String recipient = employee.getEmail();
                String body = "Happy Birthday, dear %NAME%!".replace("%NAME%", employee.getFirstName());
                String subject = "Happy Birthday!";
                emailService.sendMessage("sender@here.com", subject, body, recipient);
            }
        }
    }

    public static void main(String[] args) {
        EmployeeRepository repository = new EmployeeRepository("employee_data.txt");
        EmailService emailService = new EmailService("localhost", 25);
        BirthdayService service = new BirthdayService(repository, emailService);
        
        try {
            service.sendGreetings(new OurDate("2008/10/08"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
