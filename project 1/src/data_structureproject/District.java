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
public class District {
    private String name;
    private static Map<District, District[]> neighborsMap = new HashMap<>();
    public void addNeighbor(District[] neighbors) {
        neighborsMap.put(this, neighbors);
    }
    public District[] getNeighborss() {
        return neighborsMap.getOrDefault(this, new District[0]);
    }

    public District(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
     @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        District district = (District) obj;
        return name.equals(district.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
    public static int getIndex(District[] districts, District targetCity) {
        for (int i = 0; i < districts.length; i++) {
            if (districts[i].equals(targetCity)) {
                return i ; 
            }
        }
        return -1;
    }
    
}
