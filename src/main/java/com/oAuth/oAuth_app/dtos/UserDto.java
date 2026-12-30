package com.oAuth.oAuth_app.dtos;

import com.oAuth.oAuth_app.models.Role;
import com.oAuth.oAuth_app.models.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserDto {
    private String email;
    private String name;
    private List<Role> roles;

    public static UserDto from(User user) {
        if (user == null) return null;
        UserDto userDto = new UserDto();
        userDto.email = user.getEmail();
        userDto.name = user.getName();
        userDto.roles = user.getRoles();
        return userDto;
    }
}
