package com.example.daangn_be.service; 
  
import com.example.daangn_be.entity.User;  
import com.example.daangn_be.mapper.UserMapper;  
import org.springframework.beans.factory.annotation.Autowired;  
import org.springframework.stereotype.Service;  
import java.util.List; 
  
@Service  
public class UserService {  
  
    @Autowired  
    private UserMapper userMapper; 
  
    public List<User> getAllUsers() {  
        return userMapper.findAll();  
    }  
  
    public User getUserById(Long id) {  
        return userMapper.findById(id);  
    } 
  
    public int createUser(User user) {  
        return userMapper.insert(user);  
    }  
  
    public int updateUser(User user) {  
        return userMapper.update(user);  
    } 
  
    public int deleteUser(Long id) {  
        return userMapper.deleteById(id);  
    }  
} 
