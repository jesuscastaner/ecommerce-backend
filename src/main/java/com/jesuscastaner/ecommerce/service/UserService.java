package com.jesuscastaner.ecommerce.service;

import com.jesuscastaner.ecommerce.model.User;
import com.jesuscastaner.ecommerce.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing {@link User} entities.
 */
@Service
public class UserService implements UserDetailsService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Load user details by username for authentication.
     *
     * @param username The username of the user
     * @return The {@link UserDetails} of the user
     * @throws UsernameNotFoundException if the user is not found
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repo
            .findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }

    /**
     * Retrieve all users.
     *
     * @return List of all users
     */
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    /**
     * Retrieve a user by its username.
     *
     * @param username The username of the user to retrieve
     * @return An Optional containing the user if found, or empty if not found
     */
    public Optional<User> getUserByUsername(String username) {
        return repo.findByUsername(username);
    }

    /**
     * Create a new user.
     *
     * @param user The user to create
     * @return The created user
     * @throws IllegalArgumentException if an user with the same username already exists
     */
    public User createUser(User user) {
        if (repo.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un admin con ese nombre");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repo.save(user);
    }

    /**
     * Delete a user by its username.
     *
     * @param username The username of the user to delete
     * @return True if the user was deleted, false if not found
     */
    public boolean deleteUserByUsername(String username) {
        return repo.findByUsername(username).map(user -> {
            repo.delete(user);
            return true;
        }).orElse(false);
    }
}
