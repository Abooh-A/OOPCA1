/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package goal12.ActJulieta;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Julieta Marina Sorrentino
 */
public class GoSustainableGUI extends javax.swing.JPanel {
    
    //Info Ideas for Display:
    //(String activity, String description, String placeType)
    private ArrayList<Idea> infoIdeas = new ArrayList<>();
    
    private void loadIdeas(){
        infoIdeas.add(new Idea("Grab a coffee", "Bring your own reusable cup.\nMany cafés give a discount or extra loyalty stamps when you do, and you save a disposable cup every time."));
        infoIdeas.add(new Idea("Get water on the go", "Carry a reusable bottle and refill it at a public water point instead of buying bottled water.\nIt's free and saves plastic.", "water_refill"));
        infoIdeas.add(new Idea("Buy food / groceries","Shop at a refill store: bring your own containers and buy only the amount you need.\nLess packaging and less food waste.","shop_refill"));
        infoIdeas.add(new Idea("Read a book", "Borrow it from your local library, or buy it second-hand.\nBooks get read many times instead of once."));
        infoIdeas.add(new Idea("Buy clothes","Look in second-hand and charity shops first.\nYou give clothes a longer life, and the money supports a good cause.", "oxfam_shops"));
    }
    
    //User Information will be stored in;
    public User userInfo;
    
    //For Searches:
    private ArrayList<Place> resultSearch = new ArrayList<>();
    private ArrayList<String> typesP = new ArrayList<>();
    private ArrayList<Place> resultSearchGral = new ArrayList<>();

    /**
     * Creates new form GoSustainableGUI
     */
    public GoSustainableGUI() {
        initComponents();
        setSize(750,700);
       

        //clear the fields
        
        //Coffee panel hide
        coffeePanel.setVisible(false);
        
        //Adding IDEAS
        loadIdeas();
        ideasCB.addItem("");
        for(Idea i: infoIdeas){
            ideasCB.addItem(i.getActivity());
        }
        
        //fields:
        errorMsgCoffeeLBL.setText("");
        locationMsgLBL.setText("");
        
        userDistrictSearchBTN.setVisible(false);
        
    }
    
    
    //SETTER To get the User Information
    public void setUserInfo(User userInfo){
        this.userInfo = userInfo;
        //System.out.println(this.userInfo.getName());
    }
    
    //users options:
    public void userFunctAvailable(){
        if(!userInfo.getDistrict().equals("0")){
            userDistrictSearchBTN.setVisible(true);
            
            userDistrictSearchBTN.setText(userInfo.getDistrict());
        }
    
    }
    
    public void userFunctUnavailable(){
        userDistrictSearchBTN.setVisible(false);
    }
    
    
    //Clean fields:
    private void cleanFields(){
        
        DefaultTableModel model = (DefaultTableModel) placesDisplayTBL.getModel();
        model.setRowCount(0);
        
        generalInfoTA.setText("");
    
    }
    
    
    //Display Result in the table
    private void displayResultPlaces(ArrayList<Place> result){

        DefaultTableModel model = (DefaultTableModel) placesDisplayTBL.getModel();
        model.setRowCount(0);
        
        //(String name, String address, String placeType, String district, String info, String link)
        for(Place p: result){
            model.addRow(new Object[]{ p.getName(), p.getAddress(), p.getPlaceType(), p.getDistrict(), p.getInfo(), p.getLink() });
        }
        
        if(result.isEmpty()){ // change this
            System.out.println("No results founddd");
        }
        
    }
    
    private void displaySearchPlaces(){
        locationMsgLBL.setText("");
        resultSearch = PlaceList.getInstance().searchPlaces(typesP);
        
        if(resultSearch.isEmpty()){ // change this
            locationMsgLBL.setText("No match found");
        }else{
            displayResultPlaces(resultSearch);
        }
        
    }
    
    private void displayGralSearch(){
        locationMsgLBL.setText("");
        resultSearchGral = PlaceList.getInstance().searchGralInfo(typesP);
  
        if(resultSearchGral.isEmpty()){ // change this
            locationMsgLBL.setText("No information found");
            
        }else{
            generalInfoTA.setText(resultSearchGral.get(0).getGralInfo());
        }
        
    }
    
    
    private void displaySearchWDistrict(String district){
        locationMsgLBL.setText("");
        resultSearch = PlaceList.getInstance().searchPlaces(typesP, district);
        
        if(resultSearch.isEmpty()){ // change this
            locationMsgLBL.setText("No results for the district");
        }else{
            displayResultPlaces(resultSearch);
        }

    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        subtitleSustainableLBL = new javax.swing.JLabel();
        ideaLBL = new javax.swing.JLabel();
        subtitleSustainable = new javax.swing.JLabel();
        coffeePanel = new javax.swing.JPanel();
        stampsRB = new javax.swing.JRadioButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        resultSavingsTA = new javax.swing.JTextArea();
        discountRB = new javax.swing.JRadioButton();
        avgPriceLBL = new javax.swing.JLabel();
        calculateSavingBTN = new javax.swing.JButton();
        coffeesPerWeekTF = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        resultSavingsTA1 = new javax.swing.JTextArea();
        coffeesPerWeekLBL = new javax.swing.JLabel();
        avgPriceTF = new javax.swing.JTextField();
        errorMsgCoffeeLBL = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        planAndLocationPanel = new javax.swing.JPanel();
        ideasCB = new javax.swing.JComboBox<>();
        descriptionSection = new javax.swing.JScrollPane();
        descriptionIdeaTA = new javax.swing.JTextArea();
        informationArea = new javax.swing.JScrollPane();
        generalInfoTA = new javax.swing.JTextArea();
        locationsPanel = new javax.swing.JPanel();
        tablePlacesArea = new javax.swing.JScrollPane();
        placesDisplayTBL = new javax.swing.JTable();
        placesLBL = new javax.swing.JLabel();
        userDistrictSearchBTN = new javax.swing.JButton();
        allLocationBTN = new javax.swing.JButton();
        tablePlacesArea1 = new javax.swing.JScrollPane();
        placesDisplayTBL1 = new javax.swing.JTable();
        locationMsgLBL = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(799, 556));

        subtitleSustainableLBL.setFont(new java.awt.Font("Helvetica Neue", 1, 21)); // NOI18N
        subtitleSustainableLBL.setForeground(new java.awt.Color(162, 126, 234));
        subtitleSustainableLBL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        subtitleSustainableLBL.setText("GO SUSTAINABLE!");

        ideaLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        ideaLBL.setText("Choose a plan");
        ideaLBL.setRequestFocusEnabled(false);

        subtitleSustainable.setFont(new java.awt.Font("Helvetica Neue", 0, 12)); // NOI18N
        subtitleSustainable.setForeground(new java.awt.Color(102, 102, 102));
        subtitleSustainable.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        subtitleSustainable.setText("Check the small changes you can make to transform your plan to sustainable friendly");

        buttonGroup1.add(stampsRB);
        stampsRB.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        stampsRB.setText("Stamps for a Free Coffee");
        stampsRB.addActionListener(this::stampsRBActionPerformed);

        resultSavingsTA.setBackground(new java.awt.Color(242, 242, 242));
        resultSavingsTA.setColumns(20);
        resultSavingsTA.setLineWrap(true);
        resultSavingsTA.setRows(5);
        resultSavingsTA.setWrapStyleWord(true);
        resultSavingsTA.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        resultSavingsTA.setOpaque(false);
        jScrollPane1.setViewportView(resultSavingsTA);

        buttonGroup1.add(discountRB);
        discountRB.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        discountRB.setText("Discount on each Coffee");
        discountRB.addActionListener(this::discountRBActionPerformed);

        avgPriceLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        avgPriceLBL.setText("Average Price per coffee");

        calculateSavingBTN.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        calculateSavingBTN.setText("Calculate Weekly Savings");
        calculateSavingBTN.addActionListener(this::calculateSavingBTNActionPerformed);

        coffeesPerWeekTF.addActionListener(this::coffeesPerWeekTFActionPerformed);

        resultSavingsTA1.setBackground(new java.awt.Color(242, 242, 242));
        resultSavingsTA1.setColumns(20);
        resultSavingsTA1.setLineWrap(true);
        resultSavingsTA1.setRows(5);
        resultSavingsTA1.setWrapStyleWord(true);
        resultSavingsTA1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        resultSavingsTA1.setOpaque(false);
        jScrollPane2.setViewportView(resultSavingsTA1);

        coffeesPerWeekLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        coffeesPerWeekLBL.setLabelFor(coffeesPerWeekTF);
        coffeesPerWeekLBL.setText("Coffees for week");

        errorMsgCoffeeLBL.setFont(new java.awt.Font("Helvetica Neue", 2, 12)); // NOI18N
        errorMsgCoffeeLBL.setForeground(new java.awt.Color(204, 0, 0));
        errorMsgCoffeeLBL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        errorMsgCoffeeLBL.setText("warning");

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        javax.swing.GroupLayout coffeePanelLayout = new javax.swing.GroupLayout(coffeePanel);
        coffeePanel.setLayout(coffeePanelLayout);
        coffeePanelLayout.setHorizontalGroup(
            coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, coffeePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(calculateSavingBTN, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 242, Short.MAX_VALUE)
                    .addGroup(coffeePanelLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(coffeePanelLayout.createSequentialGroup()
                                .addComponent(discountRB, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(39, 39, 39))
                            .addGroup(coffeePanelLayout.createSequentialGroup()
                                .addComponent(stampsRB, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(36, 36, 36))
                            .addGroup(coffeePanelLayout.createSequentialGroup()
                                .addGroup(coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(avgPriceLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(coffeePanelLayout.createSequentialGroup()
                                        .addComponent(coffeesPerWeekLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(36, 36, 36)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(coffeesPerWeekTF)
                                    .addComponent(avgPriceTF)))))
                    .addComponent(errorMsgCoffeeLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        coffeePanelLayout.setVerticalGroup(
            coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(coffeePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(coffeePanelLayout.createSequentialGroup()
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 403, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(coffeePanelLayout.createSequentialGroup()
                        .addGroup(coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(coffeesPerWeekTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(coffeesPerWeekLBL))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(coffeePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(avgPriceLBL)
                            .addComponent(avgPriceTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19)
                        .addComponent(stampsRB)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(discountRB)
                        .addGap(10, 10, 10)
                        .addComponent(errorMsgCoffeeLBL)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(calculateSavingBTN)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1)
                        .addGap(18, 18, 18))))
        );

        ideasCB.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        ideasCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
        ideasCB.setRequestFocusEnabled(false);
        ideasCB.addActionListener(this::ideasCBActionPerformed);

        descriptionSection.setBorder(null);

        descriptionIdeaTA.setBackground(new java.awt.Color(242, 242, 242));
        descriptionIdeaTA.setColumns(20);
        descriptionIdeaTA.setFont(new java.awt.Font("Helvetica Neue", 2, 13)); // NOI18N
        descriptionIdeaTA.setLineWrap(true);
        descriptionIdeaTA.setRows(3);
        descriptionIdeaTA.setToolTipText("");
        descriptionIdeaTA.setWrapStyleWord(true);
        descriptionIdeaTA.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        descriptionIdeaTA.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        descriptionIdeaTA.setHighlighter(null);
        descriptionIdeaTA.setPreferredSize(null);
        descriptionIdeaTA.setRequestFocusEnabled(false);
        descriptionIdeaTA.setVerifyInputWhenFocusTarget(false);
        descriptionSection.setViewportView(descriptionIdeaTA);
        descriptionIdeaTA.getAccessibleContext().setAccessibleParent(this);

        javax.swing.GroupLayout planAndLocationPanelLayout = new javax.swing.GroupLayout(planAndLocationPanel);
        planAndLocationPanel.setLayout(planAndLocationPanelLayout);
        planAndLocationPanelLayout.setHorizontalGroup(
            planAndLocationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(planAndLocationPanelLayout.createSequentialGroup()
                .addComponent(ideasCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(planAndLocationPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(descriptionSection, javax.swing.GroupLayout.PREFERRED_SIZE, 483, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
        );
        planAndLocationPanelLayout.setVerticalGroup(
            planAndLocationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(planAndLocationPanelLayout.createSequentialGroup()
                .addComponent(ideasCB, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(descriptionSection)
                .addGap(12, 12, 12))
        );

        generalInfoTA.setEditable(false);
        generalInfoTA.setColumns(20);
        generalInfoTA.setLineWrap(true);
        generalInfoTA.setRows(5);
        generalInfoTA.setWrapStyleWord(true);
        informationArea.setViewportView(generalInfoTA);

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

        placesLBL.setFont(new java.awt.Font("Helvetica Neue", 0, 16)); // NOI18N
        placesLBL.setText("Locations");

        userDistrictSearchBTN.setText("UserD");
        userDistrictSearchBTN.addActionListener(this::userDistrictSearchBTNActionPerformed);

        allLocationBTN.setText("ALL");
        allLocationBTN.addActionListener(this::allLocationBTNActionPerformed);

        placesDisplayTBL1.setModel(new javax.swing.table.DefaultTableModel(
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
        tablePlacesArea1.setViewportView(placesDisplayTBL1);

        locationMsgLBL.setFont(new java.awt.Font("Helvetica Neue", 2, 13)); // NOI18N
        locationMsgLBL.setForeground(new java.awt.Color(102, 0, 153));
        locationMsgLBL.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        locationMsgLBL.setText("Location Msg");

        javax.swing.GroupLayout locationsPanelLayout = new javax.swing.GroupLayout(locationsPanel);
        locationsPanel.setLayout(locationsPanelLayout);
        locationsPanelLayout.setHorizontalGroup(
            locationsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(locationsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(locationsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tablePlacesArea, javax.swing.GroupLayout.DEFAULT_SIZE, 488, Short.MAX_VALUE)
                    .addGroup(locationsPanelLayout.createSequentialGroup()
                        .addComponent(placesLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(userDistrictSearchBTN)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(allLocationBTN, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(locationsPanelLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(locationMsgLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        locationsPanelLayout.setVerticalGroup(
            locationsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(locationsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(locationsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(placesLBL)
                    .addComponent(allLocationBTN)
                    .addComponent(userDistrictSearchBTN))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(locationMsgLBL, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tablePlacesArea, javax.swing.GroupLayout.DEFAULT_SIZE, 165, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(subtitleSustainable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(subtitleSustainableLBL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ideaLBL))
                    .addComponent(coffeePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(locationsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(informationArea, javax.swing.GroupLayout.PREFERRED_SIZE, 478, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(planAndLocationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(subtitleSustainableLBL)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(subtitleSustainable)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(ideaLBL)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(coffeePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(planAndLocationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(informationArea, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(locationsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void coffeesPerWeekTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_coffeesPerWeekTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_coffeesPerWeekTFActionPerformed

    private void calculateSavingBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculateSavingBTNActionPerformed
        // TODO add your handling code here:
        
        //clean fields first
        resultSavingsTA.setText("");
        errorMsgCoffeeLBL.setText("");
        
        //declare msg 
        String[] msg = new String[4];
        
        if ( !(coffeesPerWeekTF.getText()).isEmpty() && !(avgPriceTF.getText()).isEmpty() ){
            
            //add checks for int and double
            
            int timesPerWeek = Integer.parseInt(coffeesPerWeekTF.getText());
            double avgPrice = Double.parseDouble(avgPriceTF.getText());
            
            if(stampsRB.isSelected()){ // (times, avg)
         
                CoffeeStamp tempCoffeeS = new CoffeeStamp(timesPerWeek, avgPrice);
                tempCoffeeS.calculateSavings();
                
                msg = tempCoffeeS.displayDetails();       
            }// end CoffeeStamps option
            
            
            if(discountRB.isSelected()){ // (times, avg)
                CoffeeDiscount tempCoffeeD = new CoffeeDiscount(timesPerWeek, avgPrice);
                tempCoffeeD.calculateSavings();
                
                msg = tempCoffeeD.displayDetails();

            }// end CoffeeDiscount option
            
            
            //printing results
            for(int i = 0; i < msg.length; i++){
                resultSavingsTA.append(msg[i]);
                resultSavingsTA.append("\n");
            }
        
        }else{
            errorMsgCoffeeLBL.setText("You need to fill the fields and choose an option");
        }
        
        
    }//GEN-LAST:event_calculateSavingBTNActionPerformed

    private void ideasCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ideasCBActionPerformed
        // TODO add your handling code here:
        
        int opt = ideasCB.getSelectedIndex();
        
        resultSearch = new ArrayList<>();
        resultSearchGral = new ArrayList<>();
        
        typesP = new ArrayList<>();
        cleanFields();
        
        //Show description of the ideas. 
        //-1 because the infoIdeas starts in index0, but the dropdown menu has a empty field in the index 0
        if(opt!=0){
            descriptionIdeaTA.setText(infoIdeas.get(opt-1).getDescription());
            
        }else{
            descriptionIdeaTA.setText("");
        }    
        
        switch(opt){
            case 1: //COFFEE (1) depending: only link or bakehouse
                coffeePanel.setVisible(true);
                
                locationsPanel.setVisible(false);
                informationArea.setVisible(false);

                break;
            case 2: //WATER (2) water_refill
                typesP.add("water_refill");
                break;
            case 3: //FOOD (3) shop_refill
                typesP.add("shop_refill");
                break;
            case 4: //BOOK (4) library and bookshop_crawl 
                typesP.add("library");
                typesP.add("bookshop_crawl");
                break;
            case 5: //CLOTHES (5) oxfam_shop
                typesP.add("oxfam_shop");   
                break;
            
            default:
                break;
        }
        
        if(opt!=1){ // hidden pannels 
            coffeePanel.setVisible(false);
            locationsPanel.setVisible(true);
            informationArea.setVisible(true);
        }
        
        if(opt>1){
            displaySearchPlaces();
            displayGralSearch();
        }

        
        
    }//GEN-LAST:event_ideasCBActionPerformed

    private void stampsRBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stampsRBActionPerformed
        // TODO add your handling code here:
        //Show Link for caffe nero
        typesP = new ArrayList<>();
        
        informationArea.setVisible(true);
        locationsPanel.setVisible(false);
        typesP.add("caffe_nero");
        
        displayGralSearch();
    }//GEN-LAST:event_stampsRBActionPerformed

    private void discountRBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_discountRBActionPerformed
        // TODO add your handling code here:
        typesP = new ArrayList<>();
        informationArea.setVisible(false);
        locationsPanel.setVisible(true);
        
        typesP.add("bakehouse");
        displaySearchPlaces();
    }//GEN-LAST:event_discountRBActionPerformed

    private void userDistrictSearchBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userDistrictSearchBTNActionPerformed
        // TODO add your handling code here:
        resultSearch = new ArrayList<>();
        displaySearchWDistrict(userInfo.getDistrict());        
    }//GEN-LAST:event_userDistrictSearchBTNActionPerformed

    private void allLocationBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_allLocationBTNActionPerformed
        // TODO add your handling code here:
        
        resultSearch = new ArrayList<>();     

        displaySearchPlaces();
    }//GEN-LAST:event_allLocationBTNActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton allLocationBTN;
    private javax.swing.JLabel avgPriceLBL;
    private javax.swing.JTextField avgPriceTF;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton calculateSavingBTN;
    private javax.swing.JPanel coffeePanel;
    private javax.swing.JLabel coffeesPerWeekLBL;
    private javax.swing.JTextField coffeesPerWeekTF;
    private javax.swing.JTextArea descriptionIdeaTA;
    private javax.swing.JScrollPane descriptionSection;
    private javax.swing.JRadioButton discountRB;
    private javax.swing.JLabel errorMsgCoffeeLBL;
    private javax.swing.JTextArea generalInfoTA;
    private javax.swing.JLabel ideaLBL;
    private javax.swing.JComboBox<String> ideasCB;
    private javax.swing.JScrollPane informationArea;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel locationMsgLBL;
    private javax.swing.JPanel locationsPanel;
    private javax.swing.JTable placesDisplayTBL;
    private javax.swing.JTable placesDisplayTBL1;
    private javax.swing.JLabel placesLBL;
    private javax.swing.JPanel planAndLocationPanel;
    private javax.swing.JTextArea resultSavingsTA;
    private javax.swing.JTextArea resultSavingsTA1;
    private javax.swing.JRadioButton stampsRB;
    private javax.swing.JLabel subtitleSustainable;
    private javax.swing.JLabel subtitleSustainableLBL;
    private javax.swing.JScrollPane tablePlacesArea;
    private javax.swing.JScrollPane tablePlacesArea1;
    private javax.swing.JButton userDistrictSearchBTN;
    // End of variables declaration//GEN-END:variables
}
