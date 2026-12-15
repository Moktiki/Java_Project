import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class Main {
    private final ParkingLot parking = new ParkingLot();
    private final Color navy = new Color(22, 34, 57);
    private final Color blue = new Color(49, 105, 190);
    private final Color background = new Color(244, 247, 251);
    private JLabel occupiedValue, availableValue, percentValue;
    private JPanel slotsPanel;
    private DefaultTableModel tableModel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().showWindow());
    }

    private void showWindow() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        JFrame frame = new JFrame("Smart Campus Parking System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1120, 760);
        frame.setMinimumSize(new Dimension(900, 650));
        frame.setLocationRelativeTo(null);
        frame.setContentPane(buildUI());
        frame.setVisible(true);
        refresh();
    }

    private JPanel buildUI() {
        JPanel root = new JPanel(new BorderLayout(18, 18));
        root.setBackground(background);
        root.setBorder(new EmptyBorder(22, 26, 22, 26));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(new EmptyBorder(22, 25, 22, 25));
        JLabel title = new JLabel("SMART CAMPUS PARKING");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        JLabel subtitle = new JLabel("Vehicle management dashboard");
        subtitle.setForeground(new Color(205, 218, 238));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);
        heading.add(title); heading.add(subtitle);
        header.add(heading, BorderLayout.WEST);
        root.add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(16, 16));
        center.setOpaque(false);
        JPanel stats = new JPanel(new GridLayout(1, 3, 14, 0));
        stats.setOpaque(false);
        occupiedValue = statCard(stats, "OCCUPIED SLOTS", blue);
        availableValue = statCard(stats, "AVAILABLE SLOTS", new Color(28, 145, 105));
        percentValue = statCard(stats, "OCCUPANCY", new Color(130, 91, 180));
        center.add(stats, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(1, 2, 16, 0));
        content.setOpaque(false);
        content.add(buildSlotSection());
        content.add(buildVehicleSection());
        center.add(content, BorderLayout.CENTER);
        root.add(center, BorderLayout.CENTER);
        return root;
    }

    private JLabel statCard(JPanel parent, String caption, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
            new EmptyBorder(15, 17, 15, 17)));
        JLabel label = new JLabel(caption);
        label.setForeground(new Color(105, 115, 130));
        label.setFont(new Font("SansSerif", Font.BOLD, 11));
        JLabel value = new JLabel("0");
        value.setForeground(navy);
        value.setFont(new Font("SansSerif", Font.BOLD, 27));
        card.add(label, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        parent.add(card);
        return value;
    }

    private JPanel buildSlotSection() {
        JPanel panel = sectionPanel("PARKING SLOT MAP");
        slotsPanel = new JPanel(new GridLayout(5, 5, 9, 9));
        slotsPanel.setOpaque(false);
        slotsPanel.setBorder(new EmptyBorder(10, 2, 8, 2));
        panel.add(slotsPanel, BorderLayout.CENTER);
        JLabel legend = new JLabel("  ● Available     ● Occupied");
        legend.setForeground(new Color(100, 110, 125));
        panel.add(legend, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildVehicleSection() {
        JPanel panel = sectionPanel("PARKED VEHICLES");
        String[] columns = {"Vehicle No.", "Type", "Slot", "Duration"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.setFillsViewportHeight(true);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel actions = new JPanel(new GridLayout(2, 1, 0, 9));
        actions.setOpaque(false);
        JButton park = actionButton("+  Park vehicle", blue);
        JButton remove = actionButton("−  Remove vehicle", new Color(190, 75, 75));
        park.addActionListener(e -> parkDialog());
        remove.addActionListener(e -> removeDialog());
        actions.add(park); actions.add(remove);
        panel.add(actions, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel sectionPanel(String heading) {
        JPanel panel = new JPanel(new BorderLayout(0, 13));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(17, 17, 17, 17));
        JLabel title = new JLabel(heading);
        title.setFont(new Font("SansSerif", Font.BOLD, 14));
        title.setForeground(navy);
        panel.add(title, BorderLayout.NORTH);
        return panel;
    }

    private JButton actionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBorder(new EmptyBorder(11, 12, 11, 12));
        return button;
    }

    private void parkDialog() {
        JTextField number = new JTextField(14);
        JComboBox<String> type = new JComboBox<>(new String[]{"Bike", "Car", "EV"});
        JPanel form = new JPanel(new GridLayout(2, 2, 9, 12));
        form.add(new JLabel("Vehicle number:")); form.add(number);
        form.add(new JLabel("Vehicle type:")); form.add(type);
        int result = JOptionPane.showConfirmDialog(null, form, "Park a vehicle",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String message = parking.parkVehicle(number.getText(), (String) type.getSelectedItem());
            JOptionPane.showMessageDialog(null, message, "Parking result",
                message.startsWith("Vehicle parked") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
            refresh();
        }
    }

    private void removeDialog() {
        String number = JOptionPane.showInputDialog(null, "Enter vehicle number:",
            "Remove vehicle", JOptionPane.PLAIN_MESSAGE);
        if (number != null) {
            String message = parking.removeVehicle(number);
            JOptionPane.showMessageDialog(null, message, "Removal result",
                message.startsWith("Vehicle ") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
            refresh();
        }
    }

    private void refresh() {
        occupiedValue.setText(String.valueOf(parking.getOccupiedCount()));
        availableValue.setText(String.valueOf(parking.getAvailableCount()));
        percentValue.setText(String.format("%.1f%%", parking.getOccupancyPercentage()));

        slotsPanel.removeAll();
        for (int i = 1; i <= 25; i++) {
            boolean occupied = parking.isSlotOccupied(i);
            JButton slot = new JButton("<html><b>" + i + "</b><br>" +
                (occupied ? "Occupied" : "Available") + "</html>");
            slot.setOpaque(true);
            slot.setContentAreaFilled(true);
            slot.setBackground(occupied ? new Color(255, 232, 230) : new Color(226, 245, 236));
            slot.setForeground(occupied ? new Color(169, 65, 60) : new Color(35, 125, 82));
            slot.setBorder(BorderFactory.createLineBorder(
                occupied ? new Color(232, 178, 173) : new Color(172, 220, 190)));
            slot.setFont(new Font("SansSerif", Font.PLAIN, 11));
            slot.setFocusPainted(false);
            slotsPanel.add(slot);
        }
        slotsPanel.revalidate(); slotsPanel.repaint();

        tableModel.setRowCount(0);
        DateTimeFormatter time = DateTimeFormatter.ofPattern("dd MMM, HH:mm");
        for (Vehicle v : parking.getVehicles()) {
            tableModel.addRow(new Object[]{v.getVehicleNumber(), v.getVehicleType(),
                v.getSlotNumber(), v.getParkingDuration() + " min"});
        }
    }
}
