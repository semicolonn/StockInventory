
package stockinventoryapp.UI;

import javax.swing.JOptionPane;
import utils.functions;

public class employee extends javax.swing.JPanel {


    functions f=new functions();
    
    public employee() {
        initComponents();
        
        f.populateJTable_emp(jTable_employee, "vw_emp_details");
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPanel_employee_table = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_employee = new javax.swing.JTable();
        jButton_search = new javax.swing.JButton();
        jTextField_searchEmpID = new javax.swing.JTextField();
        jLabel_search = new javax.swing.JLabel();

        setBackground(new java.awt.Color(102, 102, 102));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/writing.png"))); // NOI18N
        jLabel2.setText("Employee Details");

        jPanel_employee_table.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_employee_table.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Employee Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(255, 255, 255))); // NOI18N

        jTable_employee.setBackground(new java.awt.Color(102, 102, 102));
        jTable_employee.setForeground(new java.awt.Color(255, 255, 255));
        jTable_employee.setModel(new javax.swing.table.DefaultTableModel(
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
        jTable_employee.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable_employeeMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable_employee);

        javax.swing.GroupLayout jPanel_employee_tableLayout = new javax.swing.GroupLayout(jPanel_employee_table);
        jPanel_employee_table.setLayout(jPanel_employee_tableLayout);
        jPanel_employee_tableLayout.setHorizontalGroup(
            jPanel_employee_tableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_employee_tableLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 726, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel_employee_tableLayout.setVerticalGroup(
            jPanel_employee_tableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_employee_tableLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jButton_search.setBackground(new java.awt.Color(64, 162, 227));
        jButton_search.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_search.setForeground(new java.awt.Color(255, 255, 255));
        jButton_search.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/loupe.png"))); // NOI18N
        jButton_search.setText("Search");
        jButton_search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_searchActionPerformed(evt);
            }
        });

        jTextField_searchEmpID.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_searchEmpID.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_searchEmpID.setText("NOT WORKING");
        jTextField_searchEmpID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_searchEmpIDActionPerformed(evt);
            }
        });
        jTextField_searchEmpID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_searchEmpIDKeyTyped(evt);
            }
        });

        jLabel_search.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_search.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_search.setText("Search Employee ID");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel_search)
                        .addGap(18, 18, 18)
                        .addComponent(jTextField_searchEmpID, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton_search, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel_employee_table, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextField_searchEmpID, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel_search)
                        .addComponent(jButton_search))
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addComponent(jPanel_employee_table, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(67, 67, 67))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTable_employeeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_employeeMouseClicked


    }//GEN-LAST:event_jTable_employeeMouseClicked

    private void jButton_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_searchActionPerformed
                    int getID=Integer.parseInt(jTextField_searchEmpID.getText());

        if (getID>=0) {
            
            f.populateJTable(jTable_employee, "vw_emp_details",
                    getID);
        }else{
            JOptionPane.showMessageDialog(null, "Please enter employee ID!");
        }
    }//GEN-LAST:event_jButton_searchActionPerformed

    private void jTextField_searchEmpIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_searchEmpIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_searchEmpIDActionPerformed

    private void jTextField_searchEmpIDKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_searchEmpIDKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_searchEmpIDKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_search;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel_search;
    private javax.swing.JPanel jPanel_employee_table;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JTable jTable_employee;
    private javax.swing.JTextField jTextField_searchEmpID;
    // End of variables declaration//GEN-END:variables
}
