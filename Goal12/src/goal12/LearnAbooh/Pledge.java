/**
 *
 * @author Obaapanin Abooh Agyekum
 */
package goal12.LearnAbooh;

import java.io.Serializable;

public abstract class Pledge implements Displayable, Serializable, Searchable {

    protected String description, category;
    private static final long serialVersionUID = 1L; //to prevent Serializable error when classes change
    //https://chromium.googlesource.com/android_tools/+/HEAD/sdk/sources/android-25/java/io/Serializable.java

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

    @Override
    public boolean matches(String keyword) {
        return description.toLowerCase().contains(keyword.toLowerCase());
    }

    @Override
    public Object[] toTableRow() {
        return new Object[]{description, category, getType(), getDetails()};
    }
}
