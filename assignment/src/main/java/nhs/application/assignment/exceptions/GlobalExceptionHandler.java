package nhs.application.assignment.exceptions;

import lombok.AllArgsConstructor;
import nhs.application.assignment.mapper.ErrorResponseMapper;
import nhs.application.assignment.model.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
@AllArgsConstructor
public class GlobalExceptionHandler {

    private final ErrorResponseMapper errorResponseMapper;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleInvalidData(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().body(errorResponseMapper.mapErrorResponse(ex.getBindingResult()));
    }
}
