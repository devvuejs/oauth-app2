package com.oAuth.oAuth_app.repos;

import com.oAuth.oAuth_app.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {
    public Optional<User> findByEmail(String email);
}
