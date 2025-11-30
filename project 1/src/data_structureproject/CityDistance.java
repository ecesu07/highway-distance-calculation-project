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
public class CityDistance {
    private City[] cities = new City[82]; 
    private int[][] distanceBetweenCities = new int[81][];
    private int[][] neighboorsList = new int[81][81]; //sonsuz ve komşular arası mesafeler için
    int[][] dijkstraList = new int[81][81]; // dijkstra sonrası mesafeler
    //jagged arraye göre csv okuma metodu
    public void loadCityData(String csvFile) {
        String line;
        String csvSplitBy = ",";
        cities[0] = new City("iller");
        
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            int rowIndex = 0;
            br.readLine(); 

            line = br.readLine();
            if (line != null) {
                String[] data = line.split(csvSplitBy);
                for (int i = 2; i < data.length; i++) {
                    cities[i - 1] = new City(data[i].trim());
                }
            }

         
            int ındex = 0;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                int[] distances = new int[ındex + 1]; // Sadece gerekli sayıda eleman için alan ayır

                for (int i = 0; i <= ındex; i++) { // rowIndex + 1 kadar eleman oku
                    distances[i] = Integer.parseInt(data[i + 2].trim()); // İlgili veriyi al
                }

                distanceBetweenCities[ındex] = distances;
                ındex++;
        }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //jagged arrayi kare şeklinde matrise çevirme
    public int[][] transposeMatrix() {
       int maxColumns = 0;
        for (int[] row : distanceBetweenCities) {
            if (row != null && row.length > maxColumns) {
                maxColumns = row.length;
            }
        }

        // Yeni düzenlenmiş matrisi oluştur
        int[][] transpose = new int[maxColumns][distanceBetweenCities.length];

        // Orijinal dizideki sütunları, yeni dizide satır olarak kopyala
        for (int i = 0; i < distanceBetweenCities.length; i++) {
            if (distanceBetweenCities[i] != null) {
                for (int j = 0; j < distanceBetweenCities[i].length; j++) {
                    transpose[i][j] = distanceBetweenCities[i][j];
                    transpose[j][i] = distanceBetweenCities[i][j];
                }
            }
        }
        
        return transpose;
    }

    public String getCityName(int cityIndex) {
        return cities[cityIndex+1] != null ? cities[cityIndex+1].getName() : "Bilinmeyen Şehir";
    }
    // iki şehir arasındaki mesafe
    public int getDistanceBetweenCities(int city1, int city2) {
        if(city2>city1){
            return distanceBetweenCities[city2][city1];
        }else {
             return distanceBetweenCities[city1  ][city2 ];
        }
    }

    public void printAllDistances() {
        for (int i = 0; i < distanceBetweenCities.length; i++) {
            System.out.print("Şehir " + (i + 1) + " için mesafeler: ");
            for (int j = 0; j < distanceBetweenCities[i].length; j++) {
                System.out.print(distanceBetweenCities[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void printAllCities() {
        for (City city : cities) {
            if (city != null) {
                System.out.println(city.getName().toLowerCase());
            }
        }
    }
    // komşuları eklemek için
    public void addNeighboors(){
        cities[1].addNeighbor(new City[]{cities[31], cities[80], cities[46], cities[38], cities[51], cities[33]}); // 01
        cities[2].addNeighbor(new City[]{cities[63], cities[21], cities[44], cities[46], cities[27]}); // 02
        cities[3].addNeighbor(new City[]{cities[32], cities[42], cities[26], cities[43], cities[15], cities[20], cities[64]}); // 03
        cities[4].addNeighbor(new City[]{cities[65], cities[76], cities[36], cities[25], cities[49], cities[13]}); // 04
        cities[5].addNeighbor(new City[]{cities[66], cities[60], cities[55], cities[19]}); // 05
        cities[6].addNeighbor(new City[]{cities[42], cities[68], cities[40], cities[71], cities[18], cities[14], cities[26]}); // 06
        cities[7].addNeighbor(new City[]{cities[33], cities[70], cities[42], cities[32], cities[15], cities[48]}); // 07
        cities[8].addNeighbor(new City[]{cities[53], cities[25], cities[75]}); // 08
        cities[9].addNeighbor(new City[]{cities[48], cities[20], cities[45], cities[35]}); // 09
        cities[10].addNeighbor(new City[]{cities[35], cities[45], cities[43], cities[16], cities[17]}); // 10
        cities[11].addNeighbor(new City[]{cities[43], cities[26], cities[14], cities[54], cities[16]}); // 11
        cities[12].addNeighbor(new City[]{cities[21], cities[49], cities[25], cities[24], cities[23],cities[62]}); // 12
        cities[13].addNeighbor(new City[]{cities[56], cities[65], cities[4], cities[49], cities[72]}); // 13
        cities[14].addNeighbor(new City[]{cities[26], cities[6], cities[18], cities[67], cities[81], cities[54], cities[11],cities[78]}); // 14
        cities[15].addNeighbor(new City[]{cities[48], cities[7], cities[32], cities[3], cities[20]}); // 15
        cities[16].addNeighbor(new City[]{cities[10], cities[43], cities[11], cities[54], cities[41], cities[77]}); // 16
        cities[17].addNeighbor(new City[]{cities[10], cities[59], cities[22]}); // 17
        cities[18].addNeighbor(new City[]{cities[6], cities[71], cities[37], cities[14],cities[19], cities[78]}); // 18
        cities[19].addNeighbor(new City[]{cities[66], cities[5], cities[55], cities[57], cities[37], cities[18], cities[71]}); // 19
        cities[20].addNeighbor(new City[]{cities[48], cities[15], cities[3], cities[64], cities[45], cities[9]}); // 20
        cities[21].addNeighbor(new City[]{cities[63], cities[47], cities[72], cities[23],cities[49], cities[12], cities[44], cities[2]}); // 21
        cities[22].addNeighbor(new City[]{cities[17], cities[59], cities[39]}); // 22
        cities[23].addNeighbor(new City[]{cities[21], cities[12], cities[24], cities[62], cities[44]}); // 23
        cities[24].addNeighbor(new City[]{cities[23], cities[62], cities[12], cities[25], cities[69], cities[29], cities[28], cities[58],cities[44]}); // 24
        cities[25].addNeighbor(new City[]{cities[12], cities[49], cities[4], cities[36], cities[75], cities[8], cities[53],cities[69], cities[24]}); // 25
        cities[26].addNeighbor(new City[]{cities[3], cities[42], cities[6], cities[14], cities[11], cities[43]}); // 26
        cities[27].addNeighbor(new City[]{cities[79], cities[63], cities[2], cities[46], cities[80], cities[31]}); // 27
        cities[28].addNeighbor(new City[]{cities[29], cities[61], cities[24], cities[58], cities[52]}); // 28
        cities[29].addNeighbor(new City[]{cities[24], cities[69], cities[61], cities[28]}); // 29
        cities[30].addNeighbor(new City[]{cities[65], cities[73]}); // 30
        cities[31].addNeighbor(new City[]{cities[27], cities[1], cities[80]}); // 31
        cities[32].addNeighbor(new City[]{cities[7], cities[42], cities[3], cities[15]}); // 32
        cities[33].addNeighbor(new City[]{cities[1], cities[51], cities[42], cities[70], cities[7]}); // 33
        cities[34].addNeighbor(new City[]{cities[41], cities[59], cities[39]}); // 34
        cities[35].addNeighbor(new City[]{cities[9], cities[45], cities[10]}); // 35
        cities[36].addNeighbor(new City[]{cities[4], cities[76], cities[75], cities[25]}); // 36
        cities[37].addNeighbor(new City[]{cities[19], cities[57], cities[18], cities[78],cities[74]}); // 37
        cities[38].addNeighbor(new City[]{cities[1], cities[46], cities[58], cities[66], cities[50], cities[51]}); // 38
        cities[39].addNeighbor(new City[]{cities[22], cities[59], cities[34]}); // 39
        cities[40].addNeighbor(new City[]{cities[50], cities[66], cities[71], cities[6], cities[68]}); // 40
        cities[41].addNeighbor(new City[]{cities[77], cities[34], cities[16], cities[54]}); // 41
        cities[42].addNeighbor(new City[]{cities[7], cities[70], cities[33], cities[51], cities[68], cities[6], cities[26], cities[3], cities[32]}); // 42
        cities[43].addNeighbor(new City[]{cities[45], cities[64], cities[3], cities[26], cities[11], cities[16], cities[10]}); // 43
        cities[44].addNeighbor(new City[]{cities[46], cities[2], cities[21], cities[23], cities[24], cities[58]}); // 44
        cities[45].addNeighbor(new City[]{cities[35], cities[9], cities[20], cities[64], cities[43], cities[10]}); // 45
        cities[46].addNeighbor(new City[]{cities[27], cities[2], cities[44], cities[58], cities[38], cities[1], cities[80]}); // 46
        cities[47].addNeighbor(new City[]{cities[63], cities[21], cities[72], cities[56], cities[73]}); // 47
        cities[48].addNeighbor(new City[]{cities[7], cities[15], cities[20], cities[9]}); // 48
        cities[49].addNeighbor(new City[]{cities[21], cities[72], cities[13], cities[4], cities[25], cities[12]}); // 49
        cities[50].addNeighbor(new City[]{cities[51], cities[38], cities[66], cities[40], cities[68]}); // 50
        cities[51].addNeighbor(new City[]{cities[50], cities[38], cities[1], cities[33], cities[42], cities[68]}); // 51
        cities[52].addNeighbor(new City[]{cities[58], cities[55], cities[60],cities[28]}); // 52
        cities[53].addNeighbor(new City[]{cities[8], cities[25], cities[69], cities[61]}); // 53
        cities[54].addNeighbor(new City[]{cities[81], cities[14], cities[11], cities[16], cities[41]}); // 54
        cities[55].addNeighbor(new City[]{cities[52], cities[60], cities[5], cities[19], cities[57]}); // 55
        cities[56].addNeighbor(new City[]{cities[65], cities[13],cities[47], cities[72], cities[73]}); // 56
        cities[57].addNeighbor(new City[]{cities[19], cities[37], cities[55]}); // 57
        cities[58].addNeighbor(new City[]{cities[38], cities[46], cities[44], cities[24], cities[28], cities[52], cities[60], cities[66]}); // 58
        cities[59].addNeighbor(new City[]{cities[34], cities[39], cities[22], cities[17]}); // 59
        cities[60].addNeighbor(new City[]{cities[58], cities[5], cities[52], cities[55],cities[66]}); // 60
        cities[61].addNeighbor(new City[]{cities[53], cities[29], cities[69], cities[28]}); // 61
        cities[62].addNeighbor(new City[]{cities[23], cities[12], cities[24]}); // 62
        cities[63].addNeighbor(new City[]{cities[27], cities[2], cities[21], cities[47]}); // 63
        cities[64].addNeighbor(new City[]{cities[45], cities[20], cities[3], cities[43]}); // 64
        cities[65].addNeighbor(new City[]{cities[30], cities[56], cities[73], cities[13], cities[4]}); // 65
        cities[66].addNeighbor(new City[]{cities[38], cities[58],cities[5],cities[60], cities[19], cities[71], cities[40], cities[50]}); // 66
        cities[67].addNeighbor(new City[]{cities[74], cities[78], cities[14], cities[81]}); // 67
        cities[68].addNeighbor(new City[]{cities[51], cities[42], cities[40], cities[6], cities[50],}); // 68
        cities[69].addNeighbor(new City[]{cities[24], cities[25], cities[29], cities[53],cities[61]}); // 69
        cities[70].addNeighbor(new City[]{cities[33], cities[42], cities[7]}); // 70
        cities[71].addNeighbor(new City[]{cities[40], cities[66], cities[19], cities[18], cities[6]}); // 71
        cities[72].addNeighbor(new City[]{cities[47], cities[21], cities[13], cities[49],cities[56]}); // 72
        cities[73].addNeighbor(new City[]{cities[47], cities[56], cities[65], cities[30]}); // 73
        cities[74].addNeighbor(new City[]{cities[37], cities[67], cities[78]}); // 74
        cities[75].addNeighbor(new City[]{cities[36], cities[25], cities[8]}); // 75
        cities[76].addNeighbor(new City[]{cities[36], cities[4]}); // 76
        cities[77].addNeighbor(new City[]{cities[41], cities[16]}); // 77
        cities[78].addNeighbor(new City[]{cities[37], cities[67], cities[14],cities[18], cities[74]}); // 78
        cities[79].addNeighbor(new City[]{cities[27]}); // 79
        cities[80].addNeighbor(new City[]{cities[27], cities[46], cities[1], cities[31]}); // 80
        cities[81].addNeighbor(new City[]{cities[67], cities[14], cities[54]}); // 81
    }
    //komşuları alma
    public void getNeighboors(){
       City[] neighboorsOfCity = cities[21].getNeighborss();
       System.out.println("Neighbors of " + cities[21].getName() + ":");
        for (City neighbor : neighboorsOfCity) {
            System.out.println(neighbor.getName());
            System.out.println(cities[21].getIndex(cities, neighbor));
        }
    }
    //komşuların mesafeleriyle sonsuz değerleri ekleyen method
    public void neighboorsDistanceList(){
        City[] neighboorsOfCity;
    
        for (int i = 0; i < neighboorsList.length; i++) {
            neighboorsOfCity = cities[i+1].getNeighborss();
                 
                    for (int j = 0; j < neighboorsList[i].length; j++) {
                        boolean isNeighbor = false;
                        for (City neighbor : neighboorsOfCity) {
                            if (cities[i+1].getIndex(cities, neighbor) == j+1) { 
                                isNeighbor = true;
                                break; 
                            }
                        }
                        if (!isNeighbor) {
                            neighboorsList[i][j] = Integer.MAX_VALUE; // veya Double.POSITIVE_INFINITY
                        }
                        if (neighboorsList[i][j] == Integer.MAX_VALUE) {
                         
                        } else {
                            neighboorsList[i][j]= transposeMatrix()[i][j];
                        }
                    }
        }
        printDistanceMatrix(neighboorsList);
    }
   //matrisi yazdırma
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
    //dijkstra algoritması methodu
    public int[] dijkstra(int selectCity){
        int n = neighboorsList.length;
        int[] distances = new int[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(distances,Integer.MAX_VALUE);
        distances[selectCity] =0;
        for(int i =0;i<n-1;i++){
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
    //dijkstra listesini döndüren method
    public int[][] dijkstraList(){
        int[] dijkstraCity;
        for(int i =0; i<neighboorsList.length;i++){
            dijkstraCity = dijkstra(i);
            dijkstraList[i]= dijkstraCity;
        }
        return dijkstraList;
    }
    // minimum uzaklığı bulan method
    public int minDistance(boolean[] visitList,int[] distanceList){
        int min = Integer.MAX_VALUE;
        int index = -1;
        for (int i = 0; i < distanceList.length; i++) {
            if (!visitList[i] && distanceList[i] < min ) {
                min = distanceList[i];
                index = i;
            }

        }

        return index;
}
    public void printArray(int[] array) {
    for (int i = 0; i < array.length; i++) {
        System.out.print(array[i] + " ");
    }
    System.out.println(); // Sonunda yeni bir satıra geçmek için
    }

     public int[][] getDistanceBetweenCity() {
        return distanceBetweenCities;
    }
     // her şehir arasındaki mesafeyi, en küçük ve en büyük farkları yazdıran method. Karayollarına göre ve dijkstra methodumuza göre
    public void printDijkstraList(int[][] dijkstraList){
        int n = dijkstraList.length;
        City city = null;
        int maxDifference = Integer.MIN_VALUE;
        int minDifference = Integer.MAX_VALUE;
        String[] maxDifferenceArray = new String[10];
        String[] minDifferenceArray = new String[1000];
        int maxIndex = 0;
        int minIndex = 0;
        for(int i=0;i<n;i++){
           for(int k =0;k<(dijkstraList[i].length);k++){
               City[] neighboorsOfCity;
               neighboorsOfCity = cities[i+1].getNeighborss();
               boolean areNeighbors = false;
               for (City neighbor : neighboorsOfCity) {
                    if (neighbor.getName().equals(getCityName(k))) { 
                        areNeighbors = true;
                        break; // Komşu bulunduysa döngüye gerek yok
                    }
                }
                if (areNeighbors) {
                    continue;
                }
               if(i ==k){
                   continue;
               }
               int difference = Math.abs((dijkstraList[i][k] - transposeMatrix()[i][k]));
               System.out.println(getCityName(i)+ "("+(city.getIndex(cities, cities[i+1]))+")"+" ile " +getCityName(k)+"("+(city.getIndex(cities, cities[k+1]))+")" +" karayollarına göre :" + transposeMatrix()[i][k]+ "hesaplama:" + dijkstraList[i][k] + "aralarındaki fark:" +difference );
                if (difference > maxDifference) {
                     maxDifference = difference;
                     maxIndex = 0; 
                     maxDifferenceArray[maxIndex++] = getCityName(i) + " ile " + getCityName(k) + " fark: " + difference;
                 } else if (difference == maxDifference) {
                     maxDifferenceArray[maxIndex++] = getCityName(i) + " ile " + getCityName(k) + " fark: " + difference;
                 }
                 if (difference < minDifference) {
                     minDifference = difference;
                     minIndex = 0;  
                     minDifferenceArray[minIndex++] = getCityName(i) + " ile " + getCityName(k) + " fark: " + difference;
                 } else if (difference == minDifference) {
                     minDifferenceArray[minIndex++] = getCityName(i) + " ile " + getCityName(k) + " fark: " + difference;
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

