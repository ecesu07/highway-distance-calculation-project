/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data_structureproject;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

/**
 *
 * @author ardaf
 */
public class DistrictDistance {
    private District[] district = new District[30];
    private int[][] distanceBetweenDistrict = new int[30][30];
    private int[][] neighboorsList = new int[30][30];
    int[][] dijkstraList = new int[30][30];
    //txt okuma methodu
    public void loadData(String file){
            String line;
            int currentRow = 0;

           try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                while ((line = br.readLine()) != null &&currentRow < district.length) {
                    String[] columns = line.split(",");
                    district[currentRow] = new District(columns[0]);
                    for(int i =1;i<columns.length;i++){
                        distanceBetweenDistrict[currentRow][i-1] = Integer.parseInt(columns[i]);
                    }
                        
                    currentRow++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
    //komşu ekleme methodu
    public void addNeighboor(){
        district[0].addNeighbor(new District[]{district[11],district[22],district[4]});
        district[1].addNeighbor(new District[]{district[23],district[20],district[14]});
        district[2].addNeighbor(new District[]{district[17],district[28],district[27],district[24]});
        district[3].addNeighbor(new District[]{district[6],district[16],district[20]});
        district[4].addNeighbor(new District[]{district[10],district[18],district[0]});
        district[5].addNeighbor(new District[]{district[19],district[24]});
        district[6].addNeighbor(new District[]{district[16],district[22],district[20],district[7],district[17],district[3]});
        district[7].addNeighbor(new District[]{district[20],district[17],district[6],district[28],district[12],district[14]});
        district[8].addNeighbor(new District[]{district[29]});
        district[9].addNeighbor(new District[]{district[16],district[22]});
        district[10].addNeighbor(new District[]{district[4]});
        district[11].addNeighbor(new District[]{district[0],district[22]});
        district[12].addNeighbor(new District[]{district[14],district[7],district[21]});
        district[13].addNeighbor(new District[]{district[14],district[23],district[29],district[25]});
        district[14].addNeighbor(new District[]{district[13],district[1],district[23],district[20],district[7],district[12],district[21],district[25]});
        district[15].addNeighbor(new District[]{district[29]});
        district[16].addNeighbor(new District[]{district[9],district[22],district[6],district[3]});
        district[17].addNeighbor(new District[]{district[6],district[7],district[28],district[2]});
        district[18].addNeighbor(new District[]{district[4]});
        district[19].addNeighbor(new District[]{district[5],district[24]});
        district[20].addNeighbor(new District[]{district[3],district[6],district[7],district[14],district[1]});
        district[21].addNeighbor(new District[]{district[25],district[14],district[12],district[7],district[28],district[26]});
        district[22].addNeighbor(new District[]{district[11],district[0],district[9],district[16],district[6]});
        district[23].addNeighbor(new District[]{district[1],district[13],district[14]});
        district[24].addNeighbor(new District[]{district[2],district[27],district[19],district[5]});
        district[25].addNeighbor(new District[]{district[29],district[13],district[14],district[21]});
        district[26].addNeighbor(new District[]{district[21],district[28],district[27]});
        district[27].addNeighbor(new District[]{district[26],district[28],district[2],district[24]});
        district[28].addNeighbor(new District[]{district[7],district[17],district[2],district[27],district[26],district[21]});
        district[29].addNeighbor(new District[]{district[15],district[8],district[13],district[25]});

    }
    public void printAllDistances() {
        for (int i = 0; i < distanceBetweenDistrict.length; i++) {
            System.out.print("İlçe " + (i + 1) + " için mesafeler: ");
            for (int j = 0; j < distanceBetweenDistrict[i].length; j++) {
                System.out.print(distanceBetweenDistrict[i][j] + " ");
            }
            System.out.println();
        }
    }
     public void printDistanceMatrix(int[][] distanceMatrix) {
        int numberOfCities = distanceMatrix.length;

        System.out.println("Distance Matrix:");
        for (int i = 0; i < numberOfCities; i++) {
            for (int j = 0; j < numberOfCities; j++) {
                // "INF" ve mesafe değerlerini hizalamak için boşluk ekleyin
                if (distanceMatrix[i][j] == Integer.MAX_VALUE) {
                    System.out.printf("%4s ", "INF");
                } else {
                    System.out.printf("%4d ", distanceMatrix[i][j]);
                }
            }
            System.out.println();
        }
    }
    //komşulardan sonra sonsuz değerler ile listeyi yazdırma
    public void neighboorsDistanceList(){
       District[] neighboorsOfDistricts;
    
        for (int i = 0; i < (neighboorsList.length); i++) {
            neighboorsOfDistricts = district[i].getNeighborss();
                
                    for (int j = 0; j < neighboorsList[i].length; j++) {
                        boolean isNeighbor = false;
                        for (District neighbor : neighboorsOfDistricts) {
                            if (district[i].getIndex(district, neighbor) == j) { 
                                isNeighbor = true;
                                break; 
                            }
                        }
                        if (!isNeighbor) {
                            neighboorsList[i][j] = Integer.MAX_VALUE; // veya Double.POSITIVE_INFINITY
                        }
                        if (neighboorsList[i][j] == Integer.MAX_VALUE) {
                            
                        } else {
                            neighboorsList[i][j]= distanceBetweenDistrict[i][j];    
                        }
                    }
        }
    }
    //dijkstra methodu
    public int[] dijkstra(int selectCity){
        int n = neighboorsList.length;
        int[] distances = new int[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(distances,Integer.MAX_VALUE);
        distances[selectCity] =0;
        for(int i =0;i<n;i++){
            int a = minDistance(visited,distances);
            visited[a] = true;
            for(int k = 0 ; k < n ; k++){
                if(!visited[k] && neighboorsList[a][k]!= Integer.MAX_VALUE && distances[a] != Integer.MAX_VALUE && distances[a] + neighboorsList[a][k]<distances[k]){
                    distances[k] = distances[a] +neighboorsList[a][k];
                }
            }
        }
        return distances;
    }
    public int[][] dijkstraList(){
        int[] dijkstraCity;
        for(int i =0; i<neighboorsList.length;i++){
            dijkstraCity = dijkstra(i);
            dijkstraList[i]= dijkstraCity;
        }
        return dijkstraList;
    }
    //minimum mesafeyi bulma methodu
    public int minDistance(boolean[] visitList,int[] distanceList){
        int min = Integer.MAX_VALUE;
        int index = -1;
        for (int i = 0; i < distanceList.length; i++) {
            if (!visitList[i] && distanceList[i] < min ) {
                min = distanceList[i];
                index = i;
            }
        }
        return (index);
    }
    public String getDistrictName(int districtIndex) {
        return district[districtIndex] != null ? district[districtIndex].getName() : "Bilinmeyen Şehir";
    }
    // ilçeler arasındaki her mesafeyi yazdırma methodu.Karayollarına göre ve kendi dijkstra hesabımıza göre yazdırıp.En büyük ve en küçük fark olanları yazdırma.
    public void printDijkstraList(int[][] dijkstraList){
        int n = dijkstraList.length;
        int maxDifference = Integer.MIN_VALUE;
        int minDifference = Integer.MAX_VALUE;
        String[] maxDifferenceArray = new String[10];
        String[] minDifferenceArray = new String[1000];
        int maxIndex = 0;
        int minIndex = 0;
        for(int i=0;i<n;i++){
           for(int k =0;k<(dijkstraList[i].length);k++){
               District[] districtNeighboor ;
               districtNeighboor = district[i].getNeighborss();
               boolean areNeighbors = false;
               for (District neighbor : districtNeighboor) {
                    if (neighbor.getName().equals(getDistrictName(k))) { 
                        areNeighbors = true;
                        break; // Komşu bulunduysa döngüye gerek yok
                    }
                }
                if (areNeighbors) {
                    continue;
                }
               if(i ==k) {
                 continue;
               }
               int difference = Math.abs((dijkstraList[i][k] - distanceBetweenDistrict[i][k]));
               System.out.println(getDistrictName(i)+" ile " +getDistrictName(k) +" karayollarına göre : " + distanceBetweenDistrict[i][k]+ " hesaplama: " + dijkstraList[i][k] + " aralarındaki fark: " +difference );
               
               if (difference > maxDifference) {
                     maxDifference = difference;
                     maxIndex = 0; 
                     maxDifferenceArray[maxIndex++] = getDistrictName(i) + " ile " + getDistrictName(k) + " fark: " + difference;
                 } else if (difference == maxDifference) {
                     maxDifferenceArray[maxIndex++] = getDistrictName(i) + " ile " + getDistrictName(k) + " fark: " + difference;
                 }
                 if (difference < minDifference) {
                     minDifference = difference;
                     minIndex = 0;  
                     minDifferenceArray[minIndex++] = getDistrictName(i) + " ile " + getDistrictName(k) + " fark: " + difference;
                 } else if (difference == minDifference) {
                     minDifferenceArray[minIndex++] = getDistrictName(i) + " ile " + getDistrictName(k) + " fark: " + difference;
                 }
                }
        }
         System.out.println("\nEn yüksek fark(lar):");
        for (int i = 0; i < maxIndex; i++) {
            System.out.println(maxDifferenceArray[i]);
        }
        System.out.println("\nEn düşük fark(lar):");
        for (int i = 0; i < minIndex; i++) {
            System.out.println(minDifferenceArray[i]);
        }
        }
 
}
