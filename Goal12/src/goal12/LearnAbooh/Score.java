/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.LearnAbooh;

/**
 *
 * @author Obaapanin Abooh Agyekum <your.name at your.org>
 */
import java.io.Serializable;

public class Score implements Displayable, Serializable {

    private int points, totalPoints, attemptNo;

    public Score(int points, int totalPoints, int attemptNo) {
        this.points = points;
        this.totalPoints = totalPoints;
        this.attemptNo = attemptNo;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public int getAttemptNo() {
        return attemptNo;
    }

    public double getPercentage() {
        return ((double) points / (double) totalPoints) * 100;
    }

    @Override
    public String getDetails() {
        if (totalPoints != 0) {
            return String.format("Attempt Number: %d - Score: %d/%d (%.2f%%)", attemptNo, points, totalPoints, getPercentage());
            //string format https://www.w3schools.com/java/ref_string_format.asp
        } else {
            return "Quiz Generation Error - Please try again";
        }
    }

}
