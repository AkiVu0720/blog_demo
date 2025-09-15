package akivu.blogchat.controller;

import akivu.blogchat.entity.UserEntity;
import akivu.blogchat.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Encoders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.crypto.SecretKey;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserRepository userRepository;
    @PostMapping("")
    public ResponseEntity<?>user(
            @RequestParam String username
    ){
        UserEntity user =userRepository.findByUsername(username);
        return new ResponseEntity<>("user.getUsername()", HttpStatus.OK);
    }


}
