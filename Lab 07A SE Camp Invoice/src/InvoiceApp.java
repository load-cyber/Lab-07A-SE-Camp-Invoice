import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InvoiceApp extends JFrame {
    private JTextField productField, priceField, quantityField;
    private JTextArea invoiceArea;
    private Invoice invoice = new Invoice();

    public InvoiceApp() {
        setTitle("Invoice Generator");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Product:"));
        productField = new JTextField();
        inputPanel.add(productField);

        inputPanel.add(new JLabel("Unit Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        inputPanel.add(quantityField);

        JButton addButton = new JButton("Add Item");
        inputPanel.add(addButton);

        JButton generateButton = new JButton("Generate Invoice");
        inputPanel.add(generateButton);

        add(inputPanel, BorderLayout.NORTH);

        invoiceArea = new JTextArea();
        invoiceArea.setEditable(false);
        invoiceArea.setFont(new Font("Monospaced", Font.PLAIN, 12)); // Set monospaced font for alignment
        add(new JScrollPane(invoiceArea), BorderLayout.CENTER);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = productField.getText();
                    double price = Double.parseDouble(priceField.getText());
                    int quantity = Integer.parseInt(quantityField.getText());

                    Product product = new Product(name, price);
                    LineItem item = new LineItem(product, quantity);
                    invoice.addItem(item);

                    productField.setText("");
                    priceField.setText("");
                    quantityField.setText("");

                    JOptionPane.showMessageDialog(null, "Item added!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input. Please enter correct values.");
                }
            }
        });

        generateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                invoiceArea.setText(invoice.generateInvoice());
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InvoiceApp().setVisible(true));
    }
}
