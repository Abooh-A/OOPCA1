/**
 *
 * @author Obaapanin Abooh Agyekum
 */

package goal12.LearnAbooh;

public class TrueFalseQuestion extends Question {

    private boolean correctAnswer;

    public TrueFalseQuestion(String text, int points, boolean correctAnswer) {
        super(text, points);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public String[] getOptions() {
        return new String[]{"True", "False"};
    }

    @Override
    public boolean checkAnswer(int selectedAnswer) {
        if (selectedAnswer == 0) {//checking selected option is true
            return true == correctAnswer;//checking if the correct answere is true
        } else {
            return false == correctAnswer; //checking if the correct answere is false
        }
    }
    
    @Override
    public int getCorrectIndex(){
        return (correctAnswer) ? 0 : 1;
    }
}
