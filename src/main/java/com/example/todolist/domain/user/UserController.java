package com.example.todolist.domain.user;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 회원가입 API
    @PostMapping("/signup")
    public String signup(@RequestBody UserRequestDto requestDto) {
        userService.signup(requestDto);
        return "회원가입 성공!";
    }

    // 🔑 로그인 API
    @PostMapping("/login")
    public String login(@RequestBody UserRequestDto requestDto) {
        // 로그인 성공 시 발급된 JWT 토큰 문자열이 응답으로 나갑니다.
        return userService.login(requestDto);
    }
}