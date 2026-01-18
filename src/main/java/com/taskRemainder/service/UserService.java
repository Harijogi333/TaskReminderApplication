package com.taskRemainder.service;

import com.taskRemainder.dto.LoginRequestDto;
import com.taskRemainder.dto.RegisterRequestDto;
import com.taskRemainder.dto.ResponseDto;
import com.taskRemainder.exception.EmailAlreadyExistsException;
import com.taskRemainder.exception.InvalidCredentailsException;
import com.taskRemainder.exception.UserNotFoundException;
import com.taskRemainder.model.User;
import com.taskRemainder.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }

    public ResponseDto register(RegisterRequestDto registerRequestDto) {

        if(userRepository.existsByEmail(registerRequestDto.getEmail()))
        {
            throw new EmailAlreadyExistsException("email already exists");
        }

        User user=new User();
        user.setName(registerRequestDto.getName());
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(registerRequestDto.getPassword());
        user.setPhone(registerRequestDto.getPhone());

        User registeredUser= userRepository.save(user);

        return new ResponseDto(registeredUser.getId(),registeredUser.getName(),registeredUser.getEmail(),"User registered successfully");


    }

    public ResponseDto login(LoginRequestDto loginRequestDto) {

        User user=userRepository.findByEmail(loginRequestDto.getEmail()).
                orElseThrow(()->new UserNotFoundException("user not found with email"+loginRequestDto.getEmail()));
        if(!user.getPassword().equals(loginRequestDto.getPassword()))
        {
            throw new InvalidCredentailsException("Invalid Email or Password");
        }

        System.out.println(user.getTasks());
        return new ResponseDto(user.getId(), user.getName(),user.getEmail(),"User logged in successfully");
    }
}
