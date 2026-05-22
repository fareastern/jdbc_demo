package ru.netology.jdbc_demo.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class OrderRepository {

    private final String querySql;

    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public OrderRepository() {
        this.querySql = read("query.sql");
    }

    public List<String> getProductName(String customerName) {
        Map<String, Object> params = new HashMap<>();
        params.put("name", customerName);
        return namedParameterJdbcTemplate.queryForList(querySql, params, String.class);
    }

    private static String read(String scriptFileName) {
        try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {
            return bufferedReader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать файл: " + scriptFileName, e);
        }
    }
}