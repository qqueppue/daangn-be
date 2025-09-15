package com.example.daangn_be.controller; 
  
import com.example.daangn_be.entity.User;  
import com.example.daangn_be.service.UserService;  
import org.springframework.beans.factory.annotation.Autowired;  
import org.springframework.web.bind.annotation.*;  
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
 
  
@RestController  
@RequestMapping("/api/users")  
public class UserController {  
  
    @Autowired  
    private UserService userService; 
  
    @GetMapping  
    public List<User> getAllUsers() {  
        return userService.getAllUsers();  
    }  
  
    @GetMapping("/{id}")  
    public User getUserById(@PathVariable Long id) {  
        return userService.getUserById(id);  
    } 
  
    @PostMapping  
    public String createUser(@RequestBody User user) {  
        int result = userService.createUser(user);  
        return result > 0 ? "User created successfully" : "Failed to create user";  
    } 
  
    @PutMapping("/{id}")  
    public String updateUser(@PathVariable Long id, @RequestBody User user) {  
        user.setId(id.toString());  
        int result = userService.updateUser(user);  
        return result > 0 ? "User updated successfully" : "Failed to update user";  
    } 
  
    @DeleteMapping("/{id}")  
    public String deleteUser(@PathVariable Long id) {  
        int result = userService.deleteUser(id);  
        return result > 0 ? "User deleted successfully" : "Failed to delete user";  
    }

    @GetMapping("path")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }

} 
