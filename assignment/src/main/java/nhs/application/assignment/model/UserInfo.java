package nhs.application.assignment.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import nhs.application.assignment.validation.PasswordConstraint;

@Data
@PasswordConstraint
public class UserInfo {

    private static final String MIN_PASSWORD_MESSAGE = "Please enter a password that is at least 8 characters long";

    @Email(message = "Please provide a valid email address")
    @NotEmpty(message = "Please enter an email address")
    private String email;

    @Size(min = 8, message = MIN_PASSWORD_MESSAGE)
    private String password;

    private String confirmedPassword;

}
