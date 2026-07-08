package dev.javalearner.CadastroDeNinjas.Missions.Enum;

public enum MissionRanking {
    S("S"),
    A("A"),
    B("B"),
    C("C"),
    D("D");

    private final String description;

    MissionRanking(String description){
        this.description = description;
    }

    public String getDescription(){
        return  description;
    }


}
