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

    public Details getPlayerDetails() {
        return playerDetails;
    }

    //Score relevant methods
    public ArrayList<Score> getScoreList() {
        return scoreList;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public void addScore(Score score) {
        scoreList.add(score);
        attemptCount += 1;
    }

    public double findScoreByAttempt(int attemptNo) {
        for (Score score : scoreList) {//for-each loop
            if (score.getAttemptNo() == attemptNo) {
                return score.getPercentage();
            }
        }
        return -1;
    }

    public Score getBestScore() {
        if (scoreList.size() == 0) {
            return null;
        }
        Score bestScore = scoreList.get(0);
        double bestScorePercent = bestScore.getPercentage();
        for (Score score : scoreList) {
            if (score.getPercentage() > bestScorePercent) {
                bestScore = score;
                bestScorePercent = score.getPercentage();
            }
        }
        return bestScore;
    }

    //Pledge relevant methods
    public ArrayList<Pledge> getPledgeList() {
        return pledgeList;
    }

    public void addPledge(Pledge pledge) {
        pledgeList.add(pledge);
    }

    public int getPledgeCount() {
        return pledgeList.size();
    }

    private boolean isValidIndex(int index) { //private method to avoid repeatedly typing out checks
        if (pledgeList.isEmpty() || index >= pledgeList.size() || index < 0) {
            //checking if list is empty 
            //checking searched pledge index is a valid number in the list
            return false;
        }
        return true;
    }

    public boolean removePledge(int index) {
        if (isValidIndex(index)) {
            pledgeList.remove(index);
            return true;//pledge removed
        }
        return false;
    }

    public boolean updatePledge(int index, Pledge pledge) {
        if (isValidIndex(index)) {
            pledgeList.set(index, pledge);
            return true;//pledge updated
        }
        return false;
    }

    public int findPledge(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return -1;//no input
        }
        if (pledgeList.isEmpty()) {
            return -2;//no pledges
        }

        keyword = keyword.toLowerCase().trim();

        for (int i = 0; i < pledgeList.size(); i++) {
            Pledge currentPledge = pledgeList.get(i);
            if (currentPledge != null && currentPledge.getDescription() != null) {
                if (currentPledge.getDescription().toLowerCase().contains(keyword)) {
                    return i;
                }
            }
        }

        return -3;//not found
    }

}
