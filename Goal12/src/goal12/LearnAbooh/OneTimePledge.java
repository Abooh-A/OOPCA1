/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.LearnAbooh;

/**
 *
 * @author Obaapanin Abooh Agyekum <your.name at your.org>
 */
public class OneTimePledge extends Pledge {

    private boolean completed;
    private String targetDate;

    public OneTimePledge(String description, String category, String targetDate) {
        super(description, category);
        completed = false;
        this.targetDate = targetDate;
    }

    public void markComplete() {
        completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }

    @Override
    public String getDetails() {
        return "Target Date: " + targetDate + " - " + ((completed) ? "Done" : "Not Done"); //shorthand if else https://www.w3schools.com/java/java_conditions_shorthand.asp
    }
    
    @Override
    public void updateProgress() {
        markComplete();
    }
    
    @Override
    public String getType() {
        return "One-time Pledge";
    }

}
