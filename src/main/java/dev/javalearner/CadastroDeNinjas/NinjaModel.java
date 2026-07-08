package dev.javalearner.CadastroDeNinjas;

import jakarta.persistence.*;

@Entity
@Table(name="tb_ninjas")
public class NinjaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    public String email;
    public String village;
    public int age;


    public NinjaModel(String name, String email, String village, int age) {
        this.name = name;
        this.email = email;
        this.village = village;
        this.age = age;
    }


    public NinjaModel() {
    }


}
