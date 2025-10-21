package com.wap.board.dto;

public class ErrorResponse {
  public String code;
  public String message;

  public ErrorResponse(String code, String message){
    this.code = code;
    this.message = message;
  }
  public String getCode(){
    return code;
  }
  public String getMessage(){
    return message;
  }
}
