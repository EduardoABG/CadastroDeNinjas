package dev.javalearner.CadastroDeNinjas.Missions.Model;

import dev.javalearner.CadastroDeNinjas.Missions.Enum.MissionRanking;
import dev.javalearner.CadastroDeNinjas.Ninjas.Model.NinjaModel;
import jakarta.persistence.*;

import java.util.List;

@Entity(name = "Mission")
@Table(name="tb_mission")
public class MissionModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private MissionRanking ranking;
    private String name;
    private NinjaModel ninja;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MissionRanking getRanking() {
        return ranking;
    }

    public void setRanking(MissionRanking ranking) {
        this.ranking = ranking;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNinja() {
        return ninja;
    }

    public void setNinja(String ninja) {
        this.ninja = ninja;
    }

    public Long getNinjaId() {
        return ninjaId;
    }

    public void setNinjaId(Long ninjaId) {
        this.ninjaId = ninjaId;
    }

    public MissionModel(Long id, MissionRanking ranking, String name, String ninja, Long ninjaId) {
        this.id = id;
        this.ranking = ranking;
        this.name = name;
        this.ninja = ninja;
        this.ninjaId = ninjaId;
    }

    public MissionModel() {
    }
}
