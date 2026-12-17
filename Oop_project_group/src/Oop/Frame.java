package Oop;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Font;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Frame extends JFrame {
    JButton btnAdd;
    JButton btnCancel;
    JButton btnDelete;
    JButton btnRefresh;
    JButton btnExport;

    DefaultTableModel model;
    JTable table;
    JLabel lblSummary;

    public Frame() {
        setTitle("SubGuard");
        setSize(760, 440);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        lblSummary = new JLabel("Monthly: RM 0.00 | Yearly: RM 0.00");
        lblSummary.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(lblSummary, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID", "Service", "Category", "Cycle", "Price (RM)", "Next Date", "Days Left", "Status"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAdd = new JButton("Add");
        btnCancel = new JButton("Cancel");
        btnDelete = new JButton("Soft Delete");
        btnRefresh = new JButton("Refresh");
        btnExport = new JButton("Export PDF");

        JPanel panel = new JPanel();
        panel.add(btnAdd);
        panel.add(btnCancel);
        panel.add(btnDelete);
        panel.add(btnRefresh);
        panel.add(btnExport);
        add(panel, BorderLayout.SOUTH);
    }

    public Subscription askSubscription() {
        try {
            String idText = JOptionPane.showInputDialog(this, "Subscription ID (e.g. 1):");
            if (idText == null || idText.trim().isEmpty()) {
                return null;
            }
            int id = Integer.parseInt(idText.trim());

            String name = JOptionPane.showInputDialog(this, "Service name:");
            if (name == null || name.trim().isEmpty()) {
                return null;
            }
            String category = JOptionPane.showInputDialog(this, "Category:", "General");
            if (category == null || category.trim().isEmpty()) {
                category = "General";
            }
            String cycle = JOptionPane.showInputDialog(this, "Cycle (Monthly / Quarterly / Yearly):", "Monthly");
            if (cycle == null || cycle.trim().isEmpty()) {
                cycle = "Monthly";
            }
            String priceText = JOptionPane.showInputDialog(this, "Price (RM):", "0.00");
            if (priceText == null) {
                return null;
            }
            double price = Double.parseDouble(priceText.trim());
            if (price < 0) {
                showMessage("Price cannot be negative.");
                return null;
            }
            String daysText = JOptionPane.showInputDialog(this, "Days until next billing:", "7");
            if (daysText == null) {
                return null;
            }
            int days = Integer.parseInt(daysText.trim());

            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_MONTH, days);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String nextDate = sdf.format(cal.getTime());

            String status = JOptionPane.showInputDialog(this, "Status (Active / Trial / Cancelled):", "Active");
            if (status == null || status.trim().isEmpty()) {
                status = "Active";
            }

            return new Subscription(
                    id,
                    name.trim(),
                    category.trim(),
                    cycle.trim(),
                    price,
                    nextDate,
                    status.trim(),
                    false
            );
        } catch (Exception e) {
            showMessage("Invalid input: " + e.getMessage());
            return null;
        }
    }

    public int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    public void showRows(Subscription[] arr, int count, SubGuardService service) {
        model.setRowCount(0);
        for (int i = 0; i < count; i++) {
            Subscription s = arr[i];
            if (s != null && !s.deleted) {
                model.addRow(new Object[]{
                        s.id,
                        s.name,
                        s.category,
                        s.cycle,
                        String.format("%.2f", s.price),
                        s.nextDate,
                        service.getDaysLeft(s) + "d",
                        s.status
                });
            }
        }
    }

    public void showSummary(double monthly, double yearly) {
        lblSummary.setText(String.format("Monthly: RM %.2f | Yearly: RM %.2f", monthly, yearly));
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}