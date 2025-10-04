package com.example.karen_project.controller;


import com.example.karen_project.model.Chocolate;
import com.example.karen_project.service.ChocolateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chocolate")
@CrossOrigin(origins = {"http://localhost:3000" , "http://localhost:8081"})
public class ChocolateController {

    @Autowired
    private ChocolateService chocolateService;

    @PostMapping
    public ResponseEntity<String> createChocolate(@RequestBody Chocolate chocolate){
        try {
          String result = chocolateService.createChocolate(chocolate);
          if (result.contains("created")) {
              return new ResponseEntity<>(result, HttpStatus.OK);
          }else {
              return new ResponseEntity<>(result,HttpStatus.BAD_REQUEST);
          }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/{name}")
    public ResponseEntity<Chocolate> getChocolateBYName(@PathVariable String name){
        try {
            Chocolate chocolate = chocolateService.getChocolateByName(name);
if (chocolate == null){
    return new ResponseEntity("not found",HttpStatus.NOT_FOUND);
}
        return new ResponseEntity<>( chocolate,HttpStatus.OK);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/all")
    private ResponseEntity<List<Chocolate>> getAll(){
        try {

        return new ResponseEntity<>(chocolateService.getAll(),HttpStatus.OK);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/{name}")
    public ResponseEntity<String> deleteChocolate(@PathVariable String name){
        try {
            String r = chocolateService.deleteChocolate(name);
            if (r.contains("deleted")){
            return new ResponseEntity<>(r,HttpStatus.OK);
            }
                return new ResponseEntity<>(r,HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<Chocolate> getChocolateById(@PathVariable int id){
        try {
            Chocolate chocolate = chocolateService.getChocolateById(id);

            return new ResponseEntity<>(chocolate,HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/update")
    public ResponseEntity<String> updateChocolate(@RequestBody Chocolate chocolate){
        try {
            String result = chocolateService.updateChocolate(chocolate);
            if (result.contains("updated")) {
                return new ResponseEntity<>(result,HttpStatus.OK);
            }
            return new ResponseEntity<>(result,HttpStatus.NOT_FOUND);
        } catch (Exception e) {

            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
