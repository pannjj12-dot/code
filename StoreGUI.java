import javax.swing.*;
import java.awt.*;
import java.awt.List;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class StoreGUI extends JFrame {

    public StoreGUI() {
        setTitle("Store Management");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(4, 1));

        JLabel label = new JLabel("Choose an action:", SwingConstants.CENTER);
        JButton addBtn = new JButton("Add Product");
        JButton checkBtn = new JButton("Check Product");
        JButton updateBtn = new JButton("Update Product");
        
        add(label);
        add(addBtn);
        add(checkBtn);
        add(updateBtn);

        addBtn.addActionListener(e -> addProductGUI());
        checkBtn.addActionListener(e -> checkProductGUI());
        updateBtn.addActionListener(e -> updateProductGUI());
    }
    private void addProductGUI() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField amountField = new JTextField();
        JTextField priceField = new JTextField();

        Object[] fields = {
                "ID:", idField,
                "Name:", nameField,
                "Amount:", amountField,
                "Price:", priceField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, 
                "Add Product", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                PrintStream out = new PrintStream(new FileOutputStream("store.txt", true));

                out.println(idField.getText() + " " + nameField.getText() + " " +
                        amountField.getText() + " " + priceField.getText());
                out.close();

                JOptionPane.showMessageDialog(null, "Product added successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error writing file!");
            }
        }
    }
    private void checkProductGUI() {
        try {
            Scanner in = new Scanner(new File("store.txt"));
            StringBuilder sb = new StringBuilder();

            sb.append(String.format("%-10s %-15s %-10s %-10s\n",
                    "ID", "Name", "Amount", "Price"));
            sb.append("-----------------------------------------------------\n");

            while (in.hasNextLine()) {
                String[] data = in.nextLine().split(" ");

                if (data.length >= 4) {
                    sb.append(String.format("%-10s %-15s %-10s %-10s\n",
                            data[0], data[1], data[2], data[3]));
                }
            }
            in.close();
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            JOptionPane.showMessageDialog(null, scrollPane, 
                    "Product List", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "store.txt not found!");
        }
    }
    private void updateProductGUI() {
        String targetId = JOptionPane.showInputDialog("Enter Product ID to update:");
        if (targetId == null) return;
        String amountStr = JOptionPane.showInputDialog("Enter amount to add:");
        if (amountStr == null) return;
        int addAmount = Integer.parseInt(amountStr);

        try {
            File file = new File("store.txt");
            Scanner in = new Scanner(file);
            List<String> list = new ArrayList<>();
            boolean found = false;
            while (in.hasNextLine()) {
                String[] data = in.nextLine().split(" ");

                if (data.length >= 4) {
                    String id = data[0];
                    String name = data[1];
                    int amount = Integer.parseInt(data[2]);
                    int price = Integer.parseInt(data[3]);

                    if (id.equals(targetId)) {
                        amount += addAmount;
                        found = true;
                    }

                    list.add(id + " " + name + " " + amount + " " + price);
                }
            }
            in.close();
            if (!found) {
                JOptionPane.showMessageDialog(null, "Product not found!");
                return;
            }
            PrintWriter out = new PrintWriter(file);
            for (String l : list) {
                out.println(l);
            }
            out.close();
            JOptionPane.showMessageDialog(null, "Product updated successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error updating product!");
        }
    }
    public static void main(String[] args) {
        new StoreGUI().setVisible(true);
    }
}