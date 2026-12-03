/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.TrackEesha;

/**
 *
 * @author Eesha Penkey
 */
public class HouseholdRecord implements Savable{

    private int householdSize;
    private String category;
    private double totalKg; // total footprint of the household
    private double wasteKg; // total waste of the household
    private double circularityPercent; // percentage of items second-hand/repaired

    public HouseholdRecord(int householdSize, String category, double totalKg,
            double wasteKg, double circularityPercent) {
        // a household has at least 1 person, which also stops divide-by-zero below
        this.householdSize = householdSize < 1 ? 1 : householdSize;
        this.category = category;
        this.totalKg = totalKg;
        this.wasteKg = wasteKg;
        this.circularityPercent = circularityPercent;
    }

    public int getHouseholdSize() { return householdSize; }
    public String getCategory() { return category; }
    public double getTotalKg() { return totalKg; }
    public double getWasteKg() { return wasteKg; }
    public double getCircularityPercent() { return circularityPercent; }
    
    // per-person figures, so households of different sizes can be compared fairly
    public double getPerCapitaKg() { return totalKg / householdSize; }
    public double getPerCapitaWasteKg() { return wasteKg / householdSize; }

    // One line for the community file: size|category|totalKg|wasteKg|circularityPercent
    @Override
    public String toFileString() {
        return householdSize + "|" + category + "|" + totalKg + "|" + wasteKg + "|" + circularityPercent;
    }
}

