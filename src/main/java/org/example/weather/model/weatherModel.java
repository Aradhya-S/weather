package org.example.weather.model;

public class weatherModel {
    private String Name;
    private Double Temperature;

    public weatherModel() {
    }

    public weatherModel(String name, Double temperature) {
        Name = name;
        Temperature = temperature;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Double getTemperature() {
        return Temperature;
    }

    public void setTemperature(Double temperature) {
        Temperature = temperature;
    }
}
