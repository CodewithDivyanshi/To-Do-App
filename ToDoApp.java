import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp extends JFrame implements ActionListener {

    JTextField taskField;
    JButton addButton, deleteButton;
    JList<String> taskList;
    DefaultListModel<String> listModel;

    public ToDoApp() {

        // Frame
        setTitle("To-Do List App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel topPanel = new JPanel();

        taskField = new JTextField(20);
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");

        topPanel.add(taskField);
        topPanel.add(addButton);
        topPanel.add(deleteButton);

        add(topPanel, BorderLayout.NORTH);

        // Task List
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);

        JScrollPane scrollPane = new JScrollPane(taskList);
        add(scrollPane, BorderLayout.CENTER);

        // Button Events
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                listModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Please enter a task.");
            }

        } else if (e.getSource() == deleteButton) {

            int index = taskList.getSelectedIndex();

            if (index != -1) {
                listModel.remove(index);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Please select a task to delete.");
            }
        }
    }

    public static void main(String[] args) {
        new ToDoApp();
    }
}