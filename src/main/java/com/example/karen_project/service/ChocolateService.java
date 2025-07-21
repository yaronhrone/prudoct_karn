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
    { return chocolateRepository.getChocolateByName(name);
        }
    }
    public String deleteChocolate(String name){
        if (chocolateRepository.getChocolateByName(name) == null) {
            return "The chocolate is not exists";
        }
        return chocolateRepository.deleteChocolate(name);
    }
}
