package service;

import entity.User;
import java.util.List;

public interface UserService {
    User saveUser(User user);
    User getUserById(Long id);
    List<User> getAllUsers();
    void deleteUser(Long id);
    User findByUsername(String username);
    User assignRoleToUser(Long userId, Long roleId);
}
