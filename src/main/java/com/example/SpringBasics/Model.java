package com.example.SpringBasics;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="Users")
public class Model{
    @Id
    private  String id;
    private  String name;
    private   Integer age;
    private String email;
    private String username;
    private String password;

    public Model(String name,int age,String email,String username,String password){
        this.name=name;
        this.age=age;  
        this.email=email;
        this.username=username;
        this.password=password; 
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age; 
    }

    public String getId(){
        return id;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;   
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;       
    }
    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username=username;         
    }
    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password=password;
    }
}