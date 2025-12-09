/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.kittens.gui;

import com.kittens.entity.*;
import com.kittens.gui.UserConnector.UserRole;
import static com.kittens.gui.UserConnector.UserRole.DIRECTOR;
import static com.kittens.gui.UserConnector.UserRole.SELLER;
import static com.kittens.gui.UserConnector.UserRole.WAREHOUSE_WORKER;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.List;
import java.util.Vector;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author 10160@stud.pgt.su
 */
public class administrator extends javax.swing.JFrame {
    
    private EntityManager em;
    /**
     * Creates new form administrator
     */
    public administrator() {
        initComponents();
        Spaceport m = new Spaceport();
        m.Session();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.kittens_spaceport_jar_1.0-SNAPSHOTPU");
        this.em = emf.createEntityManager();
        this.setTitle("Администратор");
        this.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/logo.png")));
        createUser();
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow >= 0 && selectedRow < jTable1.getRowCount()) {
                    fillFormFromTable(selectedRow);
                }
            }
        });
    }
    
    private void fillFormFromTable(int row) {
        clearForm();

        try {
            //Данные из таблицы
            surnameField.setText(String.valueOf(jTable1.getValueAt(row, 0)));
            nameField.setText(String.valueOf(jTable1.getValueAt(row, 1)));
            patronymicField.setText(String.valueOf(jTable1.getValueAt(row, 2)));
            loginField.setText(String.valueOf(jTable1.getValueAt(row, 3)));
            passwordField.setText(String.valueOf(jTable1.getValueAt(row, 4)));

            //Уууу, телефон, мой любимый
            String rawPhone = String.valueOf(jTable1.getValueAt(row, 5));
            if (rawPhone != null && rawPhone.length() == 10 && rawPhone.matches("\\d{10}")) {
                phoneField.setText("+7(" + rawPhone.substring(0, 3) + ")" 
                        + rawPhone.substring(3, 6) + "-" 
                        + rawPhone.substring(6, 8) + "-" 
                        + rawPhone.substring(8, 10));
            } else {
                phoneField.setText("");
            }

            String passport = String.valueOf(jTable1.getValueAt(row, 6));
            if (passport != null && passport.length() >= 10) {
                passportField.setText(passport.substring(0, 4) + " " + passport.substring(4, 10));
            }

            String snils = String.valueOf(jTable1.getValueAt(row, 8));
            if (snils != null && snils.length() >= 11) {
                snilsField.setText(snils.substring(0, 3) + "-" 
                        + snils.substring(3, 6) + "-" 
                        + snils.substring(6, 9) + " " 
                        + snils.substring(9, 11));
            }

            birthField.setText(String.valueOf(jTable1.getValueAt(row, 7)));

            //Должность хоть без проблем работает
            String role = String.valueOf(jTable1.getValueAt(row, 9));
            jobBox.setSelectedItem(role);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ошибка заполнения формы: " + e.getMessage());
        }
    }
    
    private void clearForm() {
        surnameField.setText("");
        nameField.setText("");
        patronymicField.setText("");
        loginField.setText("");
        passwordField.setText("");
        phoneField.setText("");
        birthField.setText("");
        passportField.setText("");
        snilsField.setText("");
        jobBox.setSelectedIndex(0);
    }
    
    public void createUser (){
        Spaceport m = new Spaceport();
        m.Session();
        Vector <String> tableHeaders = new Vector<>();
        tableHeaders.add("Фамилия");
        tableHeaders.add("Имя");
        tableHeaders.add("Отчество");
        tableHeaders.add("Логин");
        tableHeaders.add("Пароль");
        tableHeaders.add("Телефон");
        tableHeaders.add("Паспорт");
        tableHeaders.add("Дата рождения");
        tableHeaders.add("СНИЛС");
        tableHeaders.add("Должность");
        Vector tableData = new Vector ();
        List<Users> allUsers = em.createNamedQuery("Users.findAll", Users.class).getResultList();
        String roleStr;
        UserConnector connector = new UserConnector(em);
        for (Users user : allUsers) {
            UserRole role = connector.getUserRole(user.getUserId());
            roleStr = switch (role) {
                case DIRECTOR -> "Директор";
                case SELLER -> "Продавец";
                case WAREHOUSE_WORKER -> "Кладовщик";
                default -> "Не назначен";
            };
            Vector <Object> oneRow = new Vector <Object>();
            oneRow.add(user.getSurname());
            oneRow.add(user.getName());
            oneRow.add(user.getPatronymic());
            oneRow.add(user.getLogin());
            oneRow.add(user.getPassword());
            oneRow.add(user.getPhoneNumber());
            oneRow.add(user.getPassportData());
            oneRow.add(dformat.format(user.getDateOfBirth()));
            oneRow.add(user.getSnils());
            oneRow.add(roleStr);
            tableData.add(oneRow);
        }
        jTable1.setModel(new DefaultTableModel(tableData,tableHeaders));
    }
    DateFormat dformat = new java.text.SimpleDateFormat("yyyy-MM-dd");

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
        addButton = new javax.swing.JButton();
        editButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        surnameField = new javax.swing.JTextField();
        nameField = new javax.swing.JTextField();
        patronymicField = new javax.swing.JTextField();
        phoneField = new javax.swing.JFormattedTextField();
        birthField = new javax.swing.JFormattedTextField();
        jobBox = new javax.swing.JComboBox<>();
        passportField = new javax.swing.JFormattedTextField();
        snilsField = new javax.swing.JFormattedTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        loginField = new javax.swing.JTextField();
        passwordField = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Администратор");

        jPanel1.setBackground(new java.awt.Color(102, 102, 255));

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

        addButton.setBackground(new java.awt.Color(255, 255, 0));
        addButton.setText("Добавить пользователя");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });

        editButton.setBackground(new java.awt.Color(255, 255, 0));
        editButton.setText("Изменить пользователя");
        editButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editButtonActionPerformed(evt);
            }
        });

        deleteButton.setBackground(new java.awt.Color(255, 255, 0));
        deleteButton.setText("Удалить пользователя");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 255, 0));

        try {
            phoneField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("+7(###)###-##-##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        try {
            birthField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("####-##-##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        birthField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                birthFieldActionPerformed(evt);
            }
        });

        jobBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Директор", "Продавец", "Кладовщик" }));

        try {
            passportField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("#### ######")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        passportField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passportFieldActionPerformed(evt);
            }
        });

        try {
            snilsField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("###-###-### ##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        snilsField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                snilsFieldActionPerformed(evt);
            }
        });

        jLabel1.setText("Фамилия");

        jLabel2.setText("Имя");

        jLabel3.setText("Отчество");

        jLabel4.setText("Телефон");

        jLabel5.setText("Дата рождения");

        jLabel6.setText("Паспорт");

        jLabel7.setText("СНИЛС");

        jLabel8.setText("Должность");

        jLabel10.setText("Логин");

        jLabel11.setText("Пароль");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(41, 41, 41))
                    .addComponent(jLabel10)
                    .addComponent(jLabel11)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(69, 69, 69)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(loginField, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(surnameField, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
                        .addComponent(nameField)
                        .addComponent(patronymicField))
                    .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(phoneField, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(birthField, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(passportField, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(snilsField, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jobBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(surnameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(patronymicField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(loginField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(phoneField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(birthField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(passportField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(snilsField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jobBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        jButton4.setBackground(new java.awt.Color(255, 255, 0));
        jButton4.setText("Завершить сеанс");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 984, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(addButton)
                        .addGap(18, 18, 18)
                        .addComponent(editButton)
                        .addGap(18, 18, 18)
                        .addComponent(deleteButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton4)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addButton)
                    .addComponent(editButton)
                    .addComponent(deleteButton)
                    .addComponent(jButton4))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void birthFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_birthFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_birthFieldActionPerformed

    private void passportFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passportFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passportFieldActionPerformed

    private void snilsFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_snilsFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_snilsFieldActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        this.dispose();
        new Login().setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed
        try {
            Users user = new Users();
            user.setSurname(surnameField.getText().trim());
            user.setName(nameField.getText().trim());
            user.setPatronymic(patronymicField.getText().trim());
            user.setLogin(loginField.getText().trim());
            user.setPassword(passwordField.getText().trim());
            user.setPhoneNumber(phoneField.getText().trim());
            String passport = passportField.getText().trim().replace(" ", "");
            user.setPassportData(passport);
            String snils = snilsField.getText().trim().replace(" ", "").replace("-", "");
            user.setSnils(snils);
            
            String cleanPhone = phoneField.getText().replaceAll("[^0-9]", ""); //Молодец, насрал конечно телефоном, надо бы оптимизировать
            if (!cleanPhone.isEmpty() && cleanPhone.length() > 10) {
                if (cleanPhone.charAt(0) == '7' || cleanPhone.charAt(0) == '8') {
                    cleanPhone = cleanPhone.substring(1);
                }
            }
            if (cleanPhone.length() > 10) {
                cleanPhone = cleanPhone.substring(cleanPhone.length() - 10);
            }
            user.setPhoneNumber(cleanPhone);
            
            try { //ну хоть дата нормально получилась
                user.setDateOfBirth(dformat.parse(birthField.getText().trim()));
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(this, "Неверный формат даты рождения (ГГГГ-ММ-ДД)");
                return;
            }
            String selectedJob = (String) jobBox.getSelectedItem();
            UserRole role = switch (selectedJob) {
                case "Директор" -> UserRole.DIRECTOR;
                case "Продавец" -> UserRole.SELLER;
                case "Кладовщик" -> UserRole.WAREHOUSE_WORKER;
                default -> throw new IllegalStateException("Неизвестная роль");
            };

            EntityTransaction tx = em.getTransaction();
            tx.begin();

            em.persist(user);
            em.flush();

            switch (role) {
                case DIRECTOR -> {
                    Directors dir = new Directors();
                    dir.setUserId(user);
                    em.persist(dir);
                }
                case SELLER -> {
                    Sellers seller = new Sellers();
                    seller.setUserId(user);
                    em.persist(seller);
                }
                case WAREHOUSE_WORKER -> {
                    WarehouseWorkers worker = new WarehouseWorkers();
                    worker.setUserId(user);
                    em.persist(worker);
                }
            }

            tx.commit();
            JOptionPane.showMessageDialog(this, "Пользователь успешно добавлен!");
            clearForm();
            createUser();

        } catch (HeadlessException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка добавления: " + ex.getMessage());
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        }
    }//GEN-LAST:event_addButtonActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1 || selectedRow >= jTable1.getRowCount()) {
            JOptionPane.showMessageDialog(this, "Выберите пользователя");
            return;
        }

        String login = (String) jTable1.getValueAt(selectedRow, 3);
        List<Users> users = em.createNamedQuery("Users.findByLogin", Users.class)
                              .setParameter("login", login)
                              .getResultList();
        if (users.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Пользователь не найден");
            return;
        }
        Users user = users.get(0);
        Integer userId = user.getUserId();

        try {
            user.setSurname(surnameField.getText().trim());
            user.setName(nameField.getText().trim());
            user.setPatronymic(patronymicField.getText().trim());
            user.setLogin(loginField.getText().trim());
            user.setPassword(passwordField.getText().trim());
            String passport = passportField.getText().trim().replace(" ", "");
            user.setPassportData(passport);
            String snils = snilsField.getText().trim().replace(" ", "").replace("-", "");
            user.setSnils(snils);
            
            String cleanPhone = phoneField.getText().replaceAll("[^0-9]", "");
            if (!cleanPhone.isEmpty() && cleanPhone.length() > 10) {
                if (cleanPhone.charAt(0) == '7' || cleanPhone.charAt(0) == '8') {
                    cleanPhone = cleanPhone.substring(1);
                }
            }
            if (cleanPhone.length() > 10) {
                cleanPhone = cleanPhone.substring(cleanPhone.length() - 10);
            }
            user.setPhoneNumber(cleanPhone);
            
            user.setDateOfBirth(dformat.parse(birthField.getText().trim()));

            EntityTransaction tx = em.getTransaction();
            tx.begin();
            
            UserRole role = new UserConnector(em).getUserRole(userId);//Я реально решил просто скопировать код из удаления, а потом добавления? Матерь Божья...
            switch (role) {
                case DIRECTOR -> {
                    List<Directors> dirs = em.createNamedQuery("Directors.findByUserId", Directors.class)
                                             .setParameter("userId", userId)
                                             .getResultList();
                    for (Directors d : dirs) em.remove(d);
                }
                case SELLER -> {
                    List<Sellers> sellers = em.createNamedQuery("Sellers.findByUserId", Sellers.class)
                                              .setParameter("userId", userId)
                                              .getResultList();
                    for (Sellers s : sellers) em.remove(s);
                }
                case WAREHOUSE_WORKER -> {
                    List<WarehouseWorkers> workers = em.createNamedQuery("WarehouseWorkers.findByUserId", WarehouseWorkers.class)
                                                       .setParameter("userId", userId)
                                                       .getResultList();
                    for (WarehouseWorkers w : workers) em.remove(w);
                }
            }
            
            String selectedJob = (String) jobBox.getSelectedItem();
            
            role = switch (selectedJob) {
                case "Директор" -> UserRole.DIRECTOR;
                case "Продавец" -> UserRole.SELLER;
                case "Кладовщик" -> UserRole.WAREHOUSE_WORKER;
                default -> throw new IllegalStateException("Неизвестная роль");
            };
            
            switch (role) {
                case DIRECTOR -> {
                    Directors dir = new Directors();
                    dir.setUserId(user);
                    em.persist(dir);
                }
                case SELLER -> {
                    Sellers seller = new Sellers();
                    seller.setUserId(user);
                    em.persist(seller);
                }
                case WAREHOUSE_WORKER -> {
                    WarehouseWorkers worker = new WarehouseWorkers();
                    worker.setUserId(user);
                    em.persist(worker);
                }
            }
            
            em.merge(user);
            tx.commit();

            JOptionPane.showMessageDialog(this, "Данные обновлены");
            clearForm();
            createUser();

        } catch (HeadlessException | ParseException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage());
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        }
    }//GEN-LAST:event_editButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1 || selectedRow >= jTable1.getRowCount()) {
            JOptionPane.showMessageDialog(this, "Выберите пользователя для удаления");
            return;
        }
        
        String login = (String) jTable1.getValueAt(selectedRow, 3);
        List<Users> users = em.createNamedQuery("Users.findByLogin", Users.class)
                              .setParameter("login", login)
                              .getResultList();
        if (users.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Пользователь не найден");
            return;
        }
        Users user = users.get(0);
        Integer userId = user.getUserId();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Удалить пользователя " + user.getSurname() + "?", "Подтверждение", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            UserRole role = new UserConnector(em).getUserRole(userId);
            EntityTransaction tx = em.getTransaction();
            tx.begin();

            //Сначала удалить запись из подкласса, чтобы проблем не было
            switch (role) {
                case DIRECTOR -> {
                    List<Directors> dirs = em.createNamedQuery("Directors.findByUserId", Directors.class)
                                             .setParameter("userId", userId) // ← передаём объект Users!
                                             .getResultList();
                    for (Directors d : dirs) em.remove(d);
                }
                case SELLER -> {
                    List<Sellers> sellers = em.createNamedQuery("Sellers.findByUserId", Sellers.class)
                                              .setParameter("userId", userId)
                                              .getResultList();
                    for (Sellers s : sellers) em.remove(s);
                }
                case WAREHOUSE_WORKER -> {
                    List<WarehouseWorkers> workers = em.createNamedQuery("WarehouseWorkers.findByUserId", WarehouseWorkers.class)
                                                       .setParameter("userId", userId)
                                                       .getResultList();
                    for (WarehouseWorkers w : workers) em.remove(w);
                }
            }

            //Сначала удаляем из подкласса, потом главного класса
            em.remove(user);
            tx.commit();

            JOptionPane.showMessageDialog(this, "Пользователь удалён");
            createUser();

        } catch (HeadlessException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка удаления: " + ex.getMessage());
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        }
    }//GEN-LAST:event_deleteButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(administrator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(administrator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(administrator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(administrator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new administrator().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JFormattedTextField birthField;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox<String> jobBox;
    private javax.swing.JTextField loginField;
    private javax.swing.JTextField nameField;
    private javax.swing.JFormattedTextField passportField;
    private javax.swing.JTextField passwordField;
    private javax.swing.JTextField patronymicField;
    private javax.swing.JFormattedTextField phoneField;
    private javax.swing.JFormattedTextField snilsField;
    private javax.swing.JTextField surnameField;
    // End of variables declaration//GEN-END:variables
}
