package com.wap.board.controller;

import com.wap.board.dto.UserDTO;
import com.wap.board.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board")

public class UserController {
  private final UserService userService;

  @GetMapping("/login")
  public String loginForm() {
	return "login";
  }

  //로그인 필터가 가로채서 처리하기 때문에 주석처리
//  @PostMapping("/login_process")
//  public String login(@ModelAttribute UserDTO userDTO){
//    return "login";
//  }

  @GetMapping("/signup")
  public String signupForm() {
	return "signup";
  }

  @PostMapping("/signup")
  public String save(@ModelAttribute UserDTO userDTO) {
    userService.signup(userDTO);
	return "login";
  }


}
