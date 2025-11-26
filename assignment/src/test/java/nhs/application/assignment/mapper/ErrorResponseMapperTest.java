package nhs.application.assignment.mapper;

import nhs.application.assignment.model.ErrorResponse;
import nhs.application.assignment.model.UserInfo;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.validation.SimpleErrors;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ErrorResponseMapperTest {

    private ErrorResponseMapper errorResponseMapper;

    private SimpleErrors errors;

    @BeforeEach
    public void beforeEach() {
        errorResponseMapper = new ErrorResponseMapper();
    }

    @Test
    public void shouldMapErrorResponseSuccessfullyWithNoErrors() {

        UserInfo userInfo = getUserInfo();
        errors = new SimpleErrors(userInfo);
        ErrorResponse errorResponse = errorResponseMapper.mapErrorResponse(errors);

        assertThat(errorResponse).isNotNull();
        assertThat(errorResponse.getFieldErrors().isEmpty()).isTrue();
        assertThat(errorResponse.getGlobalErrors().isEmpty()).isTrue();
    }

    @Test
    public void shouldMapErrorResponseSuccessfullyWithFieldErrors() {

        UserInfo userInfo = getUserInfo();
        errors = new SimpleErrors(userInfo);
        errors.rejectValue("email", "invalid email test");
        ErrorResponse errorResponse = errorResponseMapper.mapErrorResponse(errors);

        assertThat(errorResponse).isNotNull();
        assertThat(errorResponse.getFieldErrors().isEmpty()).isFalse();
        assertThat(errorResponse.getGlobalErrors().isEmpty()).isTrue();
    }

    @Test
    public void shouldMapErrorResponseSuccessfullyWithGlobalErrors() {

        UserInfo userInfo = getUserInfo();
        errors = new SimpleErrors(userInfo);
        errors.reject("invalid global error test");
        ErrorResponse errorResponse = errorResponseMapper.mapErrorResponse(errors);

        assertThat(errorResponse).isNotNull();
        assertThat(errorResponse.getFieldErrors().isEmpty()).isTrue();
        assertThat(errorResponse.getGlobalErrors().isEmpty()).isFalse();
    }


    private UserInfo getUserInfo() {
        return new UserInfo();
    }

}
