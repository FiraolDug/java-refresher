package Backend;

import java.io.Serializable;

public class User implements Serializable {
    private int id;
    private String userName;
    private String fullName;
    private String role;
    private String password;

    public User(int id, String userName, String fullName, String role, String password) {
        if (userName == null || userName.trim().isEmpty()) throw new IllegalArgumentException("Username cannot be empty");
        if (!isValidRole(role)) throw new IllegalArgumentException("Invalid role: " + role);
        this.id = id;
        this.userName = userName;
        this.fullName = fullName;
        this.role = role;
        this.password = password;
    }

    public User() {}

    private boolean isValidRole(String role) {
        return role != null && (role.equals("admin") || role.equals("teacher") || role.equals("student"));
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) {
        if (userName == null || userName.trim().isEmpty()) throw new IllegalArgumentException("Username cannot be empty");
        this.userName = userName;
    }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getRole() { return role; }
    public void setRole(String role) {
        if (!isValidRole(role)) throw new IllegalArgumentException("Invalid role: " + role);
        this.role = role;
    }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "User{id=" + id + ", userName='" + userName + "', fullName='" + fullName + "', role='" + role + "'}";
    }
}