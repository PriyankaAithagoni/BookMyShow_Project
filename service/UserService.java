package service;

import java.util.List;

import exception.InvalidLoginException;
import model.*;
import util.DataStore;
import util.IdGenerator;

public class UserService {

    public void registerUser(String username, String password) throws Exception {
        if (username == null || username.trim().isEmpty()) throw new Exception("Username cannot be empty.");
        if (username.length() < 3) throw new Exception("Username must be at least 3 characters.");
        if (password == null || password.trim().isEmpty()) throw new Exception("Password cannot be empty.");
        if (password.length() < 6) throw new Exception("Password must be at least 6 characters.");

        // Unique username
        for (User u : DataStore.users) {
            if (u.getUsername().equalsIgnoreCase(username)) throw new Exception("Username already exists.");
        }

        Customer customer = new Customer(IdGenerator.generateUserId(), username, password);
        DataStore.users.add(customer);
    }

    public User loginUser(String username, String password) throws InvalidLoginException {
        for (User u : DataStore.users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        throw new InvalidLoginException();
    }
}
