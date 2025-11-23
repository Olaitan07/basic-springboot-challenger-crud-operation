package com.embarkx.Challenger;

import ch.qos.logback.core.joran.conditional.ElseAction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/challengers")
public class ChallengerController {
    private ChallengerService challengerService;

    public ChallengerController(ChallengerService challengerService) {
        this.challengerService = challengerService;
    }

    @GetMapping
    public ResponseEntity<List<Challenger>> getAllChallengers() {
        List<Challenger> challengers = challengerService.getChallengerList();
        return ResponseEntity.ok(challengers);
        }

        @PostMapping
        public ResponseEntity<String> addChallenger(@RequestBody Challenger challenger) {
            boolean added = challengerService.addChallenger(challenger);

            if (added) {
                return ResponseEntity.status(HttpStatus.CREATED)
                        .body("Challenger added successfully");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Failed to add challenger");
            }
        }
    @GetMapping("/{month}")
    public ResponseEntity<Challenger> getAchallenger (@PathVariable String month){
        Challenger challenger = challengerService.getChallenger(month);
        if(challenger !=null)
            return new ResponseEntity<>(challenger, HttpStatus.OK);
         else
             return new ResponseEntity<>(challenger, HttpStatus.NOT_FOUND);
        }

        @PutMapping ("/{id}")

        public ResponseEntity<String> updateChallenger(@PathVariable Long id, @RequestBody Challenger updatedChallenger ){
        boolean isChallengerUpdated = challengerService.updateChallenger(id, updatedChallenger);
        if(isChallengerUpdated){
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Challenger updated successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Challenger not updated successfully");
        }
        }
        @DeleteMapping ("/{id}")
    public ResponseEntity<String> deleteChallenger(Long id){
      boolean isChallengerDeleted =  challengerService.deleteChallenger(id);
      if(isChallengerDeleted){
          return ResponseEntity.status(HttpStatus.OK)
                  .body("challenger deleted successfully");
      } else {
          return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                  .body("challenger not deleted successfully");
      }
        }

    }




