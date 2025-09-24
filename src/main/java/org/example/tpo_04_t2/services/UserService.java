package org.example.tpo_04_t2.services;

import org.example.tpo_04_t2.domain.User;
import org.example.tpo_04_t2.exceptions.ResourceNotFoundException;
import org.example.tpo_04_t2.infrastructure.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public List<User> getAllUsersByEmail(String email) {
        return userRepository.findAllByEmail(email);
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(Long id, User user) {
        return userRepository.findById(id)
                .map(user1 -> {
                    user1.setEmail(user.getEmail());
                    user1.setManagedBlog(user.getManagedBlog());
                    System.out.println("User with id " + id + " updated");
                    return userRepository.save(user1);
                }).orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
    }


    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User with id " + id + " not found");
        }
        System.out.println("User with id " + id + " deleted!");
        userRepository.deleteById(id);
    }


}
