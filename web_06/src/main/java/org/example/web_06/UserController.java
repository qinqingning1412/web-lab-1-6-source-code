package org.example.web_06;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/login")
    public String login(@RequestBody User user, HttpSession session) {
        User loginUser = userMapper.login(user.getUsername(), user.getPassword());
        if (loginUser != null) {
            session.setAttribute("currentUser", loginUser);
            if (loginUser.getRole() == 1) {
                return "redirect:/admin.html";
            } else {
                return "redirect:/user.html";
            }
        }
        return "redirect:/login.html";
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userMapper.getAllUsers();
    }

    @GetMapping("/user/{id}")
    public User getUser(@PathVariable Integer id) {
        return userMapper.getById(id);
    }

    @PutMapping("/update")
    public String updateUser(@RequestBody User user) {
        userMapper.update(user);
        return "更新成功";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userMapper.deleteById(id);
        return "删除成功";
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setRole(0);
        userMapper.register(user);
        return "注册成功";
    }
}