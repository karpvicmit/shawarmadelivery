package com.karpenko.shawarmadelivery.presentation.controller;

import com.karpenko.shawarmadelivery.conf.AuthUtils;
import com.karpenko.shawarmadelivery.domain.exception.UserAlreadyExistsException;
import com.karpenko.shawarmadelivery.domain.model.User;
import com.karpenko.shawarmadelivery.presentation.service.SessionInfoService;
import com.karpenko.shawarmadelivery.presentation.service.UserService;
import com.karpenko.shawarmadelivery.presentation.service.dto.UserDto;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Controller
@RequestMapping("/users") //localhost:8081/users
public class UserController {

    private final UserService userService;
    private final AuthUtils authUtils;
    private final SessionInfoService sessionInfoService;

    public UserController(UserService userService, AuthUtils authUtils, SessionInfoService sessionInfoService) {
        this.userService = userService;
        this.authUtils = authUtils;
        this.sessionInfoService = sessionInfoService;
    }

    @GetMapping(value = "/register")
    public String register(
            Model model){
        model.addAttribute("user", new UserDto());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("user") UserDto userDto,
            BindingResult bindingResult,
            Model model
    ){
        if (bindingResult.hasErrors()){
            model.addAttribute("user", userDto);
            return "register";
        }

        if (!userDto.getPassword().equals(userDto.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "error.user", "Passwords do not match");
            model.addAttribute("user", userDto);
            return "register";
        }

        String encodedPassword = authUtils.encodePassword(userDto.getPassword());
        userDto.setPassword(encodedPassword);
        try {
            User createdUser = userService.createUser(userDto);
            log.info(String.valueOf(createdUser));
            sessionInfoService.setUserInfo(createdUser);
            model.addAttribute("msg", "User registered successfully!");
            return "redirect:/users/login";
        } catch (UserAlreadyExistsException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/login")
    public String showLoginForm(
            Model model
    ) {
        model.addAttribute("user", new UserDto());
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(
            @Valid @ModelAttribute("user") UserDto userDto,
            BindingResult bindingResult,
            Model model
    ){
        if (bindingResult.hasErrors()){
            model.addAttribute("user", userDto);
            return "login";
        }
        try{
            User user = userService.getUserByEmail(userDto.getEmail());
            if (authUtils.authenticate(userDto.getPassword(), user.getPassword())){
                sessionInfoService.setUserInfo(user);
                return "redirect:/menu";
            }
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }catch (Exception e){
            model.addAttribute("error", "Login failed: " + e.getMessage());
            return "login";
        }
    }

    @PostMapping("/delete")
    public String deleteUser(
            @RequestParam  String email
    ){

        User user = userService.getUserByEmail(email);
        userService.deleteUser(user);
        return "redirect:/users/register";

    }
}
