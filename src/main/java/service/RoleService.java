package service;

import entity.Role;
import java.util.List;
public interface RoleService {
    Role saveRole(Role role);
    Role getRoleById(Long id);
    List<Role> getAllRoles();
    void deleteRole(Long id);
    Role findByName(String name);
}

