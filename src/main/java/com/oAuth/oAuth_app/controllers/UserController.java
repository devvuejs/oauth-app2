package com.oAuth.oAuth_app.controllers;

import com.oAuth.oAuth_app.dtos.LoginRequestDto;
import com.oAuth.oAuth_app.dtos.LoginResponseDto;
import com.oAuth.oAuth_app.dtos.SignUpRequestDto;
import com.oAuth.oAuth_app.dtos.UserDto;
import com.oAuth.oAuth_app.models.Token;
import com.oAuth.oAuth_app.models.User;
import com.oAuth.oAuth_app.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto loginRequestDto) {
        Token token = userService.login(
                loginRequestDto.getEmail(),
                loginRequestDto.getPassword()
        );
        LoginResponseDto loginResponseDto = new LoginResponseDto();
        loginResponseDto.setToken(token.getValue());
        return loginResponseDto;
    }

    @PostMapping("/signup")
    public UserDto signUp(@RequestBody SignUpRequestDto signUpRequestDto) {
        User user = userService.signUp(
                signUpRequestDto.getName(),
                signUpRequestDto.getEmail(),
                signUpRequestDto.getPassword()
        );
        return UserDto.from(user);
    }

    @GetMapping("/validate-token/{token}")
    public ResponseEntity<UserDto> validateToken(@PathVariable("token") String tokenValue) {
        User user = userService.validateToken(tokenValue);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return new ResponseEntity<>(UserDto.from(user), HttpStatus.OK);
    }

    @GetMapping("/change-name/{email}/{newName}")
    public void changeName(@PathVariable("email") String email,
                           @PathVariable("newName") String newName) {
        userService.changeName(email, newName);
    }
}
