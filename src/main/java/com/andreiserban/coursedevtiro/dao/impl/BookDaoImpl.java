package com.andreiserban.coursedevtiro.dao.impl;

import com.andreiserban.coursedevtiro.dao.BookDao;
import org.springframework.jdbc.core.JdbcTemplate;

public class BookDaoImpl implements BookDao {
    private final JdbcTemplate jdbcaTemplate;


    public BookDaoImpl(JdbcTemplate jdbcaTemplate) {
        this.jdbcaTemplate = jdbcaTemplate;
    }
}
