package com.oAuth.oAuth_app.models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name="users")
public class User extends BaseModel {
    String name;
    String email;
    String password;

    @ManyToMany
    List<Role> roles;

}
