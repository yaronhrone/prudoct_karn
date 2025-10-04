package com.example.karen_project.repository.mapper;

import com.example.karen_project.model.Chocolate;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ChocolateMapper implements RowMapper<Chocolate> {
    @Override
    public Chocolate mapRow(ResultSet rs, int rowNum) throws SQLException {
        Chocolate chocolate = new Chocolate();
        chocolate.setId(rs.getInt("id"));
        chocolate.setName( rs.getString("name"));
        chocolate.setDescription(rs.getString("description"));
        chocolate.setVeg(rs.getBoolean("veg"));
        chocolate.setImage(rs.getString("image"));
        chocolate.setPrice(rs.getDouble("price"));

        return chocolate;
    }
}