package controller;

import entity.Role;
import service.RoleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles") // UI prefix
public class RoleUIController {

    private final RoleService roleService;

    public RoleUIController(RoleService roleService) {
        this.roleService = roleService;
    }

    // List all roles
    @GetMapping
    public String listRoles(Model model) {
        model.addAttribute("roles", roleService.getAllRoles());
        return "roles/role-list"; // Thymeleaf template: templates/roles/role-list.html
    }

    // Show add role form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("role", new Role());
        return "roles/role-form"; // templates/roles/role-form.html
    }

    // Handle add role submission
    @PostMapping("/add")
    public String addRole(@ModelAttribute Role role) {
        roleService.saveRole(role);
        return "redirect:/roles";
    }

    // Show edit role form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Role role = roleService.getRoleById(id);
        model.addAttribute("role", role);
        return "roles/role-form"; // reuse the same form
    }

    // Handle edit submission
    @PostMapping("/edit/{id}")
    public String updateRole(@PathVariable Long id, @ModelAttribute Role role) {
        role.setId(id); // ensure ID is set
        roleService.saveRole(role);
        return "redirect:/roles";
    }

    // Delete role
    @GetMapping("/delete/{id}")
    public String deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        return "redirect:/roles";
    }
}
