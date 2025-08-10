package com.newproject.quiz.Controller;

import com.newproject.quiz.model.LoginRequest;
import com.newproject.quiz.model.RegisterRequest;
import com.newproject.quiz.model.User;
import com.newproject.quiz.model.userData;
import com.newproject.quiz.quizService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest){
        //System.out.println(registerRequest.getFirstname());
        //return new ResponseEntity<>("Registered",HttpStatus.OK);
        return userService.registerUser(registerRequest);
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest){
        return userService.verifyUser(loginRequest);
    }


    @GetMapping("/{email}")
    public ResponseEntity<userData> getUser(@PathVariable String email){
        return  userService.getUser(email);
    }

}
