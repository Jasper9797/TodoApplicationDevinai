package com.example.todo.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.todo.dto.TodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.exception.TodoNotFoundException;
import com.example.todo.repository.TodoRepository;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TodoServiceTest {

    @Autowired
    private TodoService todoService;

    @Autowired
    private TodoRepository todoRepository;

    @BeforeEach
    void cleanUp() {
        todoRepository.deleteAll();
    }

    @Test
    void createTodo_persistsAndReturnsResponse() {
        TodoResponse created = todoService.createTodo(new TodoRequest("Write tests", "JUnit", false));

        assertThat(created.getId()).isNotNull();
        assertThat(created.getTitle()).isEqualTo("Write tests");
        assertThat(created.isCompleted()).isFalse();
        assertThat(created.getCreatedAt()).isNotNull();
        assertThat(todoRepository.count()).isEqualTo(1);
    }

    @Test
    void getAllTodos_returnsAllPersistedTodos() {
        todoService.createTodo(new TodoRequest("A", null, false));
        todoService.createTodo(new TodoRequest("B", null, true));

        List<TodoResponse> all = todoService.getAllTodos();

        assertThat(all).hasSize(2);
        assertThat(all).extracting(TodoResponse::getTitle).containsExactlyInAnyOrder("A", "B");
    }

    @Test
    void getTodoById_returnsTodo() {
        TodoResponse created = todoService.createTodo(new TodoRequest("Find me", null, false));

        TodoResponse found = todoService.getTodoById(created.getId());

        assertThat(found.getId()).isEqualTo(created.getId());
        assertThat(found.getTitle()).isEqualTo("Find me");
    }

    @Test
    void getTodoById_whenMissing_throws() {
        assertThatThrownBy(() -> todoService.getTodoById(999L))
                .isInstanceOf(TodoNotFoundException.class);
    }

    @Test
    void updateTodo_modifiesExistingTodo() {
        TodoResponse created = todoService.createTodo(new TodoRequest("Old", "old desc", false));

        TodoResponse updated = todoService.updateTodo(created.getId(),
                new TodoRequest("New", "new desc", true));

        assertThat(updated.getId()).isEqualTo(created.getId());
        assertThat(updated.getTitle()).isEqualTo("New");
        assertThat(updated.getDescription()).isEqualTo("new desc");
        assertThat(updated.isCompleted()).isTrue();
    }

    @Test
    void updateTodo_whenMissing_throws() {
        assertThatThrownBy(() -> todoService.updateTodo(999L, new TodoRequest("x", null, false)))
                .isInstanceOf(TodoNotFoundException.class);
    }

    @Test
    void deleteTodo_removesTodo() {
        TodoResponse created = todoService.createTodo(new TodoRequest("Delete me", null, false));

        todoService.deleteTodo(created.getId());

        assertThat(todoRepository.existsById(created.getId())).isFalse();
    }

    @Test
    void deleteTodo_whenMissing_throws() {
        assertThatThrownBy(() -> todoService.deleteTodo(999L))
                .isInstanceOf(TodoNotFoundException.class);
    }
}
