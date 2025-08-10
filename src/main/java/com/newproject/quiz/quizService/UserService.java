package com.newproject.quiz.quizService;

import com.newproject.quiz.model.LoginRequest;
import com.newproject.quiz.model.RegisterRequest;
import com.newproject.quiz.model.User;
import com.newproject.quiz.model.userData;
import com.newproject.quiz.questionDAO.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JWTService jwtService;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
    public ResponseEntity<String> registerUser(RegisterRequest registerRequest) {
        User user = new User();
        user.setFirstname(registerRequest.getFirstname());
        user.setLastname(registerRequest.getLastname());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        try {
            userRepository.save(user);
            return new ResponseEntity<>("Created", HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }


    }

    public ResponseEntity<String> verifyUser(LoginRequest loginRequest) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequest.getEmail(),loginRequest.getPassword()));

        if(authentication.isAuthenticated()){
            return new ResponseEntity<>(jwtService.generateToken(loginRequest.getEmail()),HttpStatus.OK);
        }
        return new ResponseEntity<>("Not Found",HttpStatus.UNAUTHORIZED);

    }

    public ResponseEntity<userData> getUser(String email) {
        Optional<User> user = userRepository.findByEmail(email);
        userData userdata = new userData();
        userdata.setFirstname(user.get().getFirstname());
        userdata.setId(user.get().getId());
        userdata.setEmail(user.get().getUsername());
        userdata.setLastname(user.get().getLastname());

        try {
            return new ResponseEntity<>(userdata,HttpStatus.OK);
        }catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.UNPROCESSABLE_ENTITY);
        }

    }
}
