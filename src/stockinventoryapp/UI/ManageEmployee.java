package stockinventoryapp.UI;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Blob;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ButtonGroup;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import utils.functions;

public class ManageEmployee extends javax.swing.JPanel {

    functions f = new functions();
    ButtonGroup bg = new ButtonGroup();
    String getImagePath;

    public ManageEmployee() {
        initComponents();

        bg.add(jRadioButton_updated);

        bg.add(jRadioButton_delete);

        jRadioButton_updated.setSelected(true);
        f.operationButton(jButton_operation, "update");

        f.loadDepartment(jComboBox_dept);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPanel_addRecord = new javax.swing.JPanel();
        jLabel_empid = new javax.swing.JLabel();
        jLabel_fname = new javax.swing.JLabel();
        jButton_Save = new javax.swing.JButton();
        jTextField_fname = new javax.swing.JTextField();
        jComboBox_dept = new javax.swing.JComboBox<>();
        jTextField_email = new javax.swing.JTextField();
        jTextField_phone = new javax.swing.JTextField();
        jLabel_dept = new javax.swing.JLabel();
        jLabel_phone = new javax.swing.JLabel();
        jLabel_email = new javax.swing.JLabel();
        jTextField_empID = new javax.swing.JTextField();
        jLabel_lname = new javax.swing.JLabel();
        jTextField_lname = new javax.swing.JTextField();
        jLabel_address = new javax.swing.JLabel();
        jTextField_address = new javax.swing.JTextField();
        jTextField_taz_id = new javax.swing.JTextField();
        jLabel_taz_id = new javax.swing.JLabel();
        jTextField_photo = new javax.swing.JTextField();
        jLabel_photo = new javax.swing.JLabel();
        jLabel_responsibility = new javax.swing.JLabel();
        jTextField_responsibility = new javax.swing.JTextField();
        jTextField_salary = new javax.swing.JTextField();
        jLabel_salary = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jButton_print = new javax.swing.JButton();
        jRadioButton_updated = new javax.swing.JRadioButton();
        jRadioButton_delete = new javax.swing.JRadioButton();
        jButton_operation = new javax.swing.JButton();
        jTextField_srchEmpID = new javax.swing.JTextField();
        jLabel_search = new javax.swing.JLabel();
        jButton_search = new javax.swing.JButton();

        setBackground(new java.awt.Color(102, 102, 102));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/writing.png"))); // NOI18N
        jLabel2.setText("Manage Employees");

        jPanel_addRecord.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_addRecord.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Manage Employees", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(255, 255, 255))); // NOI18N

        jLabel_empid.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_empid.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_empid.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_empid.setText("emp ID");

        jLabel_fname.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_fname.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_fname.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_fname.setText("F Name");

        jButton_Save.setBackground(new java.awt.Color(36, 147, 36));
        jButton_Save.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Save.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Save.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/diskette.png"))); // NOI18N
        jButton_Save.setText("Save");
        jButton_Save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_SaveActionPerformed(evt);
            }
        });

        jTextField_fname.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_fname.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_fnameActionPerformed(evt);
            }
        });

        jComboBox_dept.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_dept.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_dept.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Department" }));

        jTextField_email.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_email.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_emailActionPerformed(evt);
            }
        });
        jTextField_email.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_emailKeyTyped(evt);
            }
        });

        jTextField_phone.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_phone.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_phone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_phoneActionPerformed(evt);
            }
        });

        jLabel_dept.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_dept.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_dept.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_dept.setText("Dept");

        jLabel_phone.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_phone.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_phone.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_phone.setText("Phone");

        jLabel_email.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_email.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_email.setText("Email");

        jTextField_empID.setEditable(false);
        jTextField_empID.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_empID.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_empID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_empIDActionPerformed(evt);
            }
        });
        jTextField_empID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_empIDKeyTyped(evt);
            }
        });

        jLabel_lname.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_lname.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_lname.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_lname.setText("L Name");

        jTextField_lname.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_lname.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_lname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_lnameActionPerformed(evt);
            }
        });

        jLabel_address.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_address.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_address.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_address.setText("Address");

        jTextField_address.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_address.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_address.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_addressActionPerformed(evt);
            }
        });

        jTextField_taz_id.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_taz_id.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_taz_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_taz_idActionPerformed(evt);
            }
        });

        jLabel_taz_id.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_taz_id.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_taz_id.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_taz_id.setText("Taz. ID");

        jTextField_photo.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_photo.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_photo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTextField_photo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextField_photoMouseClicked(evt);
            }
        });
        jTextField_photo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_photoActionPerformed(evt);
            }
        });

        jLabel_photo.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_photo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_photo.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_photo.setText("Photo");

        jLabel_responsibility.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_responsibility.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_responsibility.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_responsibility.setText("Respon.");

        jTextField_responsibility.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_responsibility.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_responsibility.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_responsibilityActionPerformed(evt);
            }
        });

        jTextField_salary.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_salary.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_salary.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_salaryActionPerformed(evt);
            }
        });

        jLabel_salary.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_salary.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_salary.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_salary.setText("Salary");

        javax.swing.GroupLayout jPanel_addRecordLayout = new javax.swing.GroupLayout(jPanel_addRecord);
        jPanel_addRecord.setLayout(jPanel_addRecordLayout);
        jPanel_addRecordLayout.setHorizontalGroup(
            jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_empid)
                    .addComponent(jLabel_fname)
                    .addComponent(jLabel_lname)
                    .addComponent(jLabel_email))
                .addGap(20, 20, 20)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField_email)
                    .addComponent(jTextField_fname)
                    .addComponent(jTextField_empID)
                    .addComponent(jTextField_lname, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE))
                .addGap(22, 22, 22)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_address)
                            .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel_photo)
                                .addComponent(jLabel_taz_id)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jTextField_address)
                                .addComponent(jTextField_taz_id, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jTextField_photo, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_responsibility)
                            .addComponent(jLabel_dept))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField_salary, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jComboBox_dept, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jTextField_responsibility, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 154, Short.MAX_VALUE))))
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addComponent(jLabel_phone)
                        .addGap(30, 30, 30)
                        .addComponent(jTextField_phone, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel_salary)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_addRecordLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton_Save, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jPanel_addRecordLayout.setVerticalGroup(
            jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_empid)
                            .addComponent(jTextField_empID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_fname, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_fname))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_lname, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_lname))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_email, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_email))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_phone)
                            .addComponent(jTextField_phone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_salary)
                            .addComponent(jTextField_salary, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_address)
                            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTextField_responsibility, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_responsibility))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jComboBox_dept, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_dept)))
                            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                                        .addGap(51, 51, 51)
                                        .addComponent(jTextField_taz_id, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                                        .addGap(9, 9, 9)
                                        .addComponent(jTextField_address, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel_taz_id)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTextField_photo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_photo))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                        .addComponent(jButton_Save)
                        .addGap(48, 48, 48))))
        );

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Operations", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(208, 72, 72))); // NOI18N

        jButton_print.setBackground(new java.awt.Color(64, 162, 227));
        jButton_print.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_print.setForeground(new java.awt.Color(255, 255, 255));
        jButton_print.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/printer.png"))); // NOI18N
        jButton_print.setText("Print");
        jButton_print.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_printActionPerformed(evt);
            }
        });

        jRadioButton_updated.setForeground(new java.awt.Color(13, 146, 118));
        jRadioButton_updated.setText("Update");
        jRadioButton_updated.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jRadioButton_updatedMouseClicked(evt);
            }
        });
        jRadioButton_updated.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton_updatedActionPerformed(evt);
            }
        });

        jRadioButton_delete.setForeground(new java.awt.Color(208, 72, 72));
        jRadioButton_delete.setText("Delete");
        jRadioButton_delete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jRadioButton_deleteMouseClicked(evt);
            }
        });
        jRadioButton_delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton_deleteActionPerformed(evt);
            }
        });

        jButton_operation.setBackground(new java.awt.Color(36, 147, 36));
        jButton_operation.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_operation.setForeground(new java.awt.Color(255, 255, 255));
        jButton_operation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_operationActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton_operation, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addComponent(jRadioButton_updated)
                .addGap(66, 66, 66)
                .addComponent(jRadioButton_delete)
                .addGap(52, 52, 52)
                .addComponent(jButton_print, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(109, 109, 109))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton_print, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jRadioButton_delete)
                        .addComponent(jRadioButton_updated))
                    .addComponent(jButton_operation, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jTextField_srchEmpID.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTextField_srchEmpID.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_srchEmpID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_srchEmpIDActionPerformed(evt);
            }
        });
        jTextField_srchEmpID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_srchEmpIDKeyTyped(evt);
            }
        });

        jLabel_search.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_search.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_search.setText("Search Employee ID");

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(101, 101, 101)
                        .addComponent(jLabel_search)
                        .addGap(18, 18, 18)
                        .addComponent(jTextField_srchEmpID, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton_search, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel_addRecord, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField_srchEmpID, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel_search)
                    .addComponent(jButton_search))
                .addGap(18, 18, 18)
                .addComponent(jPanel_addRecord, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_SaveActionPerformed

        if (
                jTextField_fname.equals("")
                || jTextField_lname.equals("")||
                jTextField_email.equals("") ||
                jTextField_phone.equals("") ||
                jTextField_photo.equals("") ||
                jTextField_responsibility.equals("") ||
                jTextField_salary.equals("") ||
                jTextField_taz_id.equals("") ||
                jComboBox_dept.getSelectedItem().equals("Select Department")
                ) {
            JOptionPane.showMessageDialog(null, "Please fill the required fields!");
        }else{

        try {
            InputStream inSt = new FileInputStream(new File(getImagePath));

            f.addNewEmployee(
                    jTextField_fname.getText(),
                    jTextField_lname.getText(),
                    jTextField_email.getText(),
                    jTextField_phone.getText(),
                    jTextField_address.getText(),
                    jTextField_taz_id.getText(),
                    Double.parseDouble(jTextField_salary.getText()),
                    inSt,
                    jTextField_responsibility.getText(),
                    jComboBox_dept.getSelectedItem().toString()
            );
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ManageEmployee.class.getName()).log(Level.SEVERE, null, ex);
        }

        }
    }//GEN-LAST:event_jButton_SaveActionPerformed

    private void jTextField_fnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_fnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_fnameActionPerformed

    private void jTextField_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_emailActionPerformed

    private void jTextField_emailKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_emailKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_emailKeyTyped

    private void jTextField_phoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_phoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_phoneActionPerformed

    private void jButton_printActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_printActionPerformed

    }//GEN-LAST:event_jButton_printActionPerformed

    private void jRadioButton_updatedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jRadioButton_updatedMouseClicked
        f.operationButton(jButton_operation, "update");

    }//GEN-LAST:event_jRadioButton_updatedMouseClicked

    private void jRadioButton_updatedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton_updatedActionPerformed

    }//GEN-LAST:event_jRadioButton_updatedActionPerformed

    private void jRadioButton_deleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jRadioButton_deleteMouseClicked
        f.operationButton(jButton_operation, "delete");
    }//GEN-LAST:event_jRadioButton_deleteMouseClicked

    private void jRadioButton_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton_deleteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton_deleteActionPerformed

    private void jButton_operationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_operationActionPerformed

    }//GEN-LAST:event_jButton_operationActionPerformed

    private void jTextField_srchEmpIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_srchEmpIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_srchEmpIDActionPerformed

    private void jTextField_srchEmpIDKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_srchEmpIDKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_srchEmpIDKeyTyped

    private void jButton_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_searchActionPerformed
        if (jTextField_srchEmpID.equals("")) {
            JOptionPane.showMessageDialog(null, "Please enter search keyword!");
        }
    }//GEN-LAST:event_jButton_searchActionPerformed

    private void jTextField_empIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_empIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_empIDActionPerformed

    private void jTextField_empIDKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_empIDKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_empIDKeyTyped

    private void jTextField_lnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_lnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_lnameActionPerformed

    private void jTextField_addressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_addressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_addressActionPerformed

    private void jTextField_taz_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_taz_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_taz_idActionPerformed

    private void jTextField_photoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_photoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_photoActionPerformed

    private void jTextField_responsibilityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_responsibilityActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_responsibilityActionPerformed

    private void jTextField_photoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField_photoMouseClicked
        JFileChooser filechooser = new JFileChooser();

        filechooser.setCurrentDirectory(new File(System.getProperty("user.home")));

        int result = filechooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = filechooser.getSelectedFile();
            String path = selectedFile.getAbsolutePath();

            BufferedImage chosen_picture = null;
            getImagePath = path;
            jTextField_photo.setText(getImagePath);
            try {
                chosen_picture = ImageIO.read(selectedFile);

            } catch (IOException ex) {
                Logger.getLogger(ManageEmployee.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else if (result == JFileChooser.CANCEL_OPTION) {

            return;

        }    }//GEN-LAST:event_jTextField_photoMouseClicked

    private void jTextField_salaryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_salaryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_salaryActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Save;
    private javax.swing.JButton jButton_operation;
    private javax.swing.JButton jButton_print;
    private javax.swing.JButton jButton_search;
    private javax.swing.JComboBox<String> jComboBox_dept;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel_address;
    private javax.swing.JLabel jLabel_dept;
    private javax.swing.JLabel jLabel_email;
    private javax.swing.JLabel jLabel_empid;
    private javax.swing.JLabel jLabel_fname;
    private javax.swing.JLabel jLabel_lname;
    private javax.swing.JLabel jLabel_phone;
    private javax.swing.JLabel jLabel_photo;
    private javax.swing.JLabel jLabel_responsibility;
    private javax.swing.JLabel jLabel_salary;
    private javax.swing.JLabel jLabel_search;
    private javax.swing.JLabel jLabel_taz_id;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel_addRecord;
    private javax.swing.JRadioButton jRadioButton_delete;
    private javax.swing.JRadioButton jRadioButton_updated;
    private javax.swing.JTextField jTextField_address;
    private javax.swing.JTextField jTextField_email;
    private javax.swing.JTextField jTextField_empID;
    private javax.swing.JTextField jTextField_fname;
    private javax.swing.JTextField jTextField_lname;
    private javax.swing.JTextField jTextField_phone;
    private javax.swing.JTextField jTextField_photo;
    private javax.swing.JTextField jTextField_responsibility;
    private javax.swing.JTextField jTextField_salary;
    private javax.swing.JTextField jTextField_srchEmpID;
    private javax.swing.JTextField jTextField_taz_id;
    // End of variables declaration//GEN-END:variables
}
