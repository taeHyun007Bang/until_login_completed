package com.wap.board.handler;

import com.wap.board.Exception.AlreadyUseLoginIdException;
import com.wap.board.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice//오류가 발생하면 여기서 감지하고 처리함
public class GlobalExceptionHandler {

  @ExceptionHandler(AlreadyUseLoginIdException.class)
  public ResponseEntity<ErrorResponse> handleLoginIdDuplicate(AlreadyUseLoginIdException ex){ //리턴형 ResponseEntity<ErrorResponse>
    ErrorResponse errorResponse = new ErrorResponse("LoginId_DUP", ex.getMessage());

    return ResponseEntity
        .status(HttpStatus.CONFLICT)
        .body(errorResponse);
  }

}
