package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class LoginController {
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String checkLoginPage(@RequestParam String username,@RequestParam String password,Model model){
        if(username.equals("admin") && password.equals("1234")){
            model.addAttribute("message","Login Successful");
            return "success";
        }else{
            model.addAttribute("message","Invalid Login");
            return "login";
        }
    }
}
