package com.oAuth.oAuth_app.repos;

import com.oAuth.oAuth_app.models.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.Optional;

public interface TokenRepo extends JpaRepository<Token, Long> {
    public Optional<Token> findByValueAndDeletedAndExpiryGreaterThan(String value, boolean deleted, Date currentDate );
}
