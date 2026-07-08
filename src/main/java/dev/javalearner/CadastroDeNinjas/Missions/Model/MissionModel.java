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
    @OneToMany(mappedBy = "missions")
    private List<NinjaModel> ninjas;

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

    public List<NinjaModel> getNinjas() {
        return ninjas;
    }

    public void setNinjas(List<NinjaModel> ninjas) {
        this.ninjas = ninjas;
    }



    public MissionModel(Long id, MissionRanking ranking, String name, List<NinjaModel> ninjas, Long ninjaId) {
        this.id = id;
        this.ranking = ranking;
        this.name = name;
        this.ninjas = ninjas;
    }

    public MissionModel() {
    }
}
