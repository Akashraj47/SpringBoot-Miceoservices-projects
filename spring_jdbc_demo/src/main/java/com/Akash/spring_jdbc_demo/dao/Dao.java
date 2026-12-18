package com.Akash.spring_jdbc_demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class Dao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void executeQuery(){
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "select * from students where name=?",
                "a_t2"   // value substituted for the ? placeholder
        );

        for (Map<String, Object> row : rows) {
            System.out.println(row);
        }
    }

    @Override
    public String toString() {
        return "Dao{" +
                "jdbcTemplate=" + jdbcTemplate +
                '}';
    }
}
