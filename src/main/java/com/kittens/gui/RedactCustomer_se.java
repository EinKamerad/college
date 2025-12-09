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
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author 10160@stud.pgt.su
 */
public class RedactCustomer_se extends JDialog {
    public RedactCustomer_se(Frame owner) {
        super(owner, "Изменить покупателя", true); // модальный диалог
        setLayout(new BorderLayout());

        Color bgColor = new Color(102, 102, 255);
        Color textColor = new Color(0, 0, 0);
        Color buttonColor = new Color(255, 255, 0);
        
        getContentPane().setBackground(bgColor);

        // Панель с полями ввода (только для вида)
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
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(owner);
    }
}
