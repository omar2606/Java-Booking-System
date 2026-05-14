
package com.mycompany.project_main;


public  abstract class User {
        private String userId;
        private String name;
        private String phone;

    
    public User(){}
    
    public User(String userId, String name, String phone) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
    }
    
    void DisplayUserDetails(){ 
        System.out.println("User ID: "+ userId);
        System.out.println("Name: "+ name);
        System.out.println("Phone: "+ phone);
    }
    
    @Override
    public String toString(){
        return name;
    }
}
