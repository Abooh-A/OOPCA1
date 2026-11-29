/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.LearnAbooh;

/**
 *
 * @author Obaapanin Abooh Agyekum
 */
public class OngoingPledge extends Pledge {

    private String frequency;
    private int lengthKept;

    public OngoingPledge(String description, String category, String frequency) {
        super(description, category);
        this.frequency = frequency;
        lengthKept = 0;
    }

    public void logLength() {
        lengthKept += 1;
    }

    public int getLengthKept() {
        return lengthKept;
    }
    
    public void resetLengthKept() {
        lengthKept = 0;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    private String frequencyToMeasure() {
        if (frequency.equalsIgnoreCase("weekly")) {
            return "week(s)";
        } else if (frequency.equalsIgnoreCase("daily")) {
            return "day(s)";
        } else if (frequency.equalsIgnoreCase("monthly")) {
            return "month(s)";
        } else {
            return "Error: no measure";
        }
    }

    @Override
    public String getDetails() {
        return frequency + ": kept " + lengthKept + " " + frequencyToMeasure();
    }

    @Override
    public void updateProgress() {
        logLength();
    }

    @Override
    public String getType() {
        return "Ongoing Pledge";
    }

}
