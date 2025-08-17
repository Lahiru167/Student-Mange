package org.lahiru.studentmanagement.Contoller;


import org.lahiru.studentmanagement.Entities.User;
import org.lahiru.studentmanagement.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service = service;
    }

    @GetMapping
    public List<User> getAll(){
        return service.getAllUser();
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getone(@PathVariable Long id){
        User user= service.getUserById(id);
        if(user !=null){
            return ResponseEntity.ok(user);
        }else {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping
    public ResponseEntity<User> create(@RequestBody User user){
        if (user.getName() == null || user.getStatus()== null){
            return ResponseEntity.badRequest().build();
        }
        User createUser = service.addUser(user);
        return new ResponseEntity<>(createUser, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User user){
        User updateUser = service.updateUser(id,user);
        if (updateUser !=null){
            return ResponseEntity.ok(updateUser);
        }else {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        service.deleteUser(id);
        return ResponseEntity.ok("User deleted"+id);
    }
}
