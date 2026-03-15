package stocksimulator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class HistoryPanel extends PremiumPanel {
    private JTable table;
    private DefaultTableModel tableModel;

    public HistoryPanel(Portfolio portfolio) {
        super(15, UIConstants.BG_PANEL);
        setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("Transaction History");
        titleLabel.setFont(UIConstants.FONT_HEADER);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);
        titleLabel.setBorder(new EmptyBorder(15, 15, 10, 15));
        add(titleLabel, BorderLayout.NORTH);
        setPreferredSize(new Dimension(500, 200));

        String[] columns = {"Time", "Type", "Symbol", "Qty", "Price", "Total"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        table = new JTable(tableModel);
        table.setBackground(UIConstants.BG_PANEL);
        table.setForeground(UIConstants.TEXT_PRIMARY);
        table.setFont(UIConstants.FONT_MONO);
        table.setRowHeight(30);
        table.setFillsViewportHeight(true);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));

        table.getTableHeader().setBackground(UIConstants.BG_PANEL_LIGHT);
        table.getTableHeader().setForeground(UIConstants.TEXT_SECONDARY);
        table.getTableHeader().setFont(UIConstants.FONT_BOLD);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(UIConstants.BG_PANEL);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));
        scrollPane.getVerticalScrollBar().setUI(new stocksimulator.PremiumScrollBarUI());
        
        add(scrollPane, BorderLayout.CENTER);
        
        updateHistory(portfolio);
    }

    public void updateHistory(Portfolio portfolio) {
        tableModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        // Add backwards so newest is at top
        List<Transaction> history = portfolio.getTransactionHistory();
        for (int i = history.size() - 1; i >= 0; i--) {
            Transaction t = history.get(i);
            tableModel.addRow(new Object[]{
                    sdf.format(new Date(t.getTimestamp())),
                    t.getType(),
                    t.getSymbol(),
                    t.getQuantity(),
                    String.format("$%.2f", t.getPrice()),
                    String.format("$%.2f", t.getTotalCost())
            });
        }
    }
}
