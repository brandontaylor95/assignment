package nhs.application.assignment.validation;


import com.github.javafaker.Faker;
import nhs.application.assignment.model.UserInfo;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class PasswordMatchGlobalValidatorTest {

    private PasswordMatchGlobalValidator validator = new PasswordMatchGlobalValidator();
    private final Faker faker = new Faker();

    @Test
    public void passwordMatchGlobalValidatorTestShouldPass() {
        // Given
        String password = faker.internet().password();

        UserInfo userInfo = getUserInfo();
        userInfo.setPassword(password);
        userInfo.setConfirmedPassword(password);
        userInfo.setEmail(faker.internet().emailAddress());

        // When
        boolean result = validator.isValid(userInfo, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    public void passwordMatchGlobalValidatorTestShouldFail() {
        // Given
        String password = faker.internet().password();

        // Faker provides a different random password every time it is called
        String confirmedPassword = faker.internet().password();
        UserInfo userInfo = getUserInfo();
        userInfo.setPassword(password);
        userInfo.setConfirmedPassword(confirmedPassword);
        userInfo.setEmail(faker.internet().emailAddress());

        // When
        boolean result = validator.isValid(userInfo, null);

        // Then
        assertThat(result).isFalse();

    }

    @Test
    public void passwordMatchGlobalValidatorTestShouldFailWithNullPassword() {
        // Given
        String password = null;
        String confirmedPassword = faker.internet().password();
        UserInfo userInfo = getUserInfo();
        userInfo.setPassword(password);
        userInfo.setConfirmedPassword(confirmedPassword);
        userInfo.setEmail(faker.internet().emailAddress());

        // When
        boolean result = validator.isValid(userInfo, null);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    public void passwordMatchGlobalValidatorTestShouldFailWithNullConfirmedPassword() {
        // Given
        String password = faker.internet().password();
        String confirmedPassword = null;
        UserInfo userInfo = getUserInfo();
        userInfo.setPassword(password);
        userInfo.setConfirmedPassword(confirmedPassword);
        userInfo.setEmail(faker.internet().emailAddress());

        // When
        boolean result = validator.isValid(userInfo, null);

        // Then
        assertThat(result).isFalse();
    }

    private UserInfo getUserInfo(){
        return new UserInfo();
    }
}
