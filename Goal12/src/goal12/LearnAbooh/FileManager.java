/**
 *
 * @author Obaapanin Abooh Agyekum
 */
package goal12.LearnAbooh;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class FileManager { //Handling all file input/output for learn section

    private String questionFile, pledgeFile, scoreFile;

    public FileManager(String questionFile, String pledgeFile, String scoreFile) {
        // passing in file paths so the class can work with all the files
        this.questionFile = questionFile;
        this.pledgeFile = pledgeFile;
        this.scoreFile = scoreFile;
    }

    public void loadQuestions(Quiz quiz) {
        // reading questions in line by line from text file and adding them to quiz
        try {
            File f = new File(questionFile);
            FileReader fr = new FileReader(f);
            BufferedReader bReader = new BufferedReader(fr);

            String line = bReader.readLine();
            int lineNumber = 0;

            while (line != null) {// while something is read start
                lineNumber++;

                if (!line.trim().isEmpty()) {// skipping blank lines to avoid errors
                    try {
                        String[] qParts = line.split("\\|"); //splitting up the Parts of the line
                        String qType = qParts[0].trim(); //storing question qType

                        if ("MC".equalsIgnoreCase(qType)) {// "MC" lines format: type|text|points|options|correctIndex
                            String qText = qParts[1];
                            int points = Integer.parseInt(qParts[2].trim());
                            String[] options = qParts[3].split(";");
                            int correctIndex = Integer.parseInt(qParts[4].trim());

                            MultipleChoiceQuestion mcQuestion
                                    = new MultipleChoiceQuestion(qText, points, options, correctIndex);
                            quiz.addQuestion(mcQuestion);

                        } else if ("TF".equalsIgnoreCase(qType)) { // "TF" lines format: type|text|points|true/false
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

    public void savePledges(Player player) {
        // writing the whole PledgeList (ArrayList) to a .dat file
        File f;
        FileOutputStream foStream;
        ObjectOutputStream ooStream;

        try {
            f = new File(pledgeFile);
            foStream = new FileOutputStream(f);//creating new .dat file if doesn't exist yet
            ooStream = new ObjectOutputStream(foStream);

            ooStream.writeObject(player.getPledgeList());
            ooStream.close();
        } catch (IOException er) {
            JOptionPane.showMessageDialog(null, "Error writing to file: " + er);
        }
    }

    public void loadPledges(Player player) {
        // reading saved ArrayList back from .dat file
        File f = new File(pledgeFile);
        if (!f.exists()) {
            return;
        }

        FileInputStream fiStream;
        ObjectInputStream oiStream;
        try {
            fiStream = new FileInputStream(f);
            oiStream = new ObjectInputStream(fiStream);

            ArrayList<Pledge> loadedList = (ArrayList<Pledge>) oiStream.readObject();
            oiStream.close();

            for (Pledge p : loadedList) {
                player.addPledge(p);
            }
        } catch (InvalidClassException er) { //ran ito this error but should be prevented by serialVersionUIDs added but adding a specific instruction in case
            JOptionPane.showMessageDialog(null, "Saved pledges are from an older version and can't be loaded. Please delete " + pledgeFile + " and restart.");
        } catch (ClassNotFoundException | IOException er) {
            JOptionPane.showMessageDialog(null, "Error loading file: " + er);
        }
    }

    public void saveScores(Player player) {
        // writing the whole ScoreList (ArrayList) to a .dat file
        File f;
        FileOutputStream foStream;
        ObjectOutputStream ooStream;

        try {
            f = new File(scoreFile);
            foStream = new FileOutputStream(f);
            ooStream = new ObjectOutputStream(foStream);

            ooStream.writeObject(player.getScoreList());
            ooStream.close();
        } catch (IOException er) {
            JOptionPane.showMessageDialog(null, "Error writing to file: " + er);
        }
    }

    public void loadScores(Player player) {
        // reading saved ArrayList back from .dat file
        File f = new File(scoreFile);
        if (!f.exists()) {
            return;
        }

        FileInputStream fiStream;
        ObjectInputStream oiStream;
        try {
            fiStream = new FileInputStream(f);
            oiStream = new ObjectInputStream(fiStream);

            ArrayList<Score> loadedList = (ArrayList<Score>) oiStream.readObject();
            oiStream.close();

            for (Score s : loadedList) {
                player.addScore(s);
            }
        } catch (InvalidClassException er) {
            JOptionPane.showMessageDialog(null, "Saved scores are from an older version and can't be loaded. Please delete " + scoreFile + " and restart.");
        } catch (ClassNotFoundException | IOException er) {
            JOptionPane.showMessageDialog(null, "Error loading file: " + er);
        }
    }
}
