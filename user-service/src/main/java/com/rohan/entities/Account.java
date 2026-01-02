package com.rohan.entities;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Email;

/**
 * Account Entity
 *
 * @author rohan
 */
@Entity
public class Account {

    @Id
    @GeneratedValue
    private long id;

    @NotNull
    private String password;

    @NotNull
    @Size(min = 2, max = 256)
    private String name;

    @Email
    @NotNull
    @Column(unique = true)
    private String email;

    @Version
    private long version;

    public Account() {
    }

    public Account(String name, String email, String pass) {
        this.name = name;
        this.email = email;
        this.password = pass;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setAuthId(String pass) {
        this.password = pass;
    }

    public long getVersion() {
        return version;
    }

    public void setVersion(long version) {
        this.version = version;
    }

}
