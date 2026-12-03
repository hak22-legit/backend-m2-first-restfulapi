package kh.edu.istad.restfulapi.exception;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RestErrorResponse<T> {

    private String message;
    private Integer status;
    private LocalDateTime timestamp;
    private T details;

}
