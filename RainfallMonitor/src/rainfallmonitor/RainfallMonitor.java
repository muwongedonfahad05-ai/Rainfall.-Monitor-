/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rainfallmonitor;

import java.util.Random;

public class RainfallMonitor {
    public static void main(String[] args) {
        // (i) Generate 30 random daily rainfall readings between 0 and 60 mm
        Random rand = new Random();
        int[] dailyRainfall = new int[30];
        
        System.out.println("=== NARO Namulonge Rainfall Monitoring System ===");
        System.out.println("Day\tRainfall (mm)");
        System.out.println("---\t-------------");
        
        for (int day = 0; day < 30; day++) {
            dailyRainfall[day] = rand.nextInt(61); // 0 to 60 inclusive
            System.out.println((day+1) + "\t" + dailyRainfall[day]);
        }
        
        // (ii) Compute total and average monthly rainfall
        int totalRainfall = 0;
        for (int day = 0; day < 30; day++) {
            totalRainfall += dailyRainfall[day];
        }
        double averageRainfall = totalRainfall / 30.0;
        
        System.out.println("\n=== Summary Statistics ===");
        System.out.println("Total Rainfall: " + totalRainfall + " mm");
        System.out.printf("Average Daily Rainfall: %.2f mm\n", averageRainfall);
        
        // (iii) Count and report wet days (rainfall > 30 mm)
        int wetDays = 0;
        for (int day = 0; day < 30; day++) {
            if (dailyRainfall[day] > 30) {
                wetDays++;
            }
        }
        System.out.println("Wet Days (> 30 mm): " + wetDays);
        
        // (iv) Classify the month using if-else-if structure
        System.out.print("Month Classification: ");
        if (totalRainfall <= 300) {
            System.out.println("DRY (Total ≤ 300 mm) - Warning: Possible drought");
        } else if (totalRainfall < 600) { // 300-600 mm range
            System.out.println("NORMAL (300-600 mm) - Conditions favorable");
        } else { // totalRainfall >= 600
            System.out.println("FLOOD-RISK (Total ≥ 600 mm) - Alert: Potential flooding");
        }
    }
}