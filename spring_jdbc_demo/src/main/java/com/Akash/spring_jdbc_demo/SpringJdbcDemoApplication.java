package com.Akash.spring_jdbc_demo;

import com.Akash.spring_jdbc_demo.dao.Dao;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.sql.SQLException;

@SpringBootApplication
public class SpringJdbcDemoApplication {

	public static void main(String[] args) throws SQLException {

        ConfigurableApplicationContext context =  SpringApplication.run(SpringJdbcDemoApplication.class, args);
        HikariDataSource dataSource = context.getBean(HikariDataSource.class);
        System.out.println(dataSource);

        Dao dao = context.getBean(Dao.class);
        dao.executeQuery();
	}

}
