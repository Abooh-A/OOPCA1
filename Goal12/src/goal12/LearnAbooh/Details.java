/**
 *
 * @author Obaapanin Abooh Agyekum
 */
package goal12.LearnAbooh;

public class Details {

    private String name, userId;
    private static int playerCounter = 1;
    
    public Details(String name) {
        this.name = name;
        userId = "P-" + playerCounter + name.charAt(0);
        playerCounter += 1;
    }

    public String getName() {
        return name;
    }

    public String getUserId() {
        return userId;
    }
    
    public String[] getFileNames(){
        String pledgeFile = name.toUpperCase() + "_pledges.dat";
        String scoreFile = name.toUpperCase() + "_scores.dat";
        String[] output = {pledgeFile, scoreFile};
        return output;
    }
}
