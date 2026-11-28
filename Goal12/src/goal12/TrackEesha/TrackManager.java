/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package goal12.TrackEesha;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Eesha Penkey <your.name at your.org>
 */
public class TrackManager {
    // file the entries are saved to (created in the project folder)
    private static final String ENTRY_FILE = "track_entries.txt";

    // one shared manager so the data survives moving between Track screens
    private static TrackManager shared;

    // the list of entries; it holds NewPurchaseEntry, SecondHandEntry and DiscardedEntry objects
    private ArrayList<LogEntry> entries;
    private int nextId;

    public TrackManager() {
        entries = new ArrayList<>();
        nextId = 1;
    }

    // returns the shared manager. The first call creates it and loads the file.
    public static TrackManager getShared() {
        if (shared == null) {
            shared = new TrackManager();
            shared.loadFromFile();
        }
        return shared;
    }

    public int getNextId() { return nextId; }
    
    //Adds an entry to the list. Returns false if it is null.
    public boolean addEntry(LogEntry entry) {
        if (entry == null) {
            return false;
        }
        entries.add(entry);
        // keep nextId above the highest id so ids never repeat (also matters when loading a file)
        if (entry.getId() >= nextId) {
            nextId = entry.getId() + 1;
        }
        return true;
    }
    
    //Search by category. Not case-sensitive and partial matches work (e.g. "clo" finds clothing).
    public ArrayList<LogEntry> getEntries() { return entries; }

    public int getEntryCount() { return entries.size(); }

    //Case-insensitive, partial matches allowed (e.g. "clo" finds clothing). 
    public ArrayList<LogEntry> searchByCategory(String category) {
        ArrayList<LogEntry> found = new ArrayList<>();
        String wanted = category.trim().toLowerCase();
        for (LogEntry entry : entries) {
            if (entry.getCategory().toLowerCase().contains(wanted)) {
                found.add(entry);
            }
        }
        return found;
    }

    //Search by date range. Both dates are included (from or later, and to or earlier).
    public ArrayList<LogEntry> searchByDateRange(LocalDate from, LocalDate to) {
        ArrayList<LogEntry> found = new ArrayList<>();
        for (LogEntry entry : entries) {
            if (!entry.getDate().isBefore(from) && !entry.getDate().isAfter(to)) {
                found.add(entry);
            }
        }
        return found;
    }

    //Deletes the entry with this id. Returns true if one was found and removed.
    public boolean deleteEntry(int id) {
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i).getId() == id) {
                entries.remove(i);
                return true;
            }
        }
        return false;
    }

    // ---------- totals ----------

    //Total footprint of all entries.
    public double getTotalFootprintKg() { return getTotalFootprintKg(TrackData.ALL_CATEGORIES); }

    //Total footprint for one category (or all of them).
    public double getTotalFootprintKg(String category) {
        double total = 0;
        for (LogEntry entry : entries) {
            if (inCategory(entry, category)) {
                total += entry.getFootprintKg();   // each child works it out its own way
            }
        }
        return total;
    }

    //total waste
    public double getTotalWasteKg() { return getTotalWasteKg(TrackData.ALL_CATEGORIES); }

    //total waste for one category(or all)
    public double getTotalWasteKg(String category) {
        double total = 0;
        for (LogEntry entry : entries) {
            if (inCategory(entry, category)) {
                total += entry.getWasteKg();       
            }
        }
        return total;
    }

    //Share of acquired items (not discards) that were second-hand or repaired, as a percentage.
    public double getCircularityPercent() { return getCircularityPercent(TrackData.ALL_CATEGORIES); }

    public double getCircularityPercent(String category) {
        int acquired = 0; // items the user got (new or second-hand)
        int circular = 0; // of those, how many were second-hand/repaired
        for (LogEntry entry : entries) {
            if (inCategory(entry, category) && entry.isAcquisition()) {
                acquired++;
                if (entry.isCircular()) {
                    circular++;
                }
            }
        }
        // avoid dividing by zero when nothing has been acquired
        return acquired == 0 ? 0.0 : circular * 100.0 / acquired;
    }

    //True if the entry should be counted: no filter, "all categories", or the same category.
    private boolean inCategory(LogEntry entry, String category) {
        return category == null
                || TrackData.ALL_CATEGORIES.equalsIgnoreCase(category)
                || entry.getCategory().equalsIgnoreCase(category);
    }

    // ---------- file handling ----------

    // Writes every entry to track_entries.txt. Returns false if the write failed. 
    public boolean saveToFile() {
        // try-with-resources closes the file automatically; FileWriter replaces the old contents
        try (PrintWriter out = new PrintWriter(new FileWriter(ENTRY_FILE))) {
            for (LogEntry entry : entries) {
                out.println(entry.toFileString());
            }
            return true;
        } catch (IOException e) {
            System.out.println("Could not save entries: " + e.getMessage());
            return false;
        }
    }

    // Reads track_entries.txt (if it exists). Lines that cannot be read are skipped. 
    public void loadFromFile() {
        entries.clear(); // start from an empty list so nothing is loaded twice
        nextId = 1;
        try (BufferedReader in = new BufferedReader(new FileReader(ENTRY_FILE))) {
            String line;
            while ((line = in.readLine()) != null) { // readLine gives null at the end of the file
                LogEntry entry = parseEntry(line);
                if (entry != null) {
                    addEntry(entry);
                }
            }
        } catch (IOException e) {
            // no file yet on the first run - start with an empty list
        }
    }

    // Turns one file line back into the right kind of entry (or null if it is invalid). 
    private LogEntry parseEntry(String line) {
        try {
            // "\\|" because | has a special meaning in a regex; -1 keeps empty fields at the end
            String[] p = line.split("\\|", -1);
            int id = Integer.parseInt(p[1]);
            double weight = Double.parseDouble(p[4]);
            LocalDate date = LocalDate.parse(p[5]);
            // the first word says which child class to rebuild
            switch (p[0]) {
                case "NEW":
                    return new NewPurchaseEntry(id, p[2], p[3], weight, date, Boolean.parseBoolean(p[6]));
                case "SECONDHAND":
                    return new SecondHandEntry(id, p[2], p[3], weight, date, Boolean.parseBoolean(p[6]));
                case "DISCARDED":
                    return new DiscardedEntry(id, p[2], p[3], weight, date, p[6]);
                default:
                    return null;
            }
        } catch (RuntimeException e) {   // bad number, bad date or missing field
            return null; // skip a damaged line instead of crashing
        }
    }
}
