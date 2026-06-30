package com.example.PaseoAPP.configuraciones;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class NormalizadorBaseDatos implements ApplicationRunner {

    private final JdbcTemplate jdbcTemplate;

    public NormalizadorBaseDatos(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(ApplicationArguments args) {
        this.jdbcTemplate.update(
                "UPDATE usuarios " +
                "SET rol = CASE " +
                "WHEN LOWER(CAST(rol AS VARCHAR)) IN ('admin', 'administrador', '0') THEN '0' " +
                "WHEN LOWER(CAST(rol AS VARCHAR)) IN ('usuario', '1') THEN '1' " +
                "ELSE rol " +
                "END"
        );
    }
}
