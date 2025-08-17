package com.andreiserban.coursedevtiro.dao.impl;

import com.andreiserban.coursedevtiro.dao.AuthorDao;
import com.andreiserban.coursedevtiro.domain.Author;
import org.springframework.jdbc.core.JdbcTemplate;

public class AuthorDaoImpl implements AuthorDao {

    private final JdbcTemplate jdbcaTemplate;

    public AuthorDaoImpl(JdbcTemplate jdbcaTemplate) {
        this.jdbcaTemplate = jdbcaTemplate;
    }


    @Override
    public void create(Author author) {
        jdbcaTemplate.update(
                "INSERT INTO authors (id, name, age) VALUES (?, ?, ?)",
                author.getId(), author.getName(), author.getAge()
        );
    }
}
