package com.oAuth.oAuth_app.service.impl;

import com.oAuth.oAuth_app.models.Token;
import com.oAuth.oAuth_app.models.User;
import com.oAuth.oAuth_app.repos.TokenRepo;
import com.oAuth.oAuth_app.repos.UserRepo;
import com.oAuth.oAuth_app.service.UserService;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserRepo userRepo;
    private final TokenRepo tokenRepo;

    public UserServiceImpl(BCryptPasswordEncoder bCryptPasswordEncoder,
                           UserRepo userRepo,
                           TokenRepo tokenRepo) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userRepo = userRepo;
        this.tokenRepo = tokenRepo;
    }

    @Override
    public Token login(String email, String password) {
        Optional<User> optionalUser = userRepo.findByEmail(email);
        if (optionalUser.isEmpty()) {
            return null;
        }

        User user = optionalUser.get();
        if (!bCryptPasswordEncoder.matches(password, user.getPassword())) {
            return null;
        }

        Token token = new Token();
        token.setUser(user);
        token.setValue(RandomStringUtils.randomAlphanumeric(128));

        LocalDate localDate = LocalDate.now().plusDays(30);
        Date expiryDate = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        token.setExpiry(expiryDate);

        return tokenRepo.save(token);
    }

    @Override
    public User signUp(String name, String email, String password) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(bCryptPasswordEncoder.encode(password));

        // TODO: send welcome email via Kafka when re-enabled

        return userRepo.save(user);
    }

    @Override
    public User validateToken(String tokenValue) {
        Optional<Token> optionalToken = tokenRepo.findByValueAndDeletedAndExpiryGreaterThan(
                tokenValue,
                false,
                new Date()
        );

        if (optionalToken.isEmpty()) {
            return null;
        }

        return optionalToken.get().getUser();
    }

    @Override
    public void logout(String tokenValue) {
    }

    @Override
    public void changeName(String email, String newName) {
        Optional<User> optionalUser = userRepo.findByEmail(email);
        if (optionalUser.isEmpty()) {
            return;
        }
        User user = optionalUser.get();
        user.setName(newName);
        userRepo.save(user);
    }
}
