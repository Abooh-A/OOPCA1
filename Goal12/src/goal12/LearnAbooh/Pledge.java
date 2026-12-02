/**
 *
 * @author Obaapanin Abooh Agyekum
 */

package goal12.LearnAbooh;

import java.io.Serializable;

public abstract class Pledge implements Displayable, Serializable {

    protected String description, category;

    protected Pledge(String description, String category) {
        this.description = description;
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public abstract void updateProgress();

    public abstract String getType();
}
