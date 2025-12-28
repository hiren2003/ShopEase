package com.example.ShopEase.User;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping(value = "/add-user", method = RequestMethod.POST)
    public String addUser(@RequestBody UserModel userModel){
        userService.addUser(userModel);
        return "redirect:sucess";
    }

    @RequestMapping(value = "update-user", method = RequestMethod.POST)
    public String updateUser(@RequestBody UserModel userModel){
        userService.updateUser(userModel);
        return "redirect:sucess";
    }

    @RequestMapping(value = "delete-user/{id}", method = RequestMethod.DELETE)
    public String deleteUser(@PathVariable int id){
        userService.deleteUser(id);
        return "redirect:sucess";
    }

}
