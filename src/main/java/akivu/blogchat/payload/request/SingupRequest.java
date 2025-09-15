package akivu.blogchat.payload.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
@Data
public class SingupRequest {
    @NotNull(message = "Not null")
    private String username;
    @NotNull(message = "Not null")
    @Length(min = 8)
    private String password;
    @NotNull(message = "Email not null")
    @NotEmpty(message = "Email not Empty")
    @Email
    private String email;
}
