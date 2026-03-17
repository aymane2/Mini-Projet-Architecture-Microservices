package com.studinfo.jpa.jpa_test.repositories;

import java.util.List;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;

import com.studinfo.jpa.jpa_test.models.Todo;

public interface TodoClirnt {
    @GetExchange("/todoitems")
    List<Todo> getTodos();

    @PostExchange("/todoitems")
    Todo CreateTodo();

}
