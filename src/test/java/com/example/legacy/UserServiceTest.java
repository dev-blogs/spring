package com.example.legacy;

import com.example.legacy.domain.User;
import com.example.legacy.service.UserService;
import com.example.legacy.dao.UserDao;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import javax.validation.ConstraintViolationException;

import static org.junit.Assert.*;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:applicationContext.xml")
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserDao userDao;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Before
    public void setUp() {
        jdbcTemplate.execute("drop table if exists users");
        jdbcTemplate.execute("create table users (age int)");
    }

    @Test
    public void shouldSaveAndReadUser_whenAgeIsValid() {
        User user = new User(18);

        userService.save(user);

        User fromDb = userDao.findOne();

        assertNotNull(fromDb);
        assertEquals(18, fromDb.getAge());
    }

    @Test(expected = ConstraintViolationException.class)
    public void shouldFailValidation_whenAgeIsTooSmall() {
        User user = new User(17);

        userService.save(user);
    }
}
