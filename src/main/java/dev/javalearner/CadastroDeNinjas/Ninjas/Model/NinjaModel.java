package dev.javalearner.CadastroDeNinjas.Ninjas.Model;

import dev.javalearner.CadastroDeNinjas.Missions.Model.MissionModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="tb_ninjas")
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


    public NinjaModel(String name, String email, String village, int age) {
        this.name = name;
        this.email = email;
        this.village = village;
        this.age = age;
    }


    public NinjaModel() {
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getVillage() {
        return village;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
