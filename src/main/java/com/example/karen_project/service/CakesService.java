package com.example.karen_project.service;


import com.example.karen_project.model.Cakes;
import com.example.karen_project.repository.CakesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CakesService {
    @Autowired
    private CakesRepository cakesRepository;

    public String createCake(Cakes cakes) {
        if (cakesRepository.getCakeByName(cakes.getName()) == null) {
            return cakesRepository.createCake(cakes);

        }
        return "The cake is exists!!";
    }

    public List<Cakes> getAllCake() {
        List<Cakes> cakesList = cakesRepository.getAllCake();

            return cakesList;
    }

    public Cakes getCakeByName(String name) {
        System.out.println(name + "get cake before");
        if (name != null) {
            name = name.trim(); // מסיר רווחים מימין/שמאל
            name = name.replace("\u200E", ""); // מסיר תו כיוון (LTR/RTL)
            name = name.replaceAll("\\p{C}", ""); // מסיר תווים בלתי נראים אחרים
        }
        System.out.println(name + "get cake after");
        return cakesRepository.getCakeByName(name);
    }

    public String deleteCake(String name) {
        if (cakesRepository.getCakeByName(name) == null) {
            return "The cake is not exists!!";
        }
        return cakesRepository.deleteCake(name);
    }

    public String updateCake(Cakes cakes) {
        if (cakesRepository.getCakeByName(cakes.getName()) == null) {
            return "The cake is not exists!!";
        }
        return cakesRepository.updateCake(cakes);
    }
    public Cakes getCakeById(int id) {
        return cakesRepository.getCakeById(id);
    }
}
