package in.ashokit.controller;

import in.ashokit.model.User;
import in.ashokit.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping(value = "/")
    public String returnIndexPage() {
        return "index";
    }

    @GetMapping(value = "/register")
    public String returnRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping(value = "/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        userService.register(user);
        model.addAttribute("message", "Registration Successful! Please login");
        return "success";
    }

    @GetMapping(value = "/login")
    public String returnLoginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping(value = "/login")
    public String loginUser(@ModelAttribute User user, Model model) {
        User userFromDB = userService.login(user.getEmail(), user.getPassword());
        if (userFromDB != null) {
            model.addAttribute("name", userFromDB.getName());
            return "welcome";
        }
        else {
            model.addAttribute("message", "Wrong email or password");
            return "login";
        }
    }

}
