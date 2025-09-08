package HtmlFileController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DoctorPageController {

    @GetMapping("/doctor/dashboard")
    public String doctorDashboard() {
        return "doctor/doctor-dashboard";
    }

    @GetMapping("/doctor/appointments")
    public String doctorAppointments() {
        return "doctor/doctor-appointments";
    }

    @GetMapping("/doctor/queue")
    public String queueManagement() {
        return "doctor/queue-management";
    }
}
