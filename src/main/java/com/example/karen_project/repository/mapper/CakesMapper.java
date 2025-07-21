package com.example.karen_project.repository.mapper;

import com.example.karen_project.model.Cakes;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CakesMapper implements RowMapper<Cakes> {
    @Override
    public Cakes mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Cakes(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("image"),
            rs.getDouble("price"),
            rs.getBoolean("veg"),
            rs.getString("description")
        );
    }
}
