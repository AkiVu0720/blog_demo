package akivu.blogchat.controller;

import akivu.blogchat.payload.request.SingupRequest;
import akivu.blogchat.payload.response.BaseResponse;
import akivu.blogchat.provide.CustomAuthenProvider;
import akivu.blogchat.service.UserService;
import akivu.blogchat.unit.JWTHelper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController

public class LoginController {
    private JWTHelper jWTHelper;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    UserService userService;
    @RequestMapping(value = "/signin",method = RequestMethod.POST)
    public ResponseEntity<?> signin(
            @RequestParam String username,
            @RequestParam String password
    ){
        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(username, password);
        authenticationManager.authenticate(token);
        String jwt = jWTHelper.generateToken(username);

        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setData(jwt);
        return new ResponseEntity<>(jwt, HttpStatus.OK);
    }
    @RequestMapping(value = "/signup", method = RequestMethod.POST)
    public ResponseEntity<?> signup(
            @Valid SingupRequest singupRequest
            ){
        boolean result = userService.addUser(singupRequest);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setData(result);
        return  new ResponseEntity<>(response, HttpStatus.OK);
    }
}
