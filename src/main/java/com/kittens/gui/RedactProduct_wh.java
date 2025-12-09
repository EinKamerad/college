/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author 10160@stud.pgt.su
 */
public class RedactProduct_wh extends JDialog {
    public RedactProduct_wh(Frame owner) {
        super(owner, "Изменить товар", true); // модальный диалог
        setLayout(new BorderLayout());

        Color bgColor = new Color(102, 102, 255);
        Color textColor = new Color(0, 0, 0);
        Color buttonColor = new Color(255, 255, 0);
        
        getContentPane().setBackground(bgColor);

        // Панель с полями ввода
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.setBackground(bgColor);

        inputPanel.add(new JLabel("Название:"));
        inputPanel.add(new JTextField());

        inputPanel.add(new JLabel("Категория:"));
        inputPanel.add(new JComboBox<>(new String[]{"ОЗУ", "Процессоры", "Видеокарты"}));

        inputPanel.add(new JLabel("Цена:"));
        inputPanel.add(new JTextField());

        inputPanel.add(new JLabel("Количество:"));
        inputPanel.add(new JTextField());

        // Кнопки
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Сохранить");
        JButton cancelButton = new JButton("Отмена");

        // Обе кнопки просто закрывают окно
        ActionListener closeAction = e -> dispose();

        saveButton.addActionListener(closeAction);
        cancelButton.addActionListener(closeAction);

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        saveButton.setBackground(buttonColor);
        saveButton.setForeground(textColor); // чёрный текст на жёлтой кнопке
        cancelButton.setBackground(buttonColor);
        cancelButton.setForeground(textColor);
        buttonPanel.setBackground(bgColor);

        add(inputPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH); // кнопки снизу

        pack();
        setLocationRelativeTo(owner);
    }
}
