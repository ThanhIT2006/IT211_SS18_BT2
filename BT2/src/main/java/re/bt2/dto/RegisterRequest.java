package re.bt2.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank
    private String phone;

    @NotBlank
    private String password;

    @Email
    @NotBlank
    private String email;

    /**
     * ROLE_USER, ROLE_STAFF hoặc ROLE_ADMIN
     */
    private String role;
}