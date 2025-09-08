package HtmlFileController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PatientPageController {

    @GetMapping("/patient/dashboard")
    public String patientDashboard() {
        return "patient/patient-dashboard";
    }

    @GetMapping("/patient/book-appointment")
    public String bookAppointment() {
        return "patient/book-appointment";
    }

    @GetMapping("/patient/my-appointments")
    public String myAppointments() {
        return "patient/my-appointments";
    }

    @GetMapping("/patient/queue-status")
    public String queueStatus() {
        return "patient/queue-status";
    }
}
