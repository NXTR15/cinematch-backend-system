package com.abieldev.cinematch.exceptions;

import com.abieldev.responseutilwithglobalerrorspringjwt.ResponseUtil;
import com.abieldev.responseutilwithglobalerrorspringjwt.exceptions.JwtAuthenticationException;
import com.abieldev.responseutilwithglobalerrorspringjwt.exceptions.ResourceDuplicateException;
import com.abieldev.responseutilwithglobalerrorspringjwt.exceptions.ResourceNotFoundException;
import com.abieldev.responseutilwithglobalerrorspringjwt.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalCustomException
{
    // Error Response

    // This exception is thrown when any ResourceNotFoundException occurs
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlerResourceNotFound(ResourceNotFoundException e)
    {
        return ResponseUtil.buildErrorResponse(
                HttpStatus.NOT_FOUND,
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                List.of(e.getMessage())
        );
    }

    @ExceptionHandler(ResourceDuplicateException.class)
    public ResponseEntity<ErrorResponse> handlerResourceDuplication(ResourceDuplicateException e)
    {
        return ResponseUtil.buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                List.of(e.getMessage())
        );
    }

    // If Endpoint is false (e.g 10x not 10)
    // This exception is thrown when any MethodArgumentTypeMismatchException occurs
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex
    )
    {

        String paramName = ex.getName();
        Object invalidValue = ex.getValue();
        String requiredType = ex.getRequiredType() != null
                ? ex.getRequiredType().getSimpleName()
                : "unknown";

        String error;

        error = buildTypeMismatchErrorMessage(requiredType, paramName, invalidValue);

        return ResponseUtil.buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Bad Request",
                List.of(error)
        );
    }

    // Validation Errors (@Valid, @NotNull, @NotBlank)
    // This exception is thrown when any MethodArgumentNotValid occurs
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException ex)
    {

        List<String> errors = new ArrayList<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.add(fieldName + ": " + errorMessage);
        });

        return ResponseUtil.buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Bad Request",
                errors
        );
    }

    private static String buildTypeMismatchErrorMessage(String requiredType, String paramName, Object invalidValue) {
        String error;
        if ("Long".equals(requiredType) || "Integer".equals(requiredType)) {
            error = String.format(
                    "Parameter '%s' must be a valid number. Invalid value: '%s'",
                    paramName,
                    invalidValue
            );
        } else {
            error = String.format(
                    "Invalid value '%s' for parameter '%s'. Expected type: %s",
                    invalidValue,
                    paramName,
                    requiredType
            );
        }
        return error;
    }

    // ResponseStatusException
    // This exception is thrown when any ResponseStatusException occurs
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleResponseStatus(ResponseStatusException ex)
    {
        HttpStatus status = ex.getStatusCode() != null ? (HttpStatus) ex.getStatusCode() : HttpStatus.BAD_REQUEST;
        String message = ex.getReason() != null ? ex.getReason() : status.getReasonPhrase();
        return ResponseUtil.buildErrorResponse(status, message, List.of(message));
    }

    // Server-side Exception (500)
    // This exception is thrown when any Exception from server side occurs
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex)
    {
        // 403 -> Forbidden, Role related error
        if(ex instanceof AccessDeniedException){
            throw (AccessDeniedException) ex;
        }

        // 401 -> Unauthorized, Token related error
        if(ex instanceof AuthenticationException)
        {
            throw (AuthenticationException) ex;
        }

        List<String> errors = List.of("Internal server error : " + ex.getMessage());
        return ResponseUtil.buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                errors
        );
    }

    // 401 -> Bad Credentials (login)
    @ExceptionHandler({BadCredentialsException.class, UsernameNotFoundException.class})
    public ResponseEntity<ErrorResponse> handleBadCredentials(BadCredentialsException ex) {
        return ResponseUtil.buildErrorResponse(
                HttpStatus.UNAUTHORIZED,
                "Invalid username or password",
                List.of(ex.getMessage())
        );
    }

    // 401 -> Bad Credentials (Broken Signature or Invalid Signature)
    @ExceptionHandler(JwtAuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleJwtError(JwtAuthenticationException ex) {
        return ResponseUtil.buildErrorResponse(
                HttpStatus.UNAUTHORIZED,
                "Invalid or expired token",
                List.of(ex.getMessage())
        );
    }


    // 403 -> Locked or Disabled account
    @ExceptionHandler({LockedException.class, DisabledException.class})
    public ResponseEntity<ErrorResponse> handleAccountLocked(Exception ex) {
        return ResponseUtil.buildErrorResponse(
                HttpStatus.FORBIDDEN,
                "Account is locked or disabled",
                List.of(ex.getMessage())
        );
    }
}
