package com.example.legacy.dao;

import com.example.legacy.domain.User;
import org.springframework.jdbc.core.JdbcTemplate;

public class UserDao {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(User user) {
        jdbcTemplate.update(
                "insert into users(age) values (?)",
                user.getAge()
        );
    }

    public User findOne() {
        Integer age = jdbcTemplate.queryForObject(
                "select age from users limit 1",
                Integer.class
        );
        return new User(age);
    }
}
