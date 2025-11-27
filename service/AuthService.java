package service;

import model.User;

public class AuthService {
    // Hardcoded users for demo; extend to file-based
    private static final User ADMIN = new User("admin", "admin123", "admin");
    private static final User STUDENT = new User("student", "student123", "student");

    public User authenticate(String username, String password, String role) {
        if (role.equals("admin") && username.equals(ADMIN.getUsername()) && password.equals(ADMIN.getPassword())) {
            return ADMIN;
        } else if (role.equals("student") && username.equals(STUDENT.getUsername()) && password.equals(STUDENT.getPassword())) {
            return STUDENT;
        }
        return null;
    }
}
