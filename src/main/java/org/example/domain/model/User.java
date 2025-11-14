package org.example.domain.model;

public class User {
    private final String id;
    private final String name;
    private final String email;
    private final int maxConcurrentLoans;

    public User(String id, String name, String email, int maxConcurrentLoans) {
        this.id = id; this.name = name; this.email = email; this.maxConcurrentLoans = maxConcurrentLoans;
    }
    public String getId(){ return id; }
    public String getName(){ return name; }
    public String getEmail(){ return email; }
    public int getMaxConcurrentLoans(){ return maxConcurrentLoans; }
}
