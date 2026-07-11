package ma.enset.springangularjwspringsecurity.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ApiErrorResponse handleCustomerNotFound(CustomerNotFoundException exception) {
        return buildError(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(BankAccountNotFoundException.class)
    public ApiErrorResponse handleBankAccountNotFound(BankAccountNotFoundException exception) {
        return buildError(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(BalanceNotSufficientException.class)
    public ApiErrorResponse handleBalanceNotSufficient(BalanceNotSufficientException exception) {
        return buildError(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiErrorResponse handleValidation(MethodArgumentNotValidException exception) {
        Map<String, String> details = new LinkedHashMap<>();
        for (FieldError error : exception.getBindingResult().getFieldErrors()) {
            details.put(error.getField(), error.getDefaultMessage());
        }
        ApiErrorResponse response = buildError(HttpStatus.BAD_REQUEST, "Validation failed");
        response.setDetails(details);
        return response;
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiErrorResponse handleConstraintViolation(ConstraintViolationException exception) {
        ApiErrorResponse response = buildError(HttpStatus.BAD_REQUEST, "Constraint violation");
        response.setDetails(new LinkedHashMap<>());
        return response;
    }

    private ApiErrorResponse buildError(HttpStatus status, String message) {
        ApiErrorResponse response = new ApiErrorResponse();
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(status.value());
        response.setError(status.getReasonPhrase());
        response.setMessage(message);
        return response;
    }
}
