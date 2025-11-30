/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package data_structureproject;
import java.util.Random;

/**
 *
 * @author ardaf
 */
public class Data_structureproject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CityDistance manager = new CityDistance();
        DistrictDistance districtManager = new DistrictDistance();
        manager.loadCityData("ilmesafe.csv");

        Random rnd = new Random();
        int city1, city2;
        for (int i = 0; i < 10; i++) {
            city1 = rnd.nextInt(81) ;
            do {
                city2 = rnd.nextInt(81) ;
            } while (city1 == city2);
            
            System.out.println("Seçilen şehirler: " + manager.getCityName(city1) + " ve " + manager.getCityName(city2));
            System.out.println("Aralarındaki mesafe: " + manager.getDistanceBetweenCities(city1, city2));
        }
        manager.printAllDistances();
        manager.addNeighboors();
        manager.neighboorsDistanceList();
        int[][]dijkstraList = manager.dijkstraList();
        manager.printDistanceMatrix(dijkstraList);
        manager.printDijkstraList(dijkstraList);
        districtManager.loadData("ilceler.txt");
        districtManager.printAllDistances();
        districtManager.addNeighboor();
        districtManager.neighboorsDistanceList();
        int[][] districtDijkstraList = districtManager.dijkstraList();
        districtManager.printDijkstraList(districtDijkstraList);
        
    }
    
}
