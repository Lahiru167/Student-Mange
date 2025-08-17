package org.lahiru.studentmanagement.Service;


import org.lahiru.studentmanagement.Entities.User;
import org.lahiru.studentmanagement.repo.UserRepo;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class UserService {

    private final UserRepo repo;

    public UserService (UserRepo repo){
        this.repo = repo;

    }

    public List<User> getAllUser(){
        return repo.findAll();

    }
    public User getUserById(Long id){
        return repo.findById(id).orElse(null);
    }
    public User addUser(User user){
        return repo.save(user);
    }
    public User updateUser(Long id, User newUser){
        return repo.findById(id).map(user -> {
            user.setName(newUser.getName());
            user.setAge(newUser.getAge());
            user.setStatus(newUser.getStatus());
            return repo.save(user);
        }).orElse(null);
    }

    public void deleteUser(Long id){
        repo.deleteById(id);
    }
}
