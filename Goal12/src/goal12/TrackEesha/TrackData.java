/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.TrackEesha;

/**
 *
 * @author Eesha Penkey
 */
public class TrackData {
    // text used for "no category filter" in the totals and in the benchmark
    public static final String ALL_CATEGORIES = "all categories";
    
    // categories offered on the log screen
    public static final String[] CATEGORIES = {
        "food", "electronics", "clothing", "furniture", "plastic", "chemicals", "metals"
    };
        
    // categories offered on the benchmark screen: the same list plus "all categories"
    public static final String[] BENCHMARK_CATEGORIES = {
        "food", "electronics", "clothing", "furniture", "plastic", "chemicals", "metals", ALL_CATEGORIES
    };
    
    // reasons offered in the dialog when an item is logged as discarded
    public static final String[] WASTE_REASONS = {"broken", "unwanted", "expired / spoiled", "packaging"};

    private TrackData() { }

    // Item types offered for a category. 
    public static String[] getItemTypes(String category) {
        if ("electronics".equals(category)) {
            return new String[]{"phone", "laptop", "small appliance", "accessories"};
        } else if ("clothing".equals(category)) {
            return new String[]{"tops", "trousers", "shoes", "outerwear"};
        } else if ("furniture".equals(category)) {
            return new String[]{"tables / desks", "chairs / sofas", "beds / wardrobes", "shelving / small furniture"};
        } else if ("plastic".equals(category)){
            return new String[]{"bottles / bags", "food packaging", "reusable containers", "other plastic"};
        } else if ("chemicals".equals(category)){
            return new String[]{"household cleaners", "detergents", "paints / solvents", "garden chemicals"};
        } else if ("metals".equals(category)){
            return new String[]{"cans / tins", "foil / trays", "scrap metal / tools", "cookware"};
        }
        
    // anything else is food (the first category, so it is also the default)
        return new String[]{"produce", "meat/dairy", "bakery", "packaged goods"};
    }

    //Packaged goods and packaging are treated as single-use items. 
    public static boolean isSingleUse(String itemType) {
        return "packaged goods".equals(itemType)
            || "food packaging".equals(itemType)
            || "bottles / bags".equals(itemType)
            || "foil / trays".equals(itemType);
    }
    
    //shared helper to call it from both
    public static boolean saveAll(String fileName, java.util.List<? extends Savable> items) {
    try (java.io.PrintWriter out = new java.io.PrintWriter(new java.io.FileWriter(fileName))) {
        for (Savable item : items) {
            out.println(item.toFileString());
        }
        return true;
    } catch (java.io.IOException e) {
        System.out.println("Could not save " + fileName + ": " + e.getMessage());
        return false;
    }
}
}
