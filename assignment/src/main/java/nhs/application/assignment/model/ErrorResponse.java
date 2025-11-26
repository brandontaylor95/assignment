package nhs.application.assignment.model;

import lombok.Data;

import java.util.List;

@Data
public class ErrorResponse {
    List<FieldError> fieldErrors;
    List<String> globalErrors;
    public ErrorResponse(List<FieldError> fieldErrors, List<String> globalErrors) {
        this.fieldErrors = fieldErrors;
        this.globalErrors = globalErrors;
    }
}
