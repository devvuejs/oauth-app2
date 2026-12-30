package com.oAuth.oAuth_app.service;

import com.oAuth.oAuth_app.models.Token;
import com.oAuth.oAuth_app.models.User;

public interface UserService {
    Token login(String email, String password);
    User signUp(String name, String email, String password);
    User validateToken(String tokenValue);
    void logout(String tokenValue);
    void changeName(String email, String newName);
}
