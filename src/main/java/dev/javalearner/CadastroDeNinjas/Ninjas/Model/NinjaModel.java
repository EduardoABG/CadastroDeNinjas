package dev.javalearner.CadastroDeNinjas.Ninjas.Model;

import dev.javalearner.CadastroDeNinjas.Missions.Model.MissionModel;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="tb_ninjas")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class NinjaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String village;
    private int age;
    @ManyToOne
    @JoinColumn(name = "mission_id")
    private MissionModel missions;
}
