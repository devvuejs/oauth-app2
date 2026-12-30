package com.oAuth.oAuth_app.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SendEmailDto {
    private String email;
    private String body;
    private String subject;
}
