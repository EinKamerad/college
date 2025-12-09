/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.kittens.gui;

import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author 10160@stud.pgt.su
 */
public class director extends javax.swing.JFrame {

    /**
     * Creates new form director
     */
    private javax.swing.table.DefaultTableModel tableModel;
    private final javax.persistence.EntityManager em = 
    javax.persistence.Persistence.createEntityManagerFactory("com.kittens_spaceport_jar_1.0-SNAPSHOTPU")
        .createEntityManager();
    
    public director() {
        initComponents();
        tableModel = new javax.swing.table.DefaultTableModel();
        jTable2.setModel(tableModel);
        
        this.setTitle("Директор");
        this.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/logo.png")));
    }
    
    private void showSalesReport(String startDateStr, String endDateStr) {
        java.time.LocalDate startDate = java.time.LocalDate.parse(startDateStr);
        java.time.LocalDate endDate = java.time.LocalDate.parse(endDateStr);

        java.sql.Date start = java.sql.Date.valueOf(startDate);
        java.sql.Date end = java.sql.Date.valueOf(endDate);

        String jpql = """
            SELECT 
                s.saleId,
                s.saleDate,
                CONCAT(u.name, ' ', u.surname),
                c.name,
                si.quantity,
                si.priceAtSale,
                si.quantity * si.priceAtSale
            FROM Sales s
            JOIN s.customerId cd
            JOIN cd.userId u
            JOIN s.saleItemsCollection si
            JOIN si.componentId c
            WHERE s.saleDate BETWEEN :start AND :end
            ORDER BY s.saleDate
            """;

        var query = em.createQuery(jpql, Object[].class);
        query.setParameter("start", start);
        query.setParameter("end", end);

        List<Object[]> results = query.getResultList();

        // Настройка столбцов
        tableModel.setColumnIdentifiers(new String[]{
            "ID продажи", "Дата", "Клиент", "Товар", "Кол-во", "Цена", "Итого"
        });

        // Заполнение строк
        for (Object[] row : results) {
            Integer saleId = (Integer) row[0];
            java.util.Date saleDate = (java.util.Date) row[1];
            String customerName = (String) row[2];
            String componentName = (String) row[3];
            Integer quantity = (Integer) row[4];
            BigDecimal price = (BigDecimal) row[5];
            BigDecimal total = ((BigDecimal) row[6]).setScale(2, java.math.RoundingMode.HALF_UP);

            tableModel.addRow(new Object[]{
                saleId,
                saleDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime(),
                customerName,
                componentName,
                quantity,
                price,
                total
            });
        }
    }
    private void showWriteOffReport() {
        String jpql = """
            SELECT 
                w.writeoffDate,
                c.name,
                w.quantity,
                w.reason,
                w.isDefect
            FROM WriteOffs w
            JOIN w.componentId c
            ORDER BY w.writeoffDate DESC
            """;

        List<Object[]> results = em.createQuery(jpql, Object[].class).getResultList();

        tableModel.setColumnIdentifiers(new String[]{
            "Дата списания", "Товар", "Кол-во", "Причина", "Брак?"
        });

        for (Object[] row : results) {
            String isDefectStr = (Boolean) row[4] ? "Да" : "Нет";
            tableModel.addRow(new Object[]{
                ((java.util.Date) row[0]).toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime(),
                row[1],
                row[2],
                row[3],
                isDefectStr
            });
        }
    }
    
    private void showFlawReport() {
        String jpql = """
            SELECT 
                w.writeoffDate,
                c.name,
                w.quantity,
                w.reason
            FROM WriteOffs w
            JOIN w.componentId c
            WHERE w.isDefect = true
            ORDER BY w.writeoffDate DESC
            """;

        List<Object[]> results = em.createQuery(jpql, Object[].class).getResultList();

        tableModel.setColumnIdentifiers(new String[]{
            "Дата обнаружения", "Товар", "Кол-во", "Причина"
        });

        for (Object[] row : results) {
            tableModel.addRow(new Object[]{
                ((java.util.Date) row[0]).toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime(),
                row[1],
                row[2],
                row[3]
            });
        }
    }
    private void showUsualCustomerReport() {
        String jpql = """
            SELECT 
                CONCAT(u.name, ' ', u.surname),
                rc.discount,
                rc.totalSpent
            FROM RegularCustomers rc
            JOIN rc.customerId cd
            JOIN cd.userId u
            ORDER BY rc.totalSpent DESC
            """;

        List<Object[]> results = em.createQuery(jpql, Object[].class).getResultList();

        tableModel.setColumnIdentifiers(new String[]{
            "Клиент", "Скидка (%)", "Потрачено всего"
        });

        for (Object[] row : results) {
            String fullName = (String) row[0];
            BigDecimal discount = (BigDecimal) row[1];
            BigDecimal totalSpent = (BigDecimal) row[2];

            // Преобразуем скидку в проценты (если она хранится как доля, например 0.1 = 10%)
            // Если в базе уже в процентах — убери умножение
            BigDecimal discountPercent = discount;

            tableModel.addRow(new Object[]{
                fullName,
                discountPercent.stripTrailingZeros().toPlainString() + "%",
                totalSpent
            });
        }
    }
    private void showWarehouseStockReport() {
        String jpql = """
            SELECT 
                c.name,
                s.name,
                c.stockQuantity,
                c.price
            FROM Components c
            JOIN c.supplierId s
            WHERE c.isDeleted IS NULL OR c.isDeleted = false
            ORDER BY c.name
            """;

        List<Object[]> results = em.createQuery(jpql, Object[].class).getResultList();

        tableModel.setColumnIdentifiers(new String[]{
            "Товар", "Поставщик", "Остаток", "Цена за ед."
        });

        for (Object[] row : results) {
            tableModel.addRow(new Object[]{
                row[0],
                row[1],
                row[2],
                row[3]
            });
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
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        firstDateField = new javax.swing.JFormattedTextField();
        lastDateField = new javax.swing.JFormattedTextField();
        jLabel4 = new javax.swing.JLabel();
        sellsReportRadioButton = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        writeOffReportRadioButton = new javax.swing.JRadioButton();
        makeReportButton = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        flawReportRadioButton = new javax.swing.JRadioButton();
        jLabel7 = new javax.swing.JLabel();
        usualCustomerReportRadioButton = new javax.swing.JRadioButton();
        jLabel8 = new javax.swing.JLabel();
        goodsInWarehouseRadioButton = new javax.swing.JRadioButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 0));

        jLabel1.setFont(new java.awt.Font("PT Astra Fact", 0, 18)); // NOI18N
        jLabel1.setText("Отчёты");

        jLabel3.setText("Отчёт по продажам");

        try {
            firstDateField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("####-##-##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        firstDateField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstDateFieldActionPerformed(evt);
            }
        });

        try {
            lastDateField.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("####-##-##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        lastDateField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lastDateFieldActionPerformed(evt);
            }
        });

        jLabel4.setText("-");

        buttonGroup1.add(sellsReportRadioButton);

        jLabel5.setText("Отчёт по списанным товарам");

        buttonGroup1.add(writeOffReportRadioButton);
        writeOffReportRadioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                writeOffReportRadioButtonActionPerformed(evt);
            }
        });

        makeReportButton.setText("Сформировать");
        makeReportButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                makeReportButtonActionPerformed(evt);
            }
        });

        jLabel6.setText("Список бракованных изделий");

        buttonGroup1.add(flawReportRadioButton);

        jLabel7.setText("Список постоянных покупателей");

        buttonGroup1.add(usualCustomerReportRadioButton);

        jLabel8.setText("Перечень товаров на складе");

        buttonGroup1.add(goodsInWarehouseRadioButton);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel1)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(firstDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel4)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lastDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(sellsReportRadioButton))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(writeOffReportRadioButton))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(flawReportRadioButton))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(usualCustomerReportRadioButton))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(goodsInWarehouseRadioButton))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(133, 133, 133)
                        .addComponent(makeReportButton)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(sellsReportRadioButton, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel3)
                                                .addComponent(firstDateField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(lastDateField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel4)))
                                        .addGap(9, 9, 9)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(writeOffReportRadioButton)
                                            .addComponent(jLabel5))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel6))
                                    .addComponent(flawReportRadioButton))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel7))
                            .addComponent(usualCustomerReportRadioButton))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8))
                    .addComponent(goodsInWarehouseRadioButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(makeReportButton)
                .addGap(65, 65, 65))
        );

        jButton2.setBackground(new java.awt.Color(255, 255, 0));
        jButton2.setText("Завершить сеанс");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jTable2.setGridColor(new java.awt.Color(204, 204, 204));
        jTable2.setSelectionBackground(new java.awt.Color(204, 204, 204));
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 786, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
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

    private void firstDateFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstDateFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_firstDateFieldActionPerformed

    private void lastDateFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lastDateFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lastDateFieldActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (em.isOpen()) {
            em.close();
        }
        this.dispose();
        new Login().setVisible(true);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void writeOffReportRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_writeOffReportRadioButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_writeOffReportRadioButtonActionPerformed

    private void makeReportButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_makeReportButtonActionPerformed
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        try {
            if (sellsReportRadioButton.isSelected()) {
                String firstDateStr = firstDateField.getText().trim();
                String lastDateStr = lastDateField.getText().trim();

                // Валидация формата
                java.time.LocalDate startDate = java.time.LocalDate.parse(firstDateStr);
                java.time.LocalDate endDate = java.time.LocalDate.parse(lastDateStr);

                // Опционально: проверка, что startDate <= endDate
                if (startDate.isAfter(endDate)) {
                    javax.swing.JOptionPane.showMessageDialog(this,
                        "Начальная дата не может быть позже конечной.");
                    return;
                }

                showSalesReport(firstDateStr, lastDateStr);

            } else if (writeOffReportRadioButton.isSelected()) {
                showWriteOffReport();
            } else if (flawReportRadioButton.isSelected()) {
                showFlawReport();
            } else if (usualCustomerReportRadioButton.isSelected()) {
                showUsualCustomerReport();
            } else if (goodsInWarehouseRadioButton.isSelected()) {
                showWarehouseStockReport();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Выберите тип отчёта.");
            }
        } catch (java.time.format.DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Неверный формат даты. Используйте ГГГГ-ММ-ДД.");
        } catch (HeadlessException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Ошибка при формировании отчёта: " + e.getMessage());
        }
    }//GEN-LAST:event_makeReportButtonActionPerformed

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
            java.util.logging.Logger.getLogger(director.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(director.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(director.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(director.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new director().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JFormattedTextField firstDateField;
    private javax.swing.JRadioButton flawReportRadioButton;
    private javax.swing.JRadioButton goodsInWarehouseRadioButton;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JFormattedTextField lastDateField;
    private javax.swing.JButton makeReportButton;
    private javax.swing.JRadioButton sellsReportRadioButton;
    private javax.swing.JRadioButton usualCustomerReportRadioButton;
    private javax.swing.JRadioButton writeOffReportRadioButton;
    // End of variables declaration//GEN-END:variables
}
