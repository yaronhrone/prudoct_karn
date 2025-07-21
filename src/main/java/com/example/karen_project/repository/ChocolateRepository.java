package com.example.karen_project.repository;


import com.example.karen_project.model.Chocolate;
import com.example.karen_project.repository.mapper.ChocolateMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ChocolateRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final static String CHOCOLATES_TABLE = "chocolates";


    public String  createChocolate(Chocolate chocolate){
      String sql = String.format("INSERT INTO %s (chocolate_name, color, filling, veg, image,price) VALUES (?,?,?,?,?,?)",CHOCOLATES_TABLE);
      jdbcTemplate.update(sql,chocolate.getName(), chocolate.getColor(),chocolate.getFilling(),chocolate.getVeg(),chocolate.getImage(),chocolate.getPrice());

      return "The chocolate is created!";
    }
    public Chocolate getChocolateByName(String chocolate_name){
        try {

        String sql = String.format("SELECT *  FROM %s WHERE chocolate_name = ?",CHOCOLATES_TABLE);
    return  jdbcTemplate.queryForObject(sql, new ChocolateMapper(),chocolate_name);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
    public String deleteChocolate(String chocolate_name){
        String sql = String.format("DELETE FROM %s WHERE chocolate_name = ?",CHOCOLATES_TABLE);
        jdbcTemplate.update(sql,chocolate_name);
        return "The chocolate is deleted!";
    }

    public List<Chocolate> getAll(){
        String sql = String.format("SELECT * FROM %s",CHOCOLATES_TABLE);
        return jdbcTemplate.query(sql,new ChocolateMapper());
    }

}
