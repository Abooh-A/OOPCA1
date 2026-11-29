/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.ActJulieta;

import java.io.Serializable;

/**
 *
 * @author Julieta Marina Sorrentino
 */
public class Recycle extends EcoAction implements Serializable{
    protected String wasteType;
    protected Place place;
    protected String district;

    //CONSTRUCTORS   
    public Recycle() {
    }

    public Recycle(String wasteType, String district, String placeType) {
        super(placeType);
        this.wasteType = wasteType;
        this.district = district;
    }

    public Recycle(String wasteType, String placeType) {
        super(placeType);
        this.wasteType = wasteType;
    }
    
    
    // SETTERS
    public void setWasteType(String wasteType) {
        this.wasteType = wasteType;
    }

    public void setPlace(Place place) {
        this.place = place;
    }

    public void setDistrict(String district) {
        this.district = district;
    }
    
    // GETTERS
    public String getWasteType() {
        return wasteType;
    }

    public Place getPlace() {
        return place;
    }
    
    //Display Details:
    //@Override
    public String displayDetails(){
        
        String details;
        
        if(place.getAddress() == null){
            details = "Waste Type: " + wasteType.toUpperCase() + "\n\tPlace: " + place.getName() + "\n\t" + place.getInfo() + "\n\tLink: " + place.getLink();
        }else{
            details = "Waste Type: " + wasteType.toUpperCase() + "\n\tPlace: " + place.getName() + "\n\tAddress: " + place.getAddress() + "\n\t" + place.getInfo();
        }
        
        return details;
    }
    
}
