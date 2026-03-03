import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel{
    private JTextField txtProjectName;
    private JTextField txtTeamLeader;
    private JComboBox<String> comboTeamSize;
    private JComboBox<String> comboProjectType;
    private JTextField txtStartDate;
    private JButton btnSave;
    private JButton btnClear;

    public ProjectFormPanel(){
        setLayout(new GridLayout(6, 2));

        txtProjectName = new JTextField();
        txtTeamLeader = new JTextField();
        txtStartDate = new JTextField();

        String[] teamSizes = {" ","1–3", "4–6", "7–10", "10+"};
        comboTeamSize = new JComboBox<>(teamSizes);

        String[] projectTypes = {" ","Web", "Mobile", "Desktop", "API"};
        comboProjectType = new JComboBox<>(projectTypes);

        btnSave = new JButton("Save");
        btnClear = new JButton("Clear");

        add(new JLabel("Project Name:"));
        add(txtProjectName);

        add(new JLabel("Team Leader:"));
        add(txtTeamLeader);

        add(new JLabel("Team Size:"));
        add(comboTeamSize);

        add(new JLabel("Project Type:"));
        add(comboProjectType);

        add(new JLabel("Start Date (DD/MM/YYYY):"));
        add(txtStartDate);

        add(btnSave);
        add(btnClear);
        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveProject();
            }
        });
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
    }
    private void saveProject() {

        String projectName = txtProjectName.getText().trim();
        String teamLeader = txtTeamLeader.getText().trim();
        String teamSize = comboTeamSize.getSelectedItem().toString();
        String projectType = comboProjectType.getSelectedItem().toString();
        String startDate = txtStartDate.getText().trim();

        if (projectName.isEmpty() || teamLeader.isEmpty() || startDate.isEmpty()
                || teamSize.equals(" ") || projectType.equals(" ")) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String recordTime = now.format(formatter);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("projects.txt", true))) {

            writer.write("=== Project Entry ===\n");
            writer.write("Project Name  : " + projectName + "\n");
            writer.write("Team Leader   : " + teamLeader + "\n");
            writer.write("Team Size     : " + teamSize + "\n");
            writer.write("Project Type  : " + projectType + "\n");
            writer.write("Start Date    : " + startDate + "\n");
            writer.write("Record Time   : " + recordTime + "\n");
            writer.write("====================\n\n");
            JOptionPane.showMessageDialog(this,
                    "Project saved successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error writing to file!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    private void clearFields() {

        txtProjectName.setText("");
        txtTeamLeader.setText("");
        txtStartDate.setText("");

        comboTeamSize.setSelectedIndex(0);
        comboProjectType.setSelectedIndex(0);
    }
}
