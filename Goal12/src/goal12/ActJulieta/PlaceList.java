/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.ActJulieta;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

/**
 *
 * @author Julieta Marina Sorrentino
 */
public final class PlaceList{ //Singleton Class
    //data members
    private ArrayList<Place> placesArrayList;
    private ArrayList<Place> generalInfo = new ArrayList<>();
        
    //CONSTRUCTORS 
    private PlaceList(){
        //a private constructor that reads places.dat into that field (reading code), with an empty list if it fails
        placesArrayList = new ArrayList<>();

        //read the file:
        try{
            FileInputStream inputPStream;
            ObjectInputStream objPStream;
            File f = new File("places.dat");
            inputPStream = new FileInputStream(f);
            objPStream = new ObjectInputStream(inputPStream);
            
            // store it in the arrayList
            placesArrayList = (ArrayList<Place>)objPStream.readObject();
            objPStream.close();
            
            System.out.println("Read");
            
        }catch(ClassNotFoundException | IOException er){
            System.out.println("Error" + er);
            placesArrayList.clear(); 
        }   
        
        loadGeneralInfo();
    }
    
    // INSTANCE
    private static PlaceList INSTANCE = new PlaceList();

    public static PlaceList getInstance(){
        return INSTANCE;
    }

    // Other Methods
    // SEARCH: typePlace and district, typePlace
    public ArrayList<Place> searchPlaces(ArrayList<String> typePlace, String district) {
        
        ArrayList<Place> resultSearch = new ArrayList<>();
        
        for (Place p: placesArrayList){
            if(typePlace.contains(p.getPlaceType()) && p.getDistrict().equals(district)){
                resultSearch.add(p);
            }
        } // end for loop
        
        return resultSearch;
    } // searchPlaces by typePlace and district
    
    
    public ArrayList<Place> searchPlaces(ArrayList<String> typePlace) {
        
        ArrayList<Place> resultSearch = new ArrayList<>();
        
        for (Place p: placesArrayList){
            if(typePlace.contains(p.getPlaceType())){
                resultSearch.add(p);
            }
        } // end for loop
        
        return resultSearch;
    } // searchPlaces by typePlace and district

    
    //List for extra information Non-Dublin
    private void loadGeneralInfo(){  //(String name, String placeType, String info, String link)
        generalInfo.add(new Place("MyWaste recycling finder", "glass", "Find recycling centres and bring banks anywhere in Ireland on the national waste website.", "https://mywaste.ie"));
        generalInfo.add(new Place("Oxfam Ireland shops", "oxfam_shop", "Donate clothes, books and homeware at Oxfam shops around Ireland. Also, find second-hand clothes and books.", "https://www.oxfamireland.org/shops"));
        generalInfo.add(new Place("WEEE Ireland free drop-off", "electronics", "Old electrical items and batteries can be dropped off for free at retailers and recycling centres around Ireland.", "https://www.weeeireland.ie/recycling-drop-off-map/"));
        generalInfo.add(new Place("Re-turn deposit return","DRS","Return bottles and cans with the Re-turn logo at any shop with a return machine and get your deposit back.","https://re-turn.ie"));
        
        //generalInfo.add(new Place());
        generalInfo.add(new Place("Libraries Ireland","library","Find your local public library and borrow books for free.","https://www.librariesireland.ie"));
        generalInfo.add(new Place("Refill shops","shop_refill","Find refill and zero-waste shops where you can bring your own containers.","https://circular.ie/articles/refill-reuse-repeat-a-kinder-way-to-shop"));
        generalInfo.add(new Place("Water refill points","water_refill","Find free public water refill points.","https://refill.ie/the-tap-map/"));
        generalInfo.add(new Place("Caffe Nero", "caffe_nero", "Bring your own cup to get extra loyalty stamps. They also offer student discount","https://www.caffenero.com/ie/stores"));  
    }
    
    public ArrayList<Place> searchGralInfo(ArrayList<String> typePlace) {
        ArrayList<Place> resultSearch = new ArrayList<>();
        
        for (Place g: generalInfo){
            if(typePlace.contains(g.getPlaceType())){
                resultSearch.add(g);
            }
        } // end for loop
        
        return resultSearch;
    } 
    
        
}
