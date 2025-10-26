package com.simplilearn.spring.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.simplilearn.spring.model.User;
import com.simplilearn.spring.repository.UserRepository;

@Service
public class UserService {

    UserRepository repository;

    UserService(UserRepository repository){
        this.repository = repository;
    }

    public List<User> findAll(){

        /*
         * Business Logic
         */

        return repository.findAll();
    }

    public void save(User user){

        /*
         * Business Logic
         */

        validate(user);
        user.setStatus("A");
        repository.save(user);
    }

    public Optional<User> findByUsername(User user){

        return repository.findByIdUserNotAndUsernameIgnoreCase(user.getIdUser(), user.getUsername());
    }

    public Optional<User> findById(int id) {

        return repository.findById(id);
    }

    public void update(User user){

        /*
         * Business Logic
         */

        validate(user);

        var oldUser = repository.findById(user.getIdUser());

        user.setPassword(oldUser.get().getPassword());
        user.setStatus(oldUser.get().getStatus());

        repository.save(user);
    }

    public void delete(int id){

        /*
         * Business Logic
         */

        repository.deleteById(id);
    }


    private void validate(User user) {
        // validate user data
        if (user.getUsername() == null || user.getUsername().isEmpty() ||
            user.getFirstName() == null || user.getFirstName().isEmpty()  ||
            user.getLastName() == null || user.getLastName().isEmpty()) {
            throw new IllegalArgumentException("Invalid user data");
        }

    }
}