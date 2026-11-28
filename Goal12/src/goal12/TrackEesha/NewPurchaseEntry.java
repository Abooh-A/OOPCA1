/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.TrackEesha;
import java.time.LocalDate;

/**
 *
 * @author Eesha Penkey <your.name at your.org>
 */
public class NewPurchaseEntry extends LogEntry {
    // single-use items count for 25% more material than their weight
    private static final double SINGLE_USE_FACTOR = 1.25;

    private boolean isSingleUse; // extra field that only a new purchase has

    public NewPurchaseEntry(int id, String category, String itemType, double weightKg,
            LocalDate date, boolean isSingleUse) {
        super(id, category, itemType, weightKg, date); // parent stores the shared fields
        this.isSingleUse = isSingleUse; // child stores its own field
    }

    public boolean isSingleUse() { return isSingleUse; }

    @Override
    public String getStatus() { return "new"; }
    
    //Footprint = weight, or weight x 1.25 if the item is single-use. 
    @Override
    public double getFootprintKg() {
        return isSingleUse ? weightKg * SINGLE_USE_FACTOR : weightKg;
    }

    @Override
    public String toFileString() { return "NEW|" + baseFields() + "|" + isSingleUse; }
    
    //Parent's summary plus a "(single-use)" note when it applies. 
    @Override
    public String getSummary() {
        return super.getSummary() + (isSingleUse ? " (single-use)" : "");
    }
}
