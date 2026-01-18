package com.taskRemainder.controller;

import com.taskRemainder.dto.LoginRequestDto;
import com.taskRemainder.dto.RegisterRequestDto;
import com.taskRemainder.dto.ResponseDto;
import com.taskRemainder.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private UserService userService;

    public UserController(UserService userService)
    {
        this.userService=userService;
    }


    @PostMapping("/register")
    public ResponseEntity<ResponseDto> userRegister(@Valid @RequestBody RegisterRequestDto registerRequestDto)
    {
        ResponseDto response=userService.register(registerRequestDto);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseDto> login(@Valid @RequestBody LoginRequestDto loginRequestDto)
    {
       ResponseDto response=userService.login(loginRequestDto);
        return ResponseEntity.
                status(HttpStatus.OK)
                .body(response);
    }

}
