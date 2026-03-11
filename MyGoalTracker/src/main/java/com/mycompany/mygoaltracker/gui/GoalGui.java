/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mygoaltracker.gui;
import com.mycompany.mygoaltracker.dao.GoalDAO;
import com.mycompany.mygoaltracker.domain.GoalTracker;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.ZoneId;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author CYBER CAFE
 */
public class GoalGui extends JFrame {

private JLabel title,goalTitle,goalDescription,startDate,endDate,goalStatus;
private JTextField glTitle,glDescription;
private JButton save,cancel,update,delete,view;
private JTable table;
private JComboBox comboBox;
private JSpinner endDateSpinner,startDateSpinner;
private JPanel panelNorth,panelEast,panelSouth,panelWest;


public GoalGui(){
super("Goal Tracker");

setLayout(new FlowLayout());

title=new JLabel("Create New Goal");
title.setFont(new Font("Arial",Font.BOLD,18));
title.setForeground(Color.WHITE);


        
goalTitle=new JLabel("Goal Title:");
goalDescription=new JLabel("Description:");
startDate=new JLabel("Start Date:");
endDate=new JLabel("End Date:");
goalStatus=new JLabel("Goal Status");

glTitle=new JTextField(10);
glDescription=new JTextField(20);

save=new JButton("Save");
cancel=new JButton("Cancel");
update=new JButton("Update");
delete=new JButton("Delete");
view=new JButton("View");


JComboBox comboBox=new JComboBox();
comboBox.addItem("No selection");
comboBox.addItem("To Do");
comboBox.addItem("In Progress"); 
comboBox.addItem("Completed");

getContentPane().setBackground(new Color(141, 198, 63));
 DefaultTableModel tableModel=new DefaultTableModel();
table=new JTable(tableModel);

table.setBackground(new Color(0, 181, 226));
JScrollPane scrollPane=new JScrollPane(table); 

tableModel.addColumn("ID");
tableModel.addColumn("Title");
tableModel.addColumn("Description");
tableModel.addColumn("Start Date");
tableModel.addColumn("End Date");
tableModel.addColumn("Status");

startDateSpinner =new JSpinner(new SpinnerDateModel());
startDateSpinner.setEditor(new JSpinner.DateEditor(startDateSpinner,"EEE, MMM dd, yyyy"));

endDateSpinner=new JSpinner(new SpinnerDateModel());
endDateSpinner.setEditor(new JSpinner.DateEditor(endDateSpinner,"EEE, MMM dd, yyyy"));

panelNorth=new JPanel();
panelEast=new JPanel();
panelSouth=new JPanel();
panelWest=new JPanel();

panelNorth.setLayout(new FlowLayout());
panelEast.setLayout(new GridLayout());
panelSouth.setLayout(new GridLayout(1,4));
panelWest.setLayout(new GridLayout(5,2));

panelNorth.add(title);

panelWest.add(goalTitle);
panelWest.add(glTitle);
panelWest.add(goalDescription);
panelWest.add(glDescription);
panelWest.add(startDate);
panelWest.add(startDateSpinner);
panelWest.add(endDate);
panelWest.add(endDateSpinner);
panelWest.add(goalStatus);
panelWest.add(comboBox);

panelEast.add(scrollPane);


panelSouth.add(save);
panelSouth.add(cancel);
panelSouth.add(update);
panelSouth.add(delete);
panelSouth.add(view);

panelWest.setBackground(Color.WHITE);

panelNorth.setBackground(Color.WHITE);
panelNorth.setBackground(new Color(0, 181, 226));
panelNorth.setBorder(new LineBorder(Color.WHITE,2));

add(panelNorth,BorderLayout.NORTH);
add(panelWest,BorderLayout.WEST);
add(panelEast,BorderLayout.EAST);
add(panelSouth,BorderLayout.SOUTH);


 GoalDAO goalDAO = new GoalDAO(); 


save.addActionListener(e -> {
    try {
        String title = glTitle.getText().trim();
        String description = glDescription.getText().trim();
        java.util.Date utilStart = (java.util.Date) startDateSpinner.getValue();
        java.util.Date utilEnd = (java.util.Date) endDateSpinner.getValue();
        LocalDate startDate = utilStart.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endDate = utilEnd.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        String status = comboBox.getSelectedItem().toString();

        
        if (title.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill in all required fields (Title and Description).");
            return; 
        }

        if (endDate.isBefore(startDate)) {
            JOptionPane.showMessageDialog(this, 
                "End date cannot be before start date.");
            return;
        }

        
        GoalTracker goal = new GoalTracker(title, description, startDate, endDate, status);
        goalDAO.save(goal);

        JOptionPane.showMessageDialog(this, "Goal saved!");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
});


cancel.addActionListener(e -> {
    glTitle.setText("");          // clear title field
    glDescription.setText("");    // clear description field
    startDateSpinner.setValue(new java.util.Date());  // reset to today's date
    endDateSpinner.setValue(new java.util.Date());    // reset to today's date
    comboBox.setSelectedIndex(0); // reset to first option in dropdown
});



view.addActionListener(e -> {
    DefaultTableModel model = (DefaultTableModel) table.getModel();
    model.setRowCount(0); 

    for (GoalTracker g : goalDAO.viewAll()) {
        model.addRow(new Object[]{
            g.getID(),
            g.getGoalTitle(),
            g.getGoalDescription(),
            g.getStartDate(),
            g.getEndDate(),
            g.getStatus()
        });
    }
});
delete.addActionListener(e -> {
    int selectedRow = table.getSelectedRow();
    if (selectedRow >= 0) {
        int id = (int) table.getValueAt(selectedRow, 0);
        goalDAO.delete(id);
        ((DefaultTableModel) table.getModel()).removeRow(selectedRow);
        JOptionPane.showMessageDialog(this, "Goal deleted!");
    } else {
        JOptionPane.showMessageDialog(this, "Please select a goal to delete");
    }
});
update.addActionListener(e -> {
    int selectedRow = table.getSelectedRow();
    if (selectedRow >= 0) {
        try {
            int id = (int) table.getValueAt(selectedRow, 0); // get ID from table

            String title = glTitle.getText();
            String description = glDescription.getText();

            java.util.Date utilStart = (java.util.Date) startDateSpinner.getValue();
            java.util.Date utilEnd = (java.util.Date) endDateSpinner.getValue();
            LocalDate startDate = utilStart.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate endDate = utilEnd.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            String status = comboBox.getSelectedItem().toString();

            GoalTracker goal = new GoalTracker(id, null, title, description, startDate, endDate, status);
            goalDAO.update(goal);

            JOptionPane.showMessageDialog(this, "Goal updated!");

            
            view.doClick(); 

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    } else {
        JOptionPane.showMessageDialog(this, "Please select a goal to update");
    }
});


}

public static void main(String[] args){
 
 GoalGui goal=new GoalGui();
 
 goal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 goal.setVisible(true);
 goal.setSize(500,700);
}    


    
}

