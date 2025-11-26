package nhs.application.assignment.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import nhs.application.assignment.model.UserInfo;

import java.util.Objects;

public class PasswordMatchGlobalValidator implements ConstraintValidator<PasswordConstraint, Object> {

    @Override
    public void initialize(PasswordConstraint constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Object o, ConstraintValidatorContext constraintValidatorContext) {
        UserInfo userInfo = (UserInfo) o;
        return (userInfo.getPassword() != null &&
                userInfo.getConfirmedPassword() !=null &&
                Objects.equals(userInfo.getPassword(), userInfo.getConfirmedPassword()));
    }
}
