package com.example.edu_tech.exception;
import com.example.edu_tech.vo.APIResponseVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String>globalException(Exception exception){
       return ResponseEntity.status(500).body(exception.getMessage());
    }


//    @ExceptionHandler(NullPointerException.class)
//    public ResponseEntity<APIResponseVO>nullPointerException(Exception exception){
//        APIResponseVO apiResponseVO=new APIResponseVO();
//        apiResponseVO.setResponse("Null pointer Exception");
//        apiResponseVO.setStatusCode(500);
//        apiResponseVO.setLocalDateTime(LocalDateTime.now());
//        return ResponseEntity.ok(apiResponseVO);
//    }

//    @ExceptionHandler(Errors)
//    public ResponseEntity<APIResponseVO>globalError(Error error){
//
//        APIResponseVO apiResponseVO=new APIResponseVO();
//        apiResponseVO.setStatusCode(500);
//        apiResponseVO.setResponse(error.getMessage());
//        apiResponseVO.setLocalDateTime(LocalDateTime.now());
//        return ResponseEntity.ok(apiResponseVO);
//    }

   // @ExceptionHandler(M)

//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponse> globalException(Exception exception) {
//        ErrorResponse error = new ErrorResponse(
//                exception.getMessage(),
//                LocalDateTime.now().toString(),
//                HttpStatus.INTERNAL_SERVER_ERROR.value()
//        );
//        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
//    }


    @ExceptionHandler(RoleNotFoundException.class)
    public ResponseEntity<APIResponseVO>roleNotFoundException(RoleNotFoundException roleNotFoundException){

        APIResponseVO apiResponseVO=new APIResponseVO();
        apiResponseVO.setStatusCode(500);
        apiResponseVO.setResponse("RoleNotFound");
        apiResponseVO.setLocalDateTime(LocalDateTime.now());

        return ResponseEntity.ok(apiResponseVO);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<APIResponseVO>userNotFoundException(UserNotFoundException userNotFoundException){
        APIResponseVO apiResponseVO=new APIResponseVO();
        apiResponseVO.setResponse("UserNOtFoundException");
        apiResponseVO.setLocalDateTime(LocalDateTime.now());
        apiResponseVO.setStatusCode(500);
        return  ResponseEntity.ok(apiResponseVO);
    }


}
