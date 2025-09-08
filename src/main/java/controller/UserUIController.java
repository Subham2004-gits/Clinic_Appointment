package controller;

import entity.User;
//import entity.Role;
import service.UserService;
import service.RoleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserUIController {

    private final UserService userService;
    private final RoleService roleService;

    public UserUIController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    // List users
    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users/user-list";
    }

    // Show add user form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("roles", roleService.getAllRoles());
        return "users/user-form";
    }

    // Save user
    @PostMapping("/add")
    public String saveUser(@ModelAttribute("user") User user,
                           @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {

        // Step 1: Save user to generate ID
        User savedUser = userService.saveUser(user);

        // Step 2: Assign roles if any
        if (roleIds != null) {
            for (Long roleId : roleIds) {
                userService.assignRoleToUser(savedUser.getId(), roleId);
            }
        }

        return "redirect:/users";
    }

    // Show edit user form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        User user = userService.getUserById(id);
        if (user == null) return "redirect:/users";
        model.addAttribute("user", user);
        model.addAttribute("roles", roleService.getAllRoles());
        return "users/user-form";
    }

    // Update user
    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id,
                             @ModelAttribute("user") User user,
                             @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {
        user.setId(id); // ensure ID is set
        User savedUser = userService.saveUser(user);

        // Remove all existing roles and assign new
        savedUser.getRoles().clear();
        if (roleIds != null) {
            for (Long roleId : roleIds) {
                userService.assignRoleToUser(savedUser.getId(), roleId);
            }
        }
        return "redirect:/users";
    }

    // Delete user
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}
