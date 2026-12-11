package com.pokemon_backend;

public class Pokemon {
    private int id;
    private String name;
    private String type;
    private int baseExperience;
    private int order;
    private int weight;

    public Pokemon() {}

    public Pokemon(int id, String name, String type, int baseExperience, int order, int weight) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.baseExperience = baseExperience;
        this.order = order;
        this.weight = weight;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getBaseExperience() { return baseExperience; }
    public void setBaseExperience(int baseExperience) { this.baseExperience = baseExperience; }
    public int getOrder() { return order; }
    public void setOrder(int order) { this.order = order; }
    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + type + " | exp " + baseExperience
                + " | order " + order + " | weight " + weight;
    }
}