package net.dev.journalApp.controller;

import net.dev.journalApp.entity.User;
import net.dev.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @PostMapping("/create-user")
    public void createUser(@RequestBody User user){
        userService.saveNewUser(user);
    }

    @GetMapping("/check")
    public String status(){
        return "Chal raha hai.....";
    }
}
