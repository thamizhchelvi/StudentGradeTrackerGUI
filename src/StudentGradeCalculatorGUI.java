import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentGradeCalculatorGUI extends JFrame implements ActionListener {

    JTextField nameField, rollField;
    JTextField tamilField, englishField, mathsField, scienceField, socialField;

    JLabel totalLabel, percentageLabel, gradeLabel, resultLabel;

    JButton calculateBtn, clearBtn;

    public StudentGradeCalculatorGUI() {

        setTitle("Student Grade Calculator");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(null);

        JLabel heading = new JLabel("STUDENT GRADE CALCULATOR");
        heading.setBounds(170, 20, 400, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        add(heading);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(80, 90, 120, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(220, 90, 250, 30);
        add(nameField);

        JLabel rollLabel = new JLabel("Roll Number:");
        rollLabel.setBounds(80, 130, 120, 30);
        add(rollLabel);

        rollField = new JTextField();
        rollField.setBounds(220, 130, 250, 30);
        add(rollField);

        JLabel tamilLabel = new JLabel("Tamil:");
        tamilLabel.setBounds(80, 190, 120, 30);
        add(tamilLabel);

        tamilField = new JTextField();
        tamilField.setBounds(220, 190, 100, 30);
        add(tamilField);

        JLabel englishLabel = new JLabel("English:");
        englishLabel.setBounds(80, 230, 120, 30);
        add(englishLabel);

        englishField = new JTextField();
        englishField.setBounds(220, 230, 100, 30);
        add(englishField);

        JLabel mathsLabel = new JLabel("Maths:");
        mathsLabel.setBounds(80, 270, 120, 30);
        add(mathsLabel);

        mathsField = new JTextField();
        mathsField.setBounds(220, 270, 100, 30);
        add(mathsField);

        JLabel scienceLabel = new JLabel("Science:");
        scienceLabel.setBounds(80, 310, 120, 30);
        add(scienceLabel);

        scienceField = new JTextField();
        scienceField.setBounds(220, 310, 100, 30);
        add(scienceField);

        JLabel socialLabel = new JLabel("Social:");
        socialLabel.setBounds(80, 350, 120, 30);
        add(socialLabel);

        socialField = new JTextField();
        socialField.setBounds(220, 350, 100, 30);
        add(socialField);

        calculateBtn = new JButton("Calculate");
        calculateBtn.setBounds(150, 420, 120, 40);
        calculateBtn.addActionListener(this);
        add(calculateBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(320, 420, 120, 40);
        clearBtn.addActionListener(this);
        add(clearBtn);

        totalLabel = new JLabel("Total Marks : ");
        totalLabel.setBounds(450, 190, 200, 30);
        add(totalLabel);

        percentageLabel = new JLabel("Percentage : ");
        percentageLabel.setBounds(450, 230, 200, 30);
        add(percentageLabel);

        gradeLabel = new JLabel("Grade : ");
        gradeLabel.setBounds(450, 270, 200, 30);
        add(gradeLabel);

        resultLabel = new JLabel("Result : ");
        resultLabel.setBounds(450, 310, 200, 30);
        add(resultLabel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == calculateBtn) {

            try {

                int tamil = Integer.parseInt(tamilField.getText());
                int english = Integer.parseInt(englishField.getText());
                int maths = Integer.parseInt(mathsField.getText());
                int science = Integer.parseInt(scienceField.getText());
                int social = Integer.parseInt(socialField.getText());

                int total = tamil + english + maths + science + social;

                double percentage = total / 5.0;

                String grade;

                if (percentage >= 90)
                    grade = "A";
                else if (percentage >= 80)
                    grade = "B";
                else if (percentage >= 70)
                    grade = "C";
                else if (percentage >= 60)
                    grade = "D";
                else
                    grade = "F";

                String result = (percentage >= 40) ? "PASS" : "FAIL";

                totalLabel.setText("Total Marks : " + total);
                percentageLabel.setText("Percentage : " + percentage + "%");
                gradeLabel.setText("Grade : " + grade);
                resultLabel.setText("Result : " + result);

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid marks!"
                );
            }
        }

        if (e.getSource() == clearBtn) {

            nameField.setText("");
            rollField.setText("");

            tamilField.setText("");
            englishField.setText("");
            mathsField.setText("");
            scienceField.setText("");
            socialField.setText("");

            totalLabel.setText("Total Marks : ");
            percentageLabel.setText("Percentage : ");
            gradeLabel.setText("Grade : ");
            resultLabel.setText("Result : ");
        }
    }

    public static void main(String[] args) {
        new StudentGradeCalculatorGUI();
    }
}