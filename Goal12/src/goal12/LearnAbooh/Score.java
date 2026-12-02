/**
 *
 * @author Obaapanin Abooh Agyekum
 */
package goal12.LearnAbooh;

import java.io.Serializable;

public class Score implements Displayable, Serializable, Searchable {

    private int points, totalPoints, attemptNo;
    private static final long serialVersionUID = 1L;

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

    @Override
    public boolean matches(String keyword) {
        return String.valueOf(attemptNo).equals(keyword.trim());
    }

    @Override
    public Object[] toTableRow() {
        String formattedScore = points + "/" + totalPoints;
        String formattedPercentage = String.format("%.2f%%", getPercentage());
        return new Object[]{attemptNo, formattedScore, formattedPercentage};
    }
}
