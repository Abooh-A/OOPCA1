/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.LearnAbooh;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author Obaapanin Abooh Agyekum <your.name at your.org>
 */
public class FileManager {

    private String questionFile, pledgeFile, scoreFile;

    public FileManager(String questionFile, String pledgeFile, String scoreFile) {
        this.questionFile = questionFile;
        this.pledgeFile = pledgeFile;
        this.scoreFile = scoreFile;
    }

    public void loadQuestions(Quiz quiz) {

        try {
            File f = new File(questionFile);
            FileReader fr = new FileReader(f);
            BufferedReader bReader = new BufferedReader(fr);

            String line = bReader.readLine();
            int lineNumber = 0;

            while (line != null) {// while something is read start
                lineNumber++;

                if (!line.trim().isEmpty()) {
                    try {
                        String[] qParts = line.split("\\|"); //splitting up the Parts of the line
                        String qType = qParts[0].trim(); //storing question qType

                        if ("MC".equalsIgnoreCase(qType)) {
                            String qText = qParts[1];
                            int points = Integer.parseInt(qParts[2].trim());
                            String[] options = qParts[3].split(";");
                            int correctIndex = Integer.parseInt(qParts[4].trim());

                            MultipleChoiceQuestion mcQuestion
                                    = new MultipleChoiceQuestion(qText, points, options, correctIndex);
                            quiz.addQuestion(mcQuestion);

                        } else if ("TF".equalsIgnoreCase(qType)) {
                            String text = qParts[1];
                            int points = Integer.parseInt(qParts[2].trim());
                            boolean correctAnswer = Boolean.parseBoolean(qParts[3].trim());

                            TrueFalseQuestion tfQuestion
                                    = new TrueFalseQuestion(text, points, correctAnswer);
                            quiz.addQuestion(tfQuestion);
                        }
                    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                        JOptionPane.showMessageDialog(null, "Skipping malformed line " + lineNumber + ": " + e, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                line = bReader.readLine();
            }//while end
            bReader.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading quiz file: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
