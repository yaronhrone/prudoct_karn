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
      String sql = String.format("INSERT INTO %s (name, description, veg, image,price) VALUES (?,?,?,?,?,?)",CHOCOLATES_TABLE);
      jdbcTemplate.update(sql,chocolate.getName(), chocolate.getDescription(),chocolate.getVeg(),chocolate.getImage(),chocolate.getPrice());

      return "The chocolate is created!";
    }
    public Chocolate getChocolateByName(String chocolate_name){
        try {

        String sql = String.format("SELECT *  FROM %s WHERE name = ?",CHOCOLATES_TABLE);
    return  jdbcTemplate.queryForObject(sql, new ChocolateMapper(),chocolate_name);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
    public Chocolate getChocolateById(int id){
        try {
            String sql = String.format("SELECT *  FROM %s WHERE id = ?", CHOCOLATES_TABLE);
            return     jdbcTemplate.queryForObject(sql, new ChocolateMapper(),id);


        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
    public String deleteChocolate(String chocolate_name){
        String sql = String.format("DELETE FROM %s WHERE name = ?",CHOCOLATES_TABLE);
        jdbcTemplate.update(sql,chocolate_name);
        return "The chocolate is deleted!";
    }

    public List<Chocolate> getAll(){
        String sql = String.format("SELECT * FROM %s",CHOCOLATES_TABLE);
        return jdbcTemplate.query(sql,new ChocolateMapper());
    }
    public String updateChocolate(Chocolate chocolate){
        String sql = String.format("UPDATE %s SET name = ?, description = ?, id, veg = ?, image = ?, price = ? WHERE id = ?",CHOCOLATES_TABLE);
        jdbcTemplate.update(sql,chocolate.getName(),chocolate.getDescription(),chocolate.getVeg(),chocolate.getImage(),chocolate.getPrice(),chocolate.getId());
        return "The chocolate is updated!";
    }

}
