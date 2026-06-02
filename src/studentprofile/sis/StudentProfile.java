/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentprofile.sis;

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 *
 * @author MAYSALOON
 */
// Parent Class


class Person {
    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
}


class Student extends Person {
    private String major;
    private double gpa;

    public Student(int id, String name, String major, double gpa) {
        super(id, name);
        this.major = major;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
}

public class StudentProfile extends JFrame {

    ArrayList<Student> students = new ArrayList<>();

    JTextField txtId, txtName, txtMajor, txtGpa;
    JTextArea area;

    
    private void loadSampleData() {

        for (int i = 1; i <= 2000; i++) {

            String major;

            if (i % 4 == 0)
                major = "Computer Science";
            else if (i % 4 == 1)
                major = "Software Engineering";
            else if (i % 4 == 2)
                major = "Information Technology";
            else
                major = "Cyber Security";

            double gpa = 2.0 + (i % 20) * 0.1;

            students.add(
                new Student(
                    1000 + i,
                    "Student" + i,
                    major,
                    gpa
                )
            );
        }
    }

    public StudentProfile() {

        setTitle("Student Profile System");
        setSize(600, 550);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 20, 150, 25);
        add(txtId);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(20, 60, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(120, 60, 150, 25);
        add(txtName);

        JLabel lblMajor = new JLabel("Major");
        lblMajor.setBounds(20, 100, 100, 25);
        add(lblMajor);

        txtMajor = new JTextField();
        txtMajor.setBounds(120, 100, 150, 25);
        add(txtMajor);

        JLabel lblGpa = new JLabel("GPA");
        lblGpa.setBounds(20, 140, 100, 25);
        add(lblGpa);

        txtGpa = new JTextField();
        txtGpa.setBounds(120, 140, 150, 25);
        add(txtGpa);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 190, 90, 30);
        add(btnAdd);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(120, 190, 90, 30);
        add(btnSearch);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(220, 190, 90, 30);
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(320, 190, 90, 30);
        add(btnDelete);

        JButton btnDisplay = new JButton("Display");
        btnDisplay.setBounds(420, 190, 100, 30);
        add(btnDisplay);

        area = new JTextArea();
        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(20, 250, 540, 220);
        add(sp);

        
        loadSampleData();

        
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int id = Integer.parseInt(txtId.getText());
                String name = txtName.getText();
                String major = txtMajor.getText();
                double gpa = Double.parseDouble(txtGpa.getText());

                students.add(new Student(id, name, major, gpa));

                JOptionPane.showMessageDialog(null,
                        "Student Added");
            }
        });

        
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int id = Integer.parseInt(txtId.getText());

                for (Student s : students) {

                    if (s.getId() == id) {

                        txtName.setText(s.getName());
                        txtMajor.setText(s.getMajor());
                        txtGpa.setText(String.valueOf(s.getGpa()));

      JOptionPane.showMessageDialog(null, "Student Found");

         return;
         }
                }

                JOptionPane.showMessageDialog(null,
                        "Student Not Found");
            }
        });

        
        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int id = Integer.parseInt(txtId.getText());

                for (Student s : students) {

                    if (s.getId() == id) {

                        s.setMajor(txtMajor.getText());
                        s.setGpa(Double.parseDouble(txtGpa.getText()));

                        JOptionPane.showMessageDialog(null,
                                "Student Updated");

                        return;
                    }
                }

                JOptionPane.showMessageDialog(null,
                        "Student Not Found");
            }
        });

        
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int id = Integer.parseInt(txtId.getText());

                for (int i = 0; i < students.size(); i++) {

                    if (students.get(i).getId() == id) {

                        students.remove(i);

                        JOptionPane.showMessageDialog(null,
                                "Student Deleted");

                        return;
                    }
                }

                JOptionPane.showMessageDialog(null,
                        "Student Not Found");
            }
        });

        
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                area.setText("");

                for (Student s : students) {

                    area.append(
                        "ID: " + s.getId()
                        + " | Name: " + s.getName()
                        + " | Major: " + s.getMajor()
                        + " | GPA: " + s.getGpa()
                        + "\n"
                    );
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentProfile();
    }
}
