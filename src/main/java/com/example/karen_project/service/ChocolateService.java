package com.example.karen_project.service;


import com.example.karen_project.model.Chocolate;
import com.example.karen_project.repository.ChocolateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChocolateService {

    @Autowired
    public ChocolateRepository chocolateRepository;
    public String createChocolate(Chocolate chocolate){
       if (chocolateRepository.getChocolateByName(chocolate.getName()) == null ){ return chocolateRepository.createChocolate(chocolate);}
       else {
           return "The chocolate is exists";
       }
    }
    public List<Chocolate> getAll(){
      return   chocolateRepository.getAll();
    }

    public Chocolate getChocolateByName(String name){
        if (chocolateRepository.getChocolateByName(name) == null) {
            return null;
        }
     return chocolateRepository.getChocolateByName(name);

    }
    public String deleteChocolate(String name){
        if (chocolateRepository.getChocolateByName(name) == null) {
            return "The chocolate is not exists";
        }
        return chocolateRepository.deleteChocolate(name);
    }
    public Chocolate getChocolateById(int id){
        return chocolateRepository.getChocolateById(id);
    }
    public String updateChocolate(Chocolate chocolate){
        if (chocolateRepository.getChocolateById(chocolate.getId()) == null) {
            return "The chocolate is not exists";
        }
        return chocolateRepository.updateChocolate(chocolate);
    }
}
