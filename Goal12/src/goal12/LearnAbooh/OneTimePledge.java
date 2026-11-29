/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.LearnAbooh;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Obaapanin Abooh Agyekum <your.name at your.org>
 */
public class OneTimePledge extends Pledge {

    private boolean completed;
    private Date targetDate;

    public OneTimePledge(String description, String category, Date targetDate) {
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

    public Date getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(Date targetDate) {
        this.targetDate = targetDate;
    }

    @Override
    public String getDetails() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        return "Target Date: " + dateFormat.format(targetDate) + " - " + ((completed) ? "Done" : "Not Done"); //shorthand if else https://www.w3schools.com/java/java_conditions_shorthand.asp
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
