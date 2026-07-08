package dev.javalearner.CadastroDeNinjas.Missions.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class MissionController {

    @PostMapping("/mission")
    public void createMission(){
        
    }
}
