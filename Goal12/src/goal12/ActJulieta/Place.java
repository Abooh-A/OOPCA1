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
public class Place implements Serializable {
    private String name, address, placeType, district, info, link;
    
    private static final long serialVersionUID = 1L;
    
    // CONSTRUCTOR
    public Place(String name, String address, String placeType, String district, String info, String link) {
        this.name = name;
        this.address = address;
        this.placeType = placeType;
        this.district = district;
        this.info = info;
        this.link = link;
    }

    public Place(String name, String placeType, String info, String link) {
        this.name = name;
        this.placeType = placeType;
        this.info = info;
        this.link = link;
    }
    
    
    // GETTERS
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPlaceType() {
        return placeType;
    }

    public String getDistrict() {
        return district;
    }

    public String getInfo() {
        return info;
    }

    public String getLink() {
        return link;
    }
    
      
    // getDetails 
    public String getDetails(){
        return "Name: " + name + "\nAddress: " + address + "\nPlace Type: " + placeType + "\nDistrict: " + district + "\nInfo: " + info + "\nLink: " +link;
    }
       
    // getGralInfo
    public String getGralInfo(){      
        return name + "\n" + info + "\n" + link;
    }
}
