package com.example.karen_project.repository;


import com.example.karen_project.config.JedisConfig;
import com.example.karen_project.model.Cakes;
import com.example.karen_project.repository.mapper.CakesMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CakesRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private CacheRepository cacheRepository;
    @Autowired
    private ObjectMapper objectMapper;

    private final static String   CAKES_TABLE = "cakes";

    public String createCake(Cakes cakes){
        String sql = String.format("INSERT INTO %s (name, image, price, description, veg) VALUES (?,?,?,?,?)",CAKES_TABLE);

        jdbcTemplate.update(sql,cakes.getName(),cakes.getImage(),cakes.getPrice(),cakes.getDescription(),cakes.isVeg());
        return "The cake is created!";
    }
    public List<Cakes> getAllCake(){

            try {
//                if (cacheRepository.exists("cakes")) {
//                    String cakesFromCache = cacheRepository.get("cakes");
//                    System.out.println("Gets the cakes from the cache");
//                    return objectMapper.readValue(cakesFromCache, List.class);
//                } else {
                    String sql = String.format("SELECT * FROM %s", CAKES_TABLE);
                    List<Cakes> coursesFromDb = jdbcTemplate.query(sql, new CakesMapper());
                    System.out.println("Gets the cakes from the DB");
//                    String coursesToCache = objectMapper.writeValueAsString(coursesFromDb);
//                    cacheRepository.setWithExpiry("cakes", coursesToCache);
                    return coursesFromDb;
//                }
            } catch (Exception e){
                e.printStackTrace();
                return null;
            }
        }


    public Cakes getCakeByName(String name){
try {
            String sql = String.format("SELECT * FROM %s WHERE name = ?",CAKES_TABLE);
        return jdbcTemplate.queryForObject(sql , new CakesMapper(),name);
} catch (Exception e) {
    System.out.println(e.getMessage() + "The cake is not found!");
    return null;
}

        }
        public String deleteCake(String name){
            String sql = String.format("DELETE FROM %s WHERE name = ?",CAKES_TABLE);
            jdbcTemplate.update(sql,name);
            return "The cake is deleted!";
        }
        public String updateCake(Cakes cakes){
            String sql = String.format("UPDATE %s SET name = ?, image = ?, price = ?, description = ?, veg = ? WHERE name = ?",CAKES_TABLE);
            jdbcTemplate.update(sql,cakes.getName(),cakes.getImage(),cakes.getPrice(),cakes.getDescription(),cakes.isVeg(),cakes.getName());
            return "The cake is updated!";
        }
        public Cakes getCakeById(int id){
            String sql = String.format("SELECT * FROM %s WHERE id = ?",CAKES_TABLE);
            return jdbcTemplate.queryForObject(sql , new CakesMapper(),id);
        }

    }

