package nhs.application.assignment.mapper;

import nhs.application.assignment.model.FieldError;
import nhs.application.assignment.model.ErrorResponse;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;

import java.util.List;

@Component
public class ErrorResponseMapper {

    public ErrorResponse mapErrorResponse(Errors bindingResult) {
        List<FieldError> listFieldErrors = bindingResult.getFieldErrors()
                .stream().map(error -> new FieldError(
                        error.getField(),
                        error.getDefaultMessage(),
                        error.getRejectedValue())
                ).toList();

        List<String> listGlobalErrors = bindingResult.getGlobalErrors()
                .stream().map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        return new ErrorResponse(listFieldErrors, listGlobalErrors);
    }



}
