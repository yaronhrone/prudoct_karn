package com.example.karen_project.repository.mapper;

import com.example.karen_project.model.Chocolate;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ChocolateMapper implements RowMapper<Chocolate> {
    @Override
    public Chocolate mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Chocolate(
            rs.getInt("id"),
            rs.getString("chocolate_name"),
            rs.getString("color"),
            rs.getString("filling"),
            rs.getBoolean("veg"),
            rs.getString("image"),
            rs.getDouble("price")

        );
    }
}