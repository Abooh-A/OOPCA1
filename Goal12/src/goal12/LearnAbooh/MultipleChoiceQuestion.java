/**
 *
 * @author Obaapanin Abooh Agyekum
 */

package goal12.LearnAbooh;

public class MultipleChoiceQuestion extends Question {

    private String[] options;
    private int correctIndex;

    public MultipleChoiceQuestion(String text, int points, String[] options, int correctIndex) {
        super(text, points);
        this.options = options;
        this.correctIndex = correctIndex;
    }

    @Override
    public String[] getOptions() {
        return options;
    }

    @Override
    public boolean checkAnswer(int selectedAnswer) {
        return correctIndex == selectedAnswer;
    }
    
    @Override
    public int getCorrectIndex(){
        return correctIndex;
    }

}
