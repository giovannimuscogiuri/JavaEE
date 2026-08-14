package com.ekoclub.gestion.model;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Person {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private transient String password; // Don't serialize in JSON
    private String phoneNumber;
    private LocalDate joinedDate;
    private List<Role> roles = new ArrayList<>();

    public Long getId(){return id;}
    public void setId(Long i){id=i;}
    public String getFirstName(){return firstName;}
    public void setFirstName(String f){firstName=f;}
    public String getLastName(){return lastName;}
    public void setLastName(String l){lastName=l;}
    public String getEmail(){return email;}
    public void setEmail(String e){email=e;}
    public String getPassword(){return password;}
    public void setPassword(String p){password=p;}
    public LocalDate getJoinedDate(){return joinedDate;}
    public void setJoinedDate(LocalDate j){joinedDate=j;}
    public List<Role> getRoles(){return roles;}
    public void setRoles(List<Role> r){roles=r;}
    public boolean hasRole(String roleName) {
        return roles.stream().anyMatch(r -> r.getName().equals(roleName));
    }
}
