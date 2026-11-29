/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.ActJulieta;

/**
 *
 * @author Julieta Marina Sorrentino
 */
public abstract class EcoAction{
    protected String placeType;
    
    //CONSTRUCTORS
    protected EcoAction(String placeType) {
        this.placeType = placeType;
    }

    protected EcoAction() {
    }
    
    
    //SETTERS
    protected void setPlaceType(String placeType) {
        this.placeType = placeType;
    }
    
    //Others
    //protected abstract String displayDetails();
}
