package org.eduSmart;

public class Admin extends User{

    public Admin(String name, String email, String userId) {
        super(name, email, userId);
    }

    @Override
    void viewProfile() {
        System.out.println("Admin: " + getName());
    }

    public void removeUser(User user){
        System.out.println("Removed user " + user.getName());
    }

}
