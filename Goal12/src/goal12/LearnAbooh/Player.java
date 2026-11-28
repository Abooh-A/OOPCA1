/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.LearnAbooh;

/**
 *
 * @author Obaapanin Abooh Agyekum <your.name at your.org>
 */
import java.util.ArrayList;

public class Player {
    private Details playerDetails;
    private ArrayList<Score> scoreList;
    private int attemptCount;
    private ArrayList<Pledge> pledgeList;

    public Player(Details playerDetails) {
        this.playerDetails = playerDetails;
        attemptCount = 0;
        scoreList = new ArrayList<Score>();
        pledgeList = new ArrayList<Pledge>();
    }

    public ArrayList<Score> getScoreList() {
        return scoreList;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public ArrayList<Pledge> getPledgeList() {
        return pledgeList;
    }

    public Details getPlayerDetails() {
        return playerDetails;
    }
    
    public boolean removeScoreByAttempt(int attemptNo){
        scoreList.remove(attemptNo-1);
        return true;
    }
    
    public double findScoreByAttempt(int attemptNo){
        return scoreList.get(attemptNo-1).getPercentage();
    }
    
    public String getBestScore(){
        if (scoreList.size() == 0){
            return "You have not made any attempts";
        }
        double bestScore = findScoreByAttempt(0);
        int bestScoreIndex = 0;
        for (int i = 0; i < scoreList.size(); i++) {
            double currentScore = findScoreByAttempt(i);
            if (currentScore > bestScore){
                bestScore = currentScore;
                bestScoreIndex = i;
            }
        }
        return String.format("Your best Score was Attempt Number %d with a score of (%.2f%%)", (bestScoreIndex+1), bestScore) ;
        //string format https://www.w3schools.com/java/ref_string_format.asp
    }
    
    
    
    
}
