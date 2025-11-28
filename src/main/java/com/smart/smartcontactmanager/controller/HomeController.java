package com.smart.smartcontactmanager.controller;

import com.smart.smartcontactmanager.helper.Message;
import com.smart.smartcontactmanager.models.User;
import com.smart.smartcontactmanager.repo.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {
    @Autowired
    private UserRepository userRepository;

    @RequestMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Home-Smart Contact Manager");
        return "home";
    }

    @RequestMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About-Smart Contact Manager");
        return "about";
    }

    @RequestMapping("/signup")
    public String signup(Model model) {
        model.addAttribute("title", "SignUp-Smart Contact Manager");
        model.addAttribute("user", new User());
        return "signup";
    }


    //Handler for registering user
    @PostMapping("/do_register")
    public String registerValue(@Valid @ModelAttribute("user") User user, BindingResult result, @RequestParam(value = "agreement", defaultValue = "false") boolean agreement, Model model, HttpSession session) {

        try {
            if (!agreement) {
//                System.out.println("You have not agreed terms and conditions...");
                throw new Exception("You have not agreed terms and conditions...");
            }


            if (result.hasErrors()) {
                model.addAttribute("user", user);
                return "signup";
            }
            user.setRole("USER_ROLE");
            user.setEnabled(true);
            user.setImageUrl("default.png");

            System.out.println("Agreement " + agreement);
            System.out.println("User " + user);

//            User result = this.userRepository.save(user);

            this.userRepository.save(user);
            model.addAttribute("user", new User());
            session.setAttribute("message", new Message("Successfully Registered!!!", "alert-success"));
            return "signup";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("user", user);
            session.setAttribute("message", new Message("Something went wrong!!!" + e.getMessage(), "alert-error"));
            return "signup";
        }
    }
}
