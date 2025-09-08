package HtmlFileController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminPageController {

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin/admin-dashboard";
    }

    @GetMapping("/admin/doctors")
    public String doctorList() {
        return "admin/doctor-list";
    }

    @GetMapping("/admin/patients")
    public String patientList() {
        return "admin/patient-list";
    }

    @GetMapping("/admin/appointments")
    public String appointmentList() {
        return "admin/appointment-list";
    }
}
