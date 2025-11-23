package com.embarkx.Challenger;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ChallengerService {

    private final List<Challenger> challengerList = new ArrayList<>();
    private Long nextId = 1L;

    public ChallengerService() {
        Challenger challenger1 = new Challenger();
        challenger1.setId(nextId++);
        challenger1.setMonth("January");
        challenger1.setDescription("Learning a new framework");
        challengerList.add(challenger1);
    }

    public List<Challenger> getChallengerList() {
        return challengerList;
    }

    public Challenger getChallenger(String month) {
        for (Challenger challenger : challengerList) {
            if (challenger.getMonth().equalsIgnoreCase(month)) {
                return challenger;
            }
        }
        return null;
    }

    public boolean addChallenger(Challenger challenger) {
        if (challenger == null) {
            return false;
        }
        challenger.setId(nextId++);
        challengerList.add(challenger);
        return true;
    }

    public boolean updateChallenger(Long id, Challenger updatedChallenger) {
        for (Challenger challenger : challengerList) {
            if (challenger.getId().equals(id)) {
                challenger.setMonth(updatedChallenger.getMonth());
                challenger.setDescription(updatedChallenger.getDescription());

                return true;
            }
        }
        return false;
    }

    public boolean deleteChallenger(Long id) {
        for(Challenger challenger : challengerList){
            if(challenger.getId().equals(id)){
               return challengerList.remove(challenger);

            }
        }
        return false;
    }
}

