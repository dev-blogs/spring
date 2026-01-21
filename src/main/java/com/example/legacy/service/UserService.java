package com.example.legacy.service;

import com.example.legacy.dao.UserDao;
import com.example.legacy.domain.User;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;

/**
 * Switch on validation
 * This bean need to wrap into proxy, which is able to perform method-level validation
 * Without @Validated is missing, MethodValidationPostProcessor doesn't touch bean
 * With @Validated bean is candidate to AOP validation
 */
@Validated
public class UserService {

    private UserDao userDao;

    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }

    public void save(@Valid User user) {
        userDao.save(user);
    }
}
