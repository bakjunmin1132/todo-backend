package com.example.todolist.domain.todo;

import com.example.todolist.domain.user.User;
import com.example.todolist.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
    private final UserRepository userRepository;

    // 로그인한 유저의 Todo 생성
    @Transactional
    public TodoResponseDto createTodo(TodoRequestDto requestDto, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 유저입니다."));

        Todo todo = Todo.builder()
                .title(requestDto.getTitle())
                .completed(false)
                .user(user) // 유저 정보 연결
                .build();

        Todo savedTodo = todoRepository.save(todo);
        return new TodoResponseDto(savedTodo);
    }

    // 로그인한 유저의 Todo 목록만 조회
    @Transactional(readOnly = true)
    public List<TodoResponseDto> getTodos(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 유저입니다."));

        return todoRepository.findAllByUser(user).stream()
                .map(TodoResponseDto::new)
                .toList();
    }
}