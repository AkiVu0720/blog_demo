package akivu.blogchat.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity(name = "role")
@Data
public class RoleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int roleId;
    @Enumerated
    private ERole roleName;
    @OneToMany(mappedBy = "role")
    @JsonIgnore
    private Set<UserEntity> users;
}
