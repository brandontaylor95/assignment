package nhs.application.assignment.model;

/**
 * @param field We will be mapping to these in our ErrorResponse class using the BindingResult
 */
public record FieldError(String field, String message, Object rejectedValue) {

}
