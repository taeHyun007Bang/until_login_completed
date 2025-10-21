package com.wap.board.jwt;


import jakarta.servlet.FilterChain;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Slf4j
public class LoginFilter extends UsernamePasswordAuthenticationFilter {

  private final AuthenticationManager authenticationManager;
  public  LoginFilter(AuthenticationManager authenticationManager){
    this.authenticationManager = authenticationManager;
    super.setFilterProcessesUrl("/board/login_process");
    super.setUsernameParameter("user_id");
    super.setPasswordParameter("user_pw");
  }

  @Override
  public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException{

    String username = obtainUsername(request); // 필터체인의 과정중 유저 이름과 비밀번호를 가져옴
    String password = obtainPassword(request);

    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, password, null);//사용자 인증을 하기 위한 UsernamePasswordAuthenticationToken의 객체 authToken 생성

    return authenticationManager.authenticate(authToken);// authenticationManager에게 반환하여 인증을 요청한다
  }

  @Override //로그인 성공시 실행되는부분
  protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authentication) throws IOException {
    System.out.print("로그인성공");
    response.sendRedirect("/");
  }

  @Override//로그인 실패시 실행되는부분
  protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, AuthenticationException failed) throws IOException {
    System.out.print("로그인실패");
    response.sendRedirect("/board/login");
  }

}
