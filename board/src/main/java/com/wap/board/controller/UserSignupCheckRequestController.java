package com.wap.board.controller;

import com.wap.board.dto.UserSignupCheckRequestDTO;
import com.wap.board.service.UserService;
import com.wap.board.service.UserSignupCheckRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserSignupCheckRequestController {

  private final UserSignupCheckRequestService userSignupCheckRequestService;
  public UserSignupCheckRequestController(UserSignupCheckRequestService  userSignupCheckRequestService){
    this.userSignupCheckRequestService = userSignupCheckRequestService;
  }

  @PostMapping("/checkLoginId")//checkLoginId로 요청이 왔을때 checkUserIdDuplicate 라는 메소드를 불러와서 아이디가 있는지 없는지 아이디,불린 형으로 리턴해준다
  public ResponseEntity<Map<String,Boolean>> checkUserIdDuplicate(@RequestBody UserSignupCheckRequestDTO requestDto){//@RequestBody는 body에 담겨져 오는 JSON 데이터를 DTO 객체로 자동으로 변환해준다.
    boolean isDuplicate = userSignupCheckRequestService.checkUserIdDuplicate(requestDto.getSignupUserId());

    Map<String, Boolean> response = new HashMap<>();
    response.put("isDuplicate", isDuplicate);

    return ResponseEntity.ok(response);//{"isDuplicate", true} {"isDuplicate", false} 이런식으로 반환해줌
  }

}
