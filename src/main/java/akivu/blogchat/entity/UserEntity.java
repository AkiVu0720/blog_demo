package akivu.blogchat.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "Uses")
@Data
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;
    @Column(unique = true,nullable = false)
    private String username;
    @Column(nullable = false)
    private String password;
    private String email;
    @ManyToOne
    @JoinColumn(name = "roleId")
    private RoleEntity role;

}
