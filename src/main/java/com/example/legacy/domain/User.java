package com.example.legacy.domain;

import javax.validation.constraints.Min;

public class User {

    @Min(18)
    private int age;

    public User(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
