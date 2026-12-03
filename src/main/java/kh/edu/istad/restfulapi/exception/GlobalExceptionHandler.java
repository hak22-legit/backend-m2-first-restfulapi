package kh.edu.istad.restfulapi.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e) {
        log.error("Error");

        RestException<?> response = RestException.builder()
                .message("Bussiness Logic Error !")
                .statusCode(e.getStatusCode().value())
                .timestamp(LocalDateTime.now())
                .detail(e.getReason())
                .build();


        return ResponseEntity.status(e.getStatusCode().value()).body(response);
    }

}
