package org.example.web_07.controller;

import org.example.web_07.entity.User;
import org.example.web_07.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserMapper userMapper;

    // 首页：统一跳到登录页，避免访问根路径 404
    @GetMapping({"/", "/index"})
    public String index() {
        return "redirect:/login";
    }

    // 登录页面
    @GetMapping("/login")
    public String toLogin() {
        return "login";
    }

    // 处理登录
    @PostMapping("/login")
    public String login(String username, String password, Model model) {
        User user = userMapper.login(username, password);
        if (user != null) {
            if ("管理员".equals(user.getRole())) {
                return "redirect:/admin";
            } else {
                model.addAttribute("user", user);
                return "userInfo";
            }
        } else {
            model.addAttribute("msg", "账号或密码错误！");
            return "login";
        }
    }

    // 注册页面
    @GetMapping("/register")
    public String toRegister() {
        return "register";
    }

    // 处理注册
    @PostMapping("/register")
    public String register(User user, Model model) {
        if (userMapper.countByUsername(user.getUsername()) > 0) {
            model.addAttribute("msg", "该账号已存在，请换一个！");
            return "register";
        }
        userMapper.register(user);
        return "redirect:/login";
    }

    // 管理员页面
    @GetMapping("/admin")
    public String adminPage(Model model) {
        List<User> list = userMapper.findAll();
        model.addAttribute("userList", list);
        return "admin";
    }

    // 删除
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        userMapper.delete(id);
        return "redirect:/admin";
    }

    // 去修改页面
    @GetMapping("/edit/{id}")
    public String toEdit(@PathVariable int id, Model model) {
        User user = userMapper.findById(id);
        model.addAttribute("editUser", user);
        return "edit";
    }

    // 提交修改
    @PostMapping("/update")
    public String update(User user) {
        userMapper.update(user);
        return "redirect:/admin";
    }
}