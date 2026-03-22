

package stockinventoryapp.UI;

import java.awt.event.ItemEvent;
import utils.functions;


public class viewStock extends javax.swing.JPanel {

    functions f=new functions();
    
    public viewStock() {
        initComponents();
        
        
        f.populateJTable(jTable_stock_VWdetails, 
                "vw_sub_stocks", jComboBox_stocklists.getSelectedItem().toString());
        jLabel_selected_stock.setText("Stock Name");
    }

  
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox_stocklists = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel_title = new javax.swing.JLabel();
        jPanel_STKVWDET = new javax.swing.JPanel();
        jLabel_selected_stock = new javax.swing.JLabel();
        jLabel_title_selectStock = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable_stock_VWdetails = new javax.swing.JTable();

        setBackground(new java.awt.Color(102, 102, 102));

        jComboBox_stocklists.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_stocklists.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_stocklists.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Stock", "All", "stock_A", "stock_B", "stock_C" }));
        jComboBox_stocklists.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox_stocklistsItemStateChanged(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));

        jLabel_title.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel_title.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_title.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/eye.png"))); // NOI18N
        jLabel_title.setText("View Stocks");

        jPanel_STKVWDET.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_STKVWDET.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "View Stocks", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(255, 255, 255))); // NOI18N

        jLabel_selected_stock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_selected_stock.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_selected_stock.setText("ABC");

        jLabel_title_selectStock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_title_selectStock.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_title_selectStock.setText("Selected Stock:");

        jTable_stock_VWdetails.setBackground(new java.awt.Color(102, 102, 102));
        jTable_stock_VWdetails.setForeground(new java.awt.Color(255, 255, 255));
        jTable_stock_VWdetails.setModel(new javax.swing.table.DefaultTableModel(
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
        jTable_stock_VWdetails.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable_stock_VWdetailsMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(jTable_stock_VWdetails);

        javax.swing.GroupLayout jPanel_STKVWDETLayout = new javax.swing.GroupLayout(jPanel_STKVWDET);
        jPanel_STKVWDET.setLayout(jPanel_STKVWDETLayout);
        jPanel_STKVWDETLayout.setHorizontalGroup(
            jPanel_STKVWDETLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 735, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_STKVWDETLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel_title_selectStock)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_selected_stock)
                .addGap(282, 282, 282))
        );
        jPanel_STKVWDETLayout.setVerticalGroup(
            jPanel_STKVWDETLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_STKVWDETLayout.createSequentialGroup()
                .addGroup(jPanel_STKVWDETLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel_selected_stock)
                    .addComponent(jLabel_title_selectStock))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel_STKVWDET, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel_title)
                        .addGap(324, 324, 324)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jComboBox_stocklists, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_title)
                            .addComponent(jComboBox_stocklists, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel10)))
                .addGap(47, 47, 47)
                .addComponent(jPanel_STKVWDET, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(125, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox_stocklistsItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox_stocklistsItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            f.populateJTable(jTable_stock_VWdetails, "vw_sub_stocks", jComboBox_stocklists.
                    getSelectedItem().toString());
            
            jLabel_selected_stock.setText(jComboBox_stocklists.getSelectedItem().toString());
            
        }

    }//GEN-LAST:event_jComboBox_stocklistsItemStateChanged

    private void jTable_stock_VWdetailsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_stock_VWdetailsMouseClicked

    }//GEN-LAST:event_jTable_stock_VWdetailsMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> jComboBox_stocklists;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel_selected_stock;
    private javax.swing.JLabel jLabel_title;
    private javax.swing.JLabel jLabel_title_selectStock;
    private javax.swing.JPanel jPanel_STKVWDET;
    private javax.swing.JScrollPane jScrollPane4;
    public javax.swing.JTable jTable_stock_VWdetails;
    // End of variables declaration//GEN-END:variables
}
