package kh.edu.istad.restfulapi.exception;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestException<T> {

    private String message;

    private Integer statusCode;

    private LocalDateTime timestamp;

    private T detail;

}
