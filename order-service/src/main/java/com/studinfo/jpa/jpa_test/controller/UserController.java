package com.studinfo.jpa.jpa_test.controller;

import org.springframework.web.bind.annotation.RestController;

import com.studinfo.jpa.jpa_test.models.Todo;
import com.studinfo.jpa.jpa_test.models.User;
import com.studinfo.jpa.jpa_test.repositories.TodoClirnt;
import com.studinfo.jpa.jpa_test.repositories.UserRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
public class UserController {
    @Autowired
    private UserRepository repository;

    @Autowired
    private TodoClirnt restClient;
    
    @GetMapping("users")
    public List<User> getAllusers() {
        return repository.findAll();
    }
    @GetMapping("/usertodo")
    public List<Todo> getTodos()
{
    return restClient.getTodos();
}  

    @GetMapping("users/{id}")
    public User getUserById(@PathVariable Long id) {
        return repository.findById(id).get();
    }
        @GetMapping("user/{email}")
    public User getUserByEmail(@PathVariable String email) {
        return repository.findUserByEmail(email);
    }
    @PostMapping("users")
    public void postUSer(@RequestBody User user) {
    
        
        repository.save(user);
    }
    
    @DeleteMapping("users/{id}")
    public void deleteByID(@PathVariable Long id){
        repository.deleteById(id);
    }
    @PutMapping("path/{id}")
    public void putMethodName(@PathVariable Long id, @RequestBody User entity) {
        //TODO: process PUT request
        
        repository.save(entity);
    }

}
