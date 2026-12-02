/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package goal12.ActJulieta;

import java.awt.Component;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Julieta Marina Sorrentino
 */
public class RecyclingGUI extends javax.swing.JPanel {
    
    //List for WASTE TYPES:
    private String[] wasteTypes = { "", "Glass", "Clothes", "Batteries", "Electronics", "DRS Bottles & Cans" };
    
    //User Information will be stored in;
    public User userInfo;
    
    //For searching and then Add
    ArrayList<Place> resultSearch; 
    ArrayList<String> typesP;
    ArrayList<Place> resultSearchGral;
    
    //For store results and then save:
    Deposit drsResults = new Deposit();
    
    //Preparing User Recycle List display:
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private SpinnerNumberModel spinnerL = new SpinnerNumberModel(0, 0, 100, 1);
    private SpinnerNumberModel spinnerO = new SpinnerNumberModel(0, 0, 100, 1);
    
    /**
     * Creates new form RecyclingGUI
     */
    public RecyclingGUI() {
        initComponents();
        setSize(750,700);
        
        //Panels that need to be hidden:
        drsPanel.setVisible(false);
        searchPlacesPanel.setVisible(false);
        generalInfoPanel.setVisible(false);
        loadPanel.setVisible(false);
        
        //clear the fields
        tableMsgLBL.setText("");
        listMsgLBL.setText("");

        //Adding WASTE TYPES
        for(int i = 0; i < wasteTypes.length; i++){
            typeWasteCB.addItem(wasteTypes[i]);
        }
        

        qLessSP.setModel(spinnerL);
        qOverSP.setModel(spinnerO);
           
    }
    
    //--------------METHODS------------------
    
    //CLEAN FIELD:
    public void cleanFields(){

        generalInfoLBL.setText("");
        generalInfoTA.setText("");      
        listMsgLBL.setText("");
        tableMsgLBL.setText("");
        
        qLessSP.setValue(0);
        qOverSP.setValue(0);
        resultLessHalfLitreLBL.setText("");
        resultOverHalfLitreLBL.setText("");
        
        
        typeWasteCB.setSelectedIndex(0);    
        
        DefaultTableModel modelTBL = (DefaultTableModel) placesDisplayTBL.getModel();
        modelTBL.setRowCount(0);
        
    }
    
    //--------------------------------
    //SETTER To get the User Information
    public void setUserInfo(User userInfo){
        this.userInfo = userInfo;
        //System.out.println(this.userInfo.getName());
    }
   
    //Make List available: -- Depending if the user is registered or not, after getting info from ActMainGUI
    public void listAvailable(){        
        LocalDate dateList = LocalDate.now();
        String nameList = userInfo.getName();
        
        for (Component c : listDisplayPanel.getComponents()) {
            c.setEnabled(true);
        }
        addBTN.setEnabled(true);
        userDistrictSearchBTN.setEnabled(true);
        
        registerMsgLBL.setText("");
        listTitleTF.setText(nameList + "_" + dateList);
        
        deleteBTN.setEnabled(false);
    }
    
    public void listUnavailable(){
        for (Component c : listDisplayPanel.getComponents()) {
            c.setEnabled(false);
        }
        registerMsgLBL.setText("To create your Recycling List, please register");
        addBTN.setEnabled(false);
        userDistrictSearchBTN.setEnabled(false);
        listModel = new DefaultListModel<>();
       
        displayListLST.setModel(listModel);
        listTitleTF.setText("My List");
    }
    
    //Display Result User Recycle List:
    private void displayUserRecycleList(ArrayList<Recycle> listRecycle) {
        listModel.clear();

        for (Recycle r : listRecycle) {
            listModel.addElement("<html><div style='width:250px'>" + r.displayDetails().replace("\n", "<br>") +  "<br> \n-------- </div></html>");
        }
    }
    
    //--------------------------------
    
    //Display Result in the table
    private void displayResultPlaces(ArrayList<Place> result){
        tableMsgLBL.setText("");

        DefaultTableModel model = (DefaultTableModel) placesDisplayTBL.getModel();
        model.setRowCount(0);
        
        //(String name, String address, String placeType, String district, String info, String link)
        for(Place p: result){
            model.addRow(new Object[]{ p.getName(), p.getAddress(), p.getPlaceType(), p.getDistrict(), p.getInfo(), p.getLink() });
        }
        
        if(result.isEmpty()){ // change this
            tableMsgLBL.setText("No results found");
        }
        
    }
    
    //Display Result in Search:
    //from switch
    private void displaySearchPlaces(ArrayList<String> typesP){
        
        if(userInfo != null){
                    
            if(!userInfo.getDistrict().equals("0")){
                searchPlacesPanel.setVisible(true);
                generalInfoPanel.setVisible(false);

                resultSearch = PlaceList.getInstance().searchPlaces(typesP, userInfo.getDistrict());
                displayResultPlaces(resultSearch);
                
                userDistrictSearchBTN.setEnabled(true);
                
            }else{
                //General Info
                //add the info somewhere and show it here.
                searchPlacesPanel.setVisible(false);
                generalInfoPanel.setVisible(true);
                
                resultSearchGral = PlaceList.getInstance().searchGralInfo(typesP);
                generalInfoTA.setText(resultSearchGral.get(0).getGralInfo());
                generalInfoLBL.setText(resultSearchGral.get(0).getName());
            }

        }else{
            searchPlacesPanel.setVisible(true);

            resultSearch = PlaceList.getInstance().searchPlaces(typesP);
            displayResultPlaces(resultSearch);
                  
            generalInfoPanel.setVisible(true);
            resultSearchGral = PlaceList.getInstance().searchGralInfo(typesP);
            generalInfoTA.setText(resultSearchGral.get(0).getGralInfo());
            generalInfoLBL.setText(resultSearchGral.get(0).getName());
        }

    }
    
    //from buttons filters:
    private void displayPlacesByDistrictNType(ArrayList<String> typesP){
        resultSearch = PlaceList.getInstance().searchPlaces(typesP, userInfo.getDistrict());
        displayResultPlaces(resultSearch);
    }
    
    private void displayPlacesByType(ArrayList<String> typesP){
        resultSearch = PlaceList.getInstance().searchPlaces(typesP);
        displayResultPlaces(resultSearch);
    }
    
    private void filterByDistrict(ArrayList<String> typesP, String district){
        resultSearch = PlaceList.getInstance().searchPlaces(typesP, district);
        displayResultPlaces(resultSearch);
    } //add field for this
   
    //--------------------------------
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        generalInfoTA1 = new javax.swing.JTextArea();
        subtitleRecyclingLBL = new javax.swing.JLabel();
        drsPanel = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        resultOverHalfLitreLBL = new javax.swing.JLabel();
        qLessSP = new javax.swing.JSpinner();
        qOverLBL = new javax.swing.JLabel();
        qLessLBL = new javax.swing.JLabel();
        calculateDepositBTN = new javax.swing.JButton();
        qOverSP = new javax.swing.JSpinner();
        resultLessHalfLitreLBL = new javax.swing.JLabel();
        searchPlacesPanel = new javax.swing.JPanel();
        jSeparator2 = new javax.swing.JSeparator();
        selectPlaceLBL = new javax.swing.JLabel();
        tablePlacesArea = new javax.swing.JScrollPane();
        placesDisplayTBL = new javax.swing.JTable();
        allDistrictSearchBTN = new javax.swing.JButton();
        userDistrictSearchBTN = new javax.swing.JButton();
        tableMsgLBL = new javax.swing.JLabel();
        listDisplayPanel = new javax.swing.JPanel();
        listTitleTF = new javax.swing.JTextField();
        searchTF = new javax.swing.JTextField();
        searchBTN = new javax.swing.JButton();
        allBTN = new javax.swing.JButton();
        displayArea = new javax.swing.JScrollPane();
        displayListLST = new javax.swing.JList<>();
        deleteBTN = new javax.swing.JButton();
        saveListBTN = new javax.swing.JButton();
        downloadFileBTN = new javax.swing.JButton();
        listMsgLBL = new javax.swing.JLabel();
        loadBTN = new javax.swing.JButton();
        loadPanel = new javax.swing.JPanel();
        nameLoadFileLBL = new javax.swing.JLabel();
        confirmLoadBTN = new javax.swing.JButton();
        nameLoadFileTF = new javax.swing.JTextField();
        generalInfoPanel = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        generalInfoTA = new javax.swing.JTextArea();
        generalInfoLBL = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        addBTN = new javax.swing.JButton();
        typeWastePanel = new javax.swing.JPanel();
        typeWasteCB = new javax.swing.JComboBox<>();
        wasteTypeLBL = new javax.swing.JLabel();
        rTitleLBL = new javax.swing.JLabel();
        cleanBTN = new javax.swing.JButton();
        registerMsgLBL = new javax.swing.JLabel();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        generalInfoTA1.setEditable(false);
        generalInfoTA1.setColumns(20);
        generalInfoTA1.setLineWrap(true);
        generalInfoTA1.setRows(5);
        generalInfoTA1.setText("Body with information");
        generalInfoTA1.setWrapStyleWord(true);
        generalInfoTA1.setBorder(null);
        jScrollPane3.setViewportView(generalInfoTA1);

        subtitleRecyclingLBL.setFont(new java.awt.Font("Helvetica Neue", 1, 21)); // NOI18N
        subtitleRecyclingLBL.setForeground(new java.awt.Color(162, 126, 234));
        subtitleRecyclingLBL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        subtitleRecyclingLBL.setText("RECYCLING TODO");

        resultOverHalfLitreLBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        resultOverHalfLitreLBL.setText("= *Result Deposit*");

        qOverLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        qOverLBL.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        qOverLBL.setText("Over 500ml");

        qLessLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        qLessLBL.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        qLessLBL.setText("150-500ml");
        qLessLBL.setToolTipText("");

        calculateDepositBTN.setText("Calculate");
        calculateDepositBTN.addActionListener(this::calculateDepositBTNActionPerformed);

        resultLessHalfLitreLBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        resultLessHalfLitreLBL.setText("= *Result Deposit*");

        javax.swing.GroupLayout drsPanelLayout = new javax.swing.GroupLayout(drsPanel);
        drsPanel.setLayout(drsPanelLayout);
        drsPanelLayout.setHorizontalGroup(
            drsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(drsPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(drsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(qOverLBL, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE)
                    .addComponent(qLessLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(drsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(qLessSP)
                    .addComponent(qOverSP, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(drsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(resultLessHalfLitreLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(resultOverHalfLitreLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(calculateDepositBTN)
                .addGap(46, 46, 46))
            .addGroup(drsPanelLayout.createSequentialGroup()
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 461, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        drsPanelLayout.setVerticalGroup(
            drsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, drsPanelLayout.createSequentialGroup()
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(drsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(drsPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(drsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(qLessSP, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(resultLessHalfLitreLBL)
                            .addComponent(qLessLBL))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(drsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(qOverSP, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(qOverLBL)
                            .addComponent(resultOverHalfLitreLBL)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, drsPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                        .addComponent(calculateDepositBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(13, 13, 13)))
                .addContainerGap())
        );

        selectPlaceLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 16)); // NOI18N
        selectPlaceLBL.setText("Select Place:");

        placesDisplayTBL.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Address", "Type", "District", "Info", "Link"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablePlacesArea.setViewportView(placesDisplayTBL);

        allDistrictSearchBTN.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        allDistrictSearchBTN.setText("All Districts");
        allDistrictSearchBTN.addActionListener(this::allDistrictSearchBTNActionPerformed);

        userDistrictSearchBTN.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        userDistrictSearchBTN.setText("Your District");
        userDistrictSearchBTN.addActionListener(this::userDistrictSearchBTNActionPerformed);

        tableMsgLBL.setFont(new java.awt.Font("Helvetica Neue", 2, 13)); // NOI18N
        tableMsgLBL.setForeground(new java.awt.Color(102, 0, 153));
        tableMsgLBL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tableMsgLBL.setText("Table Msg");

        javax.swing.GroupLayout searchPlacesPanelLayout = new javax.swing.GroupLayout(searchPlacesPanel);
        searchPlacesPanel.setLayout(searchPlacesPanelLayout);
        searchPlacesPanelLayout.setHorizontalGroup(
            searchPlacesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator2)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, searchPlacesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(searchPlacesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(tableMsgLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, searchPlacesPanelLayout.createSequentialGroup()
                        .addComponent(selectPlaceLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(userDistrictSearchBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(allDistrictSearchBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(tablePlacesArea, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        searchPlacesPanelLayout.setVerticalGroup(
            searchPlacesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchPlacesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(searchPlacesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(selectPlaceLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(allDistrictSearchBTN)
                    .addComponent(userDistrictSearchBTN))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tableMsgLBL)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tablePlacesArea, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        listTitleTF.setBackground(new java.awt.Color(242, 242, 242));
        listTitleTF.setText("MyList");
        listTitleTF.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        listTitleTF.addActionListener(this::listTitleTFActionPerformed);

        searchTF.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        searchBTN.setText("Search");
        searchBTN.addActionListener(this::searchBTNActionPerformed);

        allBTN.setText("All");
        allBTN.addActionListener(this::allBTNActionPerformed);

        displayListLST.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        displayListLST.setToolTipText("");
        displayListLST.setValueIsAdjusting(true);
        displayArea.setViewportView(displayListLST);

        deleteBTN.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        deleteBTN.setText("Delete");
        deleteBTN.addActionListener(this::deleteBTNActionPerformed);

        saveListBTN.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        saveListBTN.setText("Save List");
        saveListBTN.addActionListener(this::saveListBTNActionPerformed);

        downloadFileBTN.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        downloadFileBTN.setText("Download txt File");
        downloadFileBTN.addActionListener(this::downloadFileBTNActionPerformed);

        listMsgLBL.setFont(new java.awt.Font("Helvetica Neue", 2, 13)); // NOI18N
        listMsgLBL.setForeground(new java.awt.Color(102, 0, 153));
        listMsgLBL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        listMsgLBL.setText("List msg");

        loadBTN.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        loadBTN.setText("Load a List");
        loadBTN.addActionListener(this::loadBTNActionPerformed);

        nameLoadFileLBL.setText("Name of the File (.dat)");

        confirmLoadBTN.setText("CONFIRM");
        confirmLoadBTN.addActionListener(this::confirmLoadBTNActionPerformed);

        javax.swing.GroupLayout loadPanelLayout = new javax.swing.GroupLayout(loadPanel);
        loadPanel.setLayout(loadPanelLayout);
        loadPanelLayout.setHorizontalGroup(
            loadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loadPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(loadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(loadPanelLayout.createSequentialGroup()
                        .addComponent(nameLoadFileTF)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, loadPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(nameLoadFileLBL)
                        .addGap(50, 50, 50))
                    .addGroup(loadPanelLayout.createSequentialGroup()
                        .addComponent(confirmLoadBTN)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        loadPanelLayout.setVerticalGroup(
            loadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loadPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nameLoadFileLBL)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nameLoadFileTF, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(confirmLoadBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout listDisplayPanelLayout = new javax.swing.GroupLayout(listDisplayPanel);
        listDisplayPanel.setLayout(listDisplayPanelLayout);
        listDisplayPanelLayout.setHorizontalGroup(
            listDisplayPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listDisplayPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(listDisplayPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(listDisplayPanelLayout.createSequentialGroup()
                        .addGroup(listDisplayPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, listDisplayPanelLayout.createSequentialGroup()
                                .addComponent(deleteBTN, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(84, 84, 84)
                                .addComponent(saveListBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(displayArea, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(listDisplayPanelLayout.createSequentialGroup()
                                .addComponent(searchTF, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(searchBTN)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(allBTN, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(listTitleTF))
                        .addGap(1, 1, 1))
                    .addGroup(listDisplayPanelLayout.createSequentialGroup()
                        .addComponent(listMsgLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(19, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, listDisplayPanelLayout.createSequentialGroup()
                        .addComponent(loadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(listDisplayPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(downloadFileBTN, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE)
                            .addComponent(loadBTN, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
        );
        listDisplayPanelLayout.setVerticalGroup(
            listDisplayPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listDisplayPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(listTitleTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(listDisplayPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(searchBTN)
                    .addComponent(allBTN)
                    .addComponent(searchTF, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(listMsgLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(displayArea, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(listDisplayPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(deleteBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(saveListBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(listDisplayPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(listDisplayPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(downloadFileBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(loadBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, listDisplayPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                        .addComponent(loadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14))))
        );

        generalInfoTA.setEditable(false);
        generalInfoTA.setColumns(20);
        generalInfoTA.setLineWrap(true);
        generalInfoTA.setRows(5);
        generalInfoTA.setText("Body with information");
        generalInfoTA.setWrapStyleWord(true);
        generalInfoTA.setBorder(null);
        jScrollPane2.setViewportView(generalInfoTA);

        generalInfoLBL.setFont(new java.awt.Font("Helvetica Neue", 2, 14)); // NOI18N
        generalInfoLBL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        generalInfoLBL.setText("Waste Type Info Title");

        javax.swing.GroupLayout generalInfoPanelLayout = new javax.swing.GroupLayout(generalInfoPanel);
        generalInfoPanel.setLayout(generalInfoPanelLayout);
        generalInfoPanelLayout.setHorizontalGroup(
            generalInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(generalInfoPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(generalInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 479, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(generalInfoPanelLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(generalInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(generalInfoLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 404, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 404, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        generalInfoPanelLayout.setVerticalGroup(
            generalInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(generalInfoPanelLayout.createSequentialGroup()
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(generalInfoLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        addBTN.setText("ADD to your LIST");
        addBTN.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        addBTN.addActionListener(this::addBTNActionPerformed);

        typeWasteCB.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        typeWasteCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
        typeWasteCB.addActionListener(this::typeWasteCBActionPerformed);

        wasteTypeLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 16)); // NOI18N
        wasteTypeLBL.setText("Type of Waste");

        rTitleLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 16)); // NOI18N
        rTitleLBL.setText("Add items to your Recycling list:");

        cleanBTN.setText("Clean Item");
        cleanBTN.addActionListener(this::cleanBTNActionPerformed);

        javax.swing.GroupLayout typeWastePanelLayout = new javax.swing.GroupLayout(typeWastePanel);
        typeWastePanel.setLayout(typeWastePanelLayout);
        typeWastePanelLayout.setHorizontalGroup(
            typeWastePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(typeWastePanelLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(typeWastePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(typeWastePanelLayout.createSequentialGroup()
                        .addComponent(rTitleLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cleanBTN))
                    .addGroup(typeWastePanelLayout.createSequentialGroup()
                        .addComponent(wasteTypeLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(typeWasteCB, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        typeWastePanelLayout.setVerticalGroup(
            typeWastePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(typeWastePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(typeWastePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(rTitleLBL)
                    .addComponent(cleanBTN))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(typeWastePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(wasteTypeLBL)
                    .addComponent(typeWasteCB, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE))
                .addContainerGap())
        );

        registerMsgLBL.setFont(new java.awt.Font("Helvetica Neue", 2, 13)); // NOI18N
        registerMsgLBL.setForeground(new java.awt.Color(102, 0, 153));
        registerMsgLBL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        registerMsgLBL.setText("List msg");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(subtitleRecyclingLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(typeWastePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchPlacesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(drsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(generalInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 426, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(listDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(registerMsgLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
            .addGroup(layout.createSequentialGroup()
                .addGap(114, 114, 114)
                .addComponent(addBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(subtitleRecyclingLBL)
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(registerMsgLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(listDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(typeWastePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(drsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(generalInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(searchPlacesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(addBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void downloadFileBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_downloadFileBTNActionPerformed
        // TODO add your handling code here:

        if(!userInfo.getListRecycle().isEmpty()) {
            //userInfo.saveListTxt(listTitleTF.getText());
            
            listMsgLBL.setText(userInfo.saveListTxt(listTitleTF.getText()));
        }else{
            listMsgLBL.setText("Your list is empty.");
        }
    }//GEN-LAST:event_downloadFileBTNActionPerformed

    private void typeWasteCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_typeWasteCBActionPerformed
        // TODO add your handling code here:
        resultSearch = new ArrayList<>();
        typesP = new ArrayList<>();
        
        int opt = typeWasteCB.getSelectedIndex();
        
        
        if(opt!=5){ // hidden pannels 
            drsPanel.setVisible(false);
        }
        
        //Depending on the waste type choosen:
        switch(opt){
            case 1: //GLASS (1)
                typesP.add("glass");
                displaySearchPlaces(typesP);

                break;
                
            case 2: //CLOTHES (2) oxfam_shop and oxfam_bank
                typesP.add("oxfam_bank");
                typesP.add("oxfam_shop");
                displaySearchPlaces(typesP);

                break;
                
            case 3, 4: //BATTERIES && ELECTRONICS (3) electronics
                typesP.add("electronics");
                displaySearchPlaces(typesP);
                
                break;
                
            case 5: //DRS BOTTLES/CANS (4)
                drsPanel.setVisible(true);
                searchPlacesPanel.setVisible(false);
                
                typesP.add("DRS");
                generalInfoPanel.setVisible(true);
                resultSearchGral = PlaceList.getInstance().searchGralInfo(typesP);
                generalInfoTA.setText(resultSearchGral.get(0).getGralInfo());
                generalInfoLBL.setText(resultSearchGral.get(0).getName());
                          
                break;
            
            default:
                break;
        }
               

        
    }//GEN-LAST:event_typeWasteCBActionPerformed

    private void deleteBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBTNActionPerformed
        // TODO add your handling code here:
        
        int delIndex = displayListLST.getSelectedIndex();
        
        userInfo.deleteRecycleItem(delIndex);
        
        listMsgLBL.setText("Your Item has been deleted");
        
        displayUserRecycleList(userInfo.getListRecycle());
        
        if(userInfo.getListRecycle().isEmpty()){
            deleteBTN.setEnabled(false);
        }
        
    }//GEN-LAST:event_deleteBTNActionPerformed

    private void calculateDepositBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculateDepositBTNActionPerformed
        // TODO add your handling code here:

        //resultLessHalfLitreLBL.setText("");
        //resultOverHalfLitreLBL.setText("");
        
        int qLess;
        int qOver;

        qLess = (Integer) qLessSP.getValue();
        qOver = (Integer) qOverSP.getValue();

        Deposit tempDep = new Deposit(qLess, qOver);
        tempDep.calculateSavings();

        resultLessHalfLitreLBL.setText("= €" + String.valueOf(tempDep.getDepositLess()) );
        resultOverHalfLitreLBL.setText("= €" + String.valueOf(tempDep.getDepositOver()) );
        
        drsResults = tempDep;

    }//GEN-LAST:event_calculateDepositBTNActionPerformed

    private void addBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBTNActionPerformed
        // TODO add your handling code here:
        
        if( (typeWasteCB.getSelectedIndex() > 0) && ( ((placesDisplayTBL.getSelectedRow()>-1) || userInfo.getDistrict().equals("0")) || typeWasteCB.getSelectedIndex()==5)){

            Recycle tempR = new Recycle();

            if(typeWasteCB.getSelectedIndex()==5){   
                if(!qLessSP.getValue().equals(0) || !qOverSP.getValue().equals(0)){
                    tempR = (Deposit) drsResults;
                }else{
                    listMsgLBL.setText("Add bottles/cans first and press 'Calculate' ");
                    return;
                }
            }

            tempR.setWasteType(typeWasteCB.getItemAt(typeWasteCB.getSelectedIndex()));

            if(searchPlacesPanel.isVisible()){
                int rowNum = placesDisplayTBL.getSelectedRow();
                tempR.setPlace(resultSearch.get(rowNum));
            }else{
                tempR.setPlace(resultSearchGral.get(0));        
            }

            userInfo.addRecycleItem(tempR);
            listMsgLBL.setText("Added");

            //confirmation

            //update the display:
            displayUserRecycleList(userInfo.getListRecycle());
            deleteBTN.setEnabled(true);
            cleanFields();

        }else{
            listMsgLBL.setText("Select a Waste Type and choose/complete the info");
        }
             
    }//GEN-LAST:event_addBTNActionPerformed

    private void listTitleTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listTitleTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_listTitleTFActionPerformed

    private void saveListBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveListBTNActionPerformed
        // TODO add your handling code here:
        
        if(!userInfo.getListRecycle().isEmpty()) {
            //userInfo.saveListDat(listTitleTF.getText());
            
            listMsgLBL.setText(userInfo.saveListDat(listTitleTF.getText()));
        }else{
            listMsgLBL.setText("Your list is empty. Cannot be saved");
        }
        
    }//GEN-LAST:event_saveListBTNActionPerformed

    private void userDistrictSearchBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userDistrictSearchBTNActionPerformed
        // TODO add your handling code here:
        displayPlacesByDistrictNType(typesP);
        
    }//GEN-LAST:event_userDistrictSearchBTNActionPerformed

    private void allDistrictSearchBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_allDistrictSearchBTNActionPerformed
        // TODO add your handling code here:
        displayPlacesByType(typesP);
    }//GEN-LAST:event_allDistrictSearchBTNActionPerformed

    private void cleanBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cleanBTNActionPerformed
        // TODO add your handling code here:
        cleanFields();
    }//GEN-LAST:event_cleanBTNActionPerformed

    private void searchBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBTNActionPerformed
        // TODO add your handling code here:
        ArrayList<Recycle> searchR = userInfo.searchByWasteType(searchTF.getText().trim());
        
        if(!searchR.isEmpty()){
            displayUserRecycleList(searchR);
        }else{
            listMsgLBL.setText("No results");
        }
        
    }//GEN-LAST:event_searchBTNActionPerformed

    private void allBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_allBTNActionPerformed
        // TODO add your handling code here:
        displayUserRecycleList(userInfo.getListRecycle());     
    }//GEN-LAST:event_allBTNActionPerformed

    private void loadBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loadBTNActionPerformed
        // TODO add your handling code here:
        loadPanel.setVisible(true);
        
    }//GEN-LAST:event_loadBTNActionPerformed

    private void confirmLoadBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmLoadBTNActionPerformed
        // TODO add your handling code here:
        String nameList = nameLoadFileTF.getText();
      
        listMsgLBL.setText(userInfo.loadList(nameList));
        
        displayUserRecycleList(userInfo.getListRecycle());
        if(!userInfo.getListRecycle().isEmpty()){
            listTitleTF.setText(nameList);
        }
        loadPanel.setVisible(false);
    }//GEN-LAST:event_confirmLoadBTNActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBTN;
    private javax.swing.JButton allBTN;
    private javax.swing.JButton allDistrictSearchBTN;
    private javax.swing.JButton calculateDepositBTN;
    private javax.swing.JButton cleanBTN;
    private javax.swing.JButton confirmLoadBTN;
    private javax.swing.JButton deleteBTN;
    private javax.swing.JScrollPane displayArea;
    private javax.swing.JList<String> displayListLST;
    private javax.swing.JButton downloadFileBTN;
    private javax.swing.JPanel drsPanel;
    private javax.swing.JLabel generalInfoLBL;
    private javax.swing.JPanel generalInfoPanel;
    private javax.swing.JTextArea generalInfoTA;
    private javax.swing.JTextArea generalInfoTA1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel listDisplayPanel;
    private javax.swing.JLabel listMsgLBL;
    private javax.swing.JTextField listTitleTF;
    private javax.swing.JButton loadBTN;
    private javax.swing.JPanel loadPanel;
    private javax.swing.JLabel nameLoadFileLBL;
    private javax.swing.JTextField nameLoadFileTF;
    private javax.swing.JTable placesDisplayTBL;
    private javax.swing.JLabel qLessLBL;
    private javax.swing.JSpinner qLessSP;
    private javax.swing.JLabel qOverLBL;
    private javax.swing.JSpinner qOverSP;
    private javax.swing.JLabel rTitleLBL;
    private javax.swing.JLabel registerMsgLBL;
    private javax.swing.JLabel resultLessHalfLitreLBL;
    private javax.swing.JLabel resultOverHalfLitreLBL;
    private javax.swing.JButton saveListBTN;
    private javax.swing.JButton searchBTN;
    private javax.swing.JPanel searchPlacesPanel;
    private javax.swing.JTextField searchTF;
    private javax.swing.JLabel selectPlaceLBL;
    private javax.swing.JLabel subtitleRecyclingLBL;
    private javax.swing.JLabel tableMsgLBL;
    private javax.swing.JScrollPane tablePlacesArea;
    private javax.swing.JComboBox<String> typeWasteCB;
    private javax.swing.JPanel typeWastePanel;
    private javax.swing.JButton userDistrictSearchBTN;
    private javax.swing.JLabel wasteTypeLBL;
    // End of variables declaration//GEN-END:variables
}
