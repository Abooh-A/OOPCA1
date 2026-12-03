/**
 *
 * @author Obaapanin Abooh Agyekum
 */

package goal12.LearnAbooh;

public abstract class Question {

    protected String text;
    protected int points;

    protected Question(String text, int points) {
        this.text = text;
        this.points = points;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getPoints() {
        return points;
    }

    public abstract String[] getOptions();

    public abstract boolean checkAnswer(int selectedAnswer);
    
    public abstract int getCorrectIndex(); 

}
