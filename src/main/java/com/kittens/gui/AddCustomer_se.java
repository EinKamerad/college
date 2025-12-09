/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 *
 * @author 10160@stud.pgt.su
 */
public class AddCustomer_se extends JDialog{
    public AddCustomer_se(Frame owner) {
        super(owner, "Добавить покупателя", true); // модальный диалог
        setLayout(new BorderLayout());
        
        // Цвета
        Color bgColor = new Color(102, 102, 255);
        Color textColor = new Color(0, 0, 0);
        Color buttonColor = new Color(255, 255, 0);
        
        getContentPane().setBackground(bgColor);

        // Панель с полями ввода
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.setBackground(bgColor);

        inputPanel.add(new JLabel("Фамилия:"));
        inputPanel.add(new JTextField());

        inputPanel.add(new JLabel("Имя:"));
        inputPanel.add(new JTextField());

        inputPanel.add(new JLabel("Отчество:"));
        inputPanel.add(new JTextField());

        inputPanel.add(new JLabel("Номер телефона:"));
        inputPanel.add(new JFormattedTextField());
        
        inputPanel.add(new JLabel("Паспорт:"));
        inputPanel.add(new JTextField());
        
        inputPanel.add(new JLabel("Дата рождения:"));
        inputPanel.add(new JFormattedTextField());
        
        inputPanel.add(new JLabel("Снилс:"));
        inputPanel.add(new JFormattedTextField());
        
        // Кнопки
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Сохранить");
        JButton cancelButton = new JButton("Отмена");
        
        saveButton.setBackground(buttonColor);
        saveButton.setForeground(textColor); // чёрный текст на жёлтой кнопке
        cancelButton.setBackground(buttonColor);
        cancelButton.setForeground(textColor);
        buttonPanel.setBackground(bgColor);

        // Обе кнопки просто закрывают окно
        ActionListener closeAction = e -> dispose();

        saveButton.addActionListener(closeAction);
        cancelButton.addActionListener(closeAction);

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(inputPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(owner);
    }
}
