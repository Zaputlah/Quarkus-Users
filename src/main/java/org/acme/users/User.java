package org.acme.users;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

@Entity
@Table(name = "users") 
public class User extends PanacheEntity {

    @NotBlank
    @Column(nullable = false)
    public String name;

    @NotBlank
    @Email
    @Column(nullable = false, unique = true)
    public String email;

    public User() {}

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
