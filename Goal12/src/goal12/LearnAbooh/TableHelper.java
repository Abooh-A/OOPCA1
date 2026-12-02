/**
 *
 * @author Obaapanin Abooh Agyekum
 */
package goal12.LearnAbooh;

import java.util.ArrayList;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TableHelper {

    public static void fillTable(JTable table, ArrayList<Displayable> items) {
        //code snippet based on: https://ateraimemo.com/en/Swing/ClearTable.html
        DefaultTableModel model = (DefaultTableModel) table.getModel(); //casting table to DefaultTableModel type

        model.setRowCount(0); //Clear out table 

        for (Displayable item : items) {//for-each loop repopulating the table
            model.addRow(item.toTableRow()); //calling my toTableRow() method
        }
    }
}
