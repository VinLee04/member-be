package com.demo.app.exception;


import com.demo.app.dto.common.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.nio.file.AccessDeniedException;
import java.util.Objects;

@ControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(value = Exception.class)
//    ResponseEntity<ApiResponse<Void>> exception(Exception exception){
//        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
//                .code(ErrorCode.UNCATEGORIZED_EXCEPTION.getCode())
//                .status(ErrorCode.UNCATEGORIZED_EXCEPTION.getHttpStatus())
//                .message(ErrorCode.UNCATEGORIZED_EXCEPTION.getMessage()).build();
//        return ResponseEntity.ok().body(apiResponse);
//    }

    @ExceptionHandler(value = AppException.class)
    ResponseEntity<ApiResponse<Void>> appException(AppException exception) {
        String errorCodeMessage = exception.getErrorCode().getMessage();
        String additionalMessage = exception.getMessage();

        // Ghi log để kiểm tra giá trị của từng thông điệp
        System.out.println("Error Code Message: " + errorCodeMessage);
        System.out.println("Additional Message: " + additionalMessage);

        String message = errorCodeMessage;
        if (!additionalMessage.isEmpty() && !additionalMessage.equals(message)) {
            message += "\n" + additionalMessage;
        }

        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
                .code(exception.getErrorCode().getCode())
                .message(message)
                .status(exception.getErrorCode().getHttpStatus())
                .build();

        return ResponseEntity.status(exception.getErrorCode().getHttpStatus()).body(apiResponse);
    }



    @ExceptionHandler(value = AccessDeniedException.class)
    ResponseEntity<ApiResponse<Void>> accessDeniedException(AccessDeniedException exception) {
        ErrorCode errorCode = ErrorCode.UNAUTHORIZED;

        return ResponseEntity.ok()
                .body(ApiResponse.<Void>builder().code(errorCode.getCode()).message(errorCode.getMessage()).build());
    }

    @ExceptionHandler(value = AuthorizationDeniedException.class)
    ResponseEntity<ApiResponse<Void>> authorizationDeniedException(AuthorizationDeniedException exception) {
        ErrorCode errorCode = ErrorCode.UNAUTHORIZED;

        return ResponseEntity.ok()
                .body(ApiResponse.<Void>builder().code(errorCode.getCode()).message(errorCode.getMessage()).build());
    }

    //spring valication
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<ApiResponse<Void>> MethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        String enumkey = Objects.requireNonNull(exception.getFieldError()).getDefaultMessage();

        ErrorCode errorCode = ErrorCode.INVALID_KEY;
        try {
            errorCode = ErrorCode.valueOf(enumkey);
        } catch (IllegalArgumentException ignored) {

        }

        ApiResponse<Void> apiResponse = new ApiResponse<Void>();
        apiResponse.setCode(errorCode.getCode());
        apiResponse.setMessage(errorCode.getMessage());

        return ResponseEntity.ok().body(apiResponse);
    }
}