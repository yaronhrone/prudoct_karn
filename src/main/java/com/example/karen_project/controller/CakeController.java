package com.example.karen_project.controller;


import com.example.karen_project.model.Cakes;
import com.example.karen_project.service.CakesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("/api/cakes")
@RestController
@CrossOrigin({"http://localhost:3000", "http://localhost:8081"})
public class CakeController {
    @Autowired
    private CakesService cakesService;

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Cakes cakes){
       try {


           String cake = cakesService.createCake(cakes);

           if (cake.contains("created")) {
               return new ResponseEntity<>(cake, HttpStatus.CREATED);
           }else {
           return new ResponseEntity<>(cake,HttpStatus.BAD_REQUEST);}
       } catch (Exception e) {
           System.out.println(e.getMessage());
           return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
       }

    }
    @GetMapping("/{cake}")
    public ResponseEntity<Cakes> getCakeByName(@PathVariable String cake){
        try {
            System.out.println(cake + "get cake before");
            Cakes cakes = cakesService.getCakeByName(cake);
            System.out.println(cakes + "get cake");
            if (cakes != null){
                return new ResponseEntity<>(cakes,HttpStatus.OK);
            }
            return new ResponseEntity("Not Found the Cake",HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

        }

    }
    @GetMapping
    public ResponseEntity<List<Cakes>> getAll(){
        try {
            List<Cakes> list = cakesService.getAllCake();
            if (list != null){
                return new ResponseEntity<>(list, HttpStatus.OK);
        }else {return new ResponseEntity<>(HttpStatus.NOT_FOUND);}
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/{name}")
    public ResponseEntity<String> deleteCake(@PathVariable String name){
        try {
            String deleteCake = cakesService.deleteCake(name);
            if (deleteCake.contains("deleted!")) {
                return new ResponseEntity<>(deleteCake, HttpStatus.OK);
            }else {
                return new ResponseEntity<>("Not Found the Cake",HttpStatus.NOT_FOUND);

            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping(value = "/update")
    public ResponseEntity<String> updateCake(@RequestBody Cakes cakes){
        try {
            String updateCake = cakesService.updateCake(cakes);
            if (updateCake.contains("updated!")) {
                return new ResponseEntity<>(updateCake, HttpStatus.OK);
            }else {
                return new ResponseEntity<>("Not Found the Cake",HttpStatus.NOT_FOUND);

            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<Cakes> getCakeById(@PathVariable int id){
        try {
            Cakes cakes = cakesService.getCakeById(id);
            if (cakes != null){
                return new ResponseEntity<>(cakes,HttpStatus.OK);
            }else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
