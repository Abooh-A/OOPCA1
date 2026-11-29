/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.LearnAbooh;

/**
 *
 * @author Obaapanin Abooh Agyekum
 */
public class Details implements Displayable {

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

    @Override
    public String getDetails() {
        return "Details:\nName: " + name + ",\nUser ID: " + userId;
    }
    
    public String[] getFileNames(){
        String pledgeFile = name.toUpperCase() + "_pledges.dat";
        String scoreFile = name.toUpperCase() + "_scores.dat";
        String[] output = {pledgeFile, scoreFile};
        return output;
    }
}
