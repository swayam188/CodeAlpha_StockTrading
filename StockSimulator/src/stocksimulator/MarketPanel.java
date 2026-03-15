package stocksimulator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MarketPanel extends PremiumPanel {
    private JTable table;
    private DefaultTableModel tableModel;

    public MarketPanel() {
        super(15, UIConstants.BG_PANEL); // Rounded corner

        JLabel titleLabel = new JLabel("Live Market");
        titleLabel.setFont(UIConstants.FONT_HEADER);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);
        titleLabel.setBorder(new EmptyBorder(15, 15, 10, 15));
        add(titleLabel, BorderLayout.NORTH);

        String[] columns = {"Symbol", "Name", "Price ($)", "+/- %"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setBackground(UIConstants.BG_PANEL);
        table.setForeground(UIConstants.TEXT_PRIMARY);
        table.setFont(UIConstants.FONT_REGULAR);
        table.setRowHeight(40);
        table.setFillsViewportHeight(true);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        
        table.getTableHeader().setBackground(UIConstants.BG_PANEL_LIGHT);
        table.getTableHeader().setForeground(UIConstants.TEXT_SECONDARY);
        table.getTableHeader().setFont(UIConstants.FONT_BOLD);

        // Custom renderer for +/- % column
        table.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (value != null) {
                    double percent = Double.parseDouble(value.toString().replace("%", ""));
                    if (percent > 0) {
                        c.setForeground(UIConstants.ACCENT_GREEN);
                    } else if (percent < 0) {
                        c.setForeground(UIConstants.ACCENT_RED);
                    } else {
                        c.setForeground(UIConstants.TEXT_SECONDARY);
                    }
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(UIConstants.BG_PANEL);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        // Customize scrollbar
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));
        scrollPane.getVerticalScrollBar().setUI(new stocksimulator.PremiumScrollBarUI());

        add(scrollPane, BorderLayout.CENTER);
    }

    public void updateTable(List<Stock> stocks) {
        tableModel.setRowCount(0);
        for (Stock stock : stocks) {
            String changeStr = String.format("%.2f", stock.getChangePercent());
            tableModel.addRow(new Object[]{
                    stock.getSymbol(),
                    stock.getName(),
                    String.format("%.2f", stock.getCurrentPrice()),
                    changeStr
            });
        }
    }
}
