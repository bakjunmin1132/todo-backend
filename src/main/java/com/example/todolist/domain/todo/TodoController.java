package com.example.todolist.domain.todo;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    // Todo 생성 (JWT 인증 필요)
    @PostMapping
    public TodoResponseDto createTodo(@RequestBody TodoRequestDto requestDto,
                                      @AuthenticationPrincipal String username) {
        return todoService.createTodo(requestDto, username);
    }

    // 내 Todo 목록 조회 (JWT 인증 필요)
    @GetMapping
    public List<TodoResponseDto> getTodos(@AuthenticationPrincipal String username) {
        return todoService.getTodos(username);
    }
}