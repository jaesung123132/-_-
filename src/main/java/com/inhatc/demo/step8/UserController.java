package com.inhatc.demo.step8;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

  private final UserService userService;

  @GetMapping("/signup")
  public String signup() {
    return "signup";
  }

  @PostMapping("/signup")
  public String signup(@RequestParam String username, @RequestParam String email, @RequestParam String password) {
    userService.create(username, email, password);
    return "redirect:/user/login";
  }

  @GetMapping("/login")
  public String login() {
    return "login";
  }
}
