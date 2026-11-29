/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.LearnAbooh;

import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author Obaapanin Abooh Agyekum <your.name at your.org>
 */
public class Quiz {

    private ArrayList<Question> questionList;

    public Quiz() {
        questionList = new ArrayList<Question>();
    }

    public void addQuestion(Question question) {
        questionList.add(question);
    }

    public Question getQuestion(int index) {
        return questionList.get(index);
    }

    public int getQuestionCount() {
        return questionList.size(); //number of questions
    }

    public int getTotalPoints() {
        int totalPts = 0;
        for (Question question : questionList) {
            totalPts += question.getPoints();
        }//calculating the total number of points a player could aquire
        return totalPts;
    }

    public void shuffleAndLimit(int max) {
        //setting max num of questions and shuffling chosen questions to avoid xtra long quizes
        if (questionList == null || max < 0) {
            return;
        }

        Collections.shuffle(questionList); //https://www.geeksforgeeks.org/java/collections-shuffle-method-in-java-with-examples/

        while (questionList.size() > max) {
            questionList.remove(questionList.size() - 1);
        }
    }

}
