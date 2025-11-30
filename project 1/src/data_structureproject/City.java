/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data_structureproject;


import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author ardaf
 */
public class City {
    private String name;
    private static Map<City, City[]> neighborsMap = new HashMap<>();
    public void addNeighbor(City[] neighbors) {
        neighborsMap.put(this, neighbors);
    }
    public City[] getNeighborss() {
        return neighborsMap.getOrDefault(this, new City[0]);
    }

    public City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
     @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City city = (City) obj;
        return name.equals(city.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
    public static int getIndex(City[] cities, City targetCity) {
        for (int i = 0; i < cities.length; i++) {
            if (cities[i].equals(targetCity)) {
                return i; 
            }
        }
        return -1;
    }
}
