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
public class DiscardedEntry extends LogEntry {

    private String wasteReason; // extra field: why it was thrown away

    public DiscardedEntry(int id, String category, String itemType, double weightKg,
            LocalDate date, String wasteReason) {
        super(id, category, itemType, weightKg, date);
        this.wasteReason = wasteReason;
    }

    public String getWasteReason() { return wasteReason; }

    @Override
    public String getStatus() { return "discarded"; }
    
    //Throwing something away does not add to the footprint. 
    @Override
    public double getFootprintKg() { return 0.0; }
    
    //The whole weight of a discarded item counts as waste.
    @Override
    public double getWasteKg() { return weightKg; }

    //A discard is not something acquired, so it is left out of the circularity calculation.
    @Override
    public boolean isAcquisition() { return false; }

    @Override
    public String toFileString() { return "DISCARDED|" + baseFields() + "|" + clean(wasteReason); }

    //Parent's summary plus the reason in brackets.
    @Override
    public String getSummary() { return super.getSummary() + " (" + wasteReason + ")"; }
}