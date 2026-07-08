package dev.javalearner.CadastroDeNinjas.Missions.Model;

import dev.javalearner.CadastroDeNinjas.Missions.Enum.MissionRanking;
import dev.javalearner.CadastroDeNinjas.Ninjas.Model.NinjaModel;
import jakarta.persistence.*;
import lombok.*;


import java.util.List;

@Entity(name = "Mission")
@Table(name="tb_mission")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class MissionModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private MissionRanking ranking;
    private String name;
    @OneToMany(mappedBy = "missions")
    private List<NinjaModel> ninjas;
}
