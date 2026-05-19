package model;

public abstract class User {

    private int id;
    private String name;
    private String email;
    private String password;
    private String role;

    public User(int id, String name, String email, String password, String role) {
        this.id       = id;
        this.name     = name;
        this.email    = email;
        this.password = password;
        this.role     = role;
    }

    public abstract void displayMenu();

    public int    getId() {
    	return id; 
    	}
    public String getName() { 
    	return name; 
    	}
    public String getEmail() { 
    	return email; 
    	}
    public String getPassword() {
    	return password; 
    	}
    public String getRole() { 
    	return role; 
    	}

    public void setId(int id) { 
    	this.id = id;
    	}

    public String toFileString() {
        return id + "," + name + "," + email + "," + password + "," + role;
    }

    public String toString() {
        return role + " - " + name + " (ID: " + id + ", Email: " + email + ")";
    }

}
