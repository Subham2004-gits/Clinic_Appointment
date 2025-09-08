package entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PostgreSQL BIGSERIAL
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name; // e.g., "ROLE_ADMIN", "ROLE_DOCTOR", "ROLE_PATIENT"

    
    @ManyToMany(mappedBy = "roles")
    @JsonIgnore 
    private Set<User> users = new HashSet<>();

    // ----- Getters & Setters -----
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Set<User> getUsers() {
        return users;
    }
    public void setUsers(Set<User> users) {
        this.users = users;
    }
}
