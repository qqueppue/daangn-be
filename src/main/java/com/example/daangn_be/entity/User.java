package com.example.daangn_be.entity; 
  
import lombok.Data;  
import lombok.NoArgsConstructor;  
import lombok.AllArgsConstructor; 
  
@Data  
@NoArgsConstructor  
@AllArgsConstructor  
public class User { 
    private String id;
    private String password;
    private String username;
    private String nickname;
    private String user_image;
    private String location;
    private String role;
    private Float temperature;
    private String created_at;
} 
