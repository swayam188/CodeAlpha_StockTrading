package stocksimulator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.Map;

public class PortfolioPanel extends PremiumPanel {
    private JLabel balanceLabel;
    private JLabel totalValueLabel;
    private JLabel roiLabel;
    private JPanel holdingsPanel;

    public PortfolioPanel(Portfolio portfolio, MarketEngine engine) {
        super(15, UIConstants.BG_PANEL);
        setLayout(new BorderLayout(15, 15));
        
        JLabel titleLabel = new JLabel("Portfolio Metrics");
        titleLabel.setFont(UIConstants.FONT_HEADER);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);
        titleLabel.setBorder(new EmptyBorder(15, 15, 5, 15));
        add(titleLabel, BorderLayout.NORTH);

        // Center area: Stats & Holdings wrapper
        JPanel centerWrapper = new JPanel(new BorderLayout(0, 15));
        centerWrapper.setOpaque(false);
        centerWrapper.setBorder(new EmptyBorder(0, 15, 15, 15));

        // Stats Area
        JPanel statsPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        statsPanel.setOpaque(false);

        balanceLabel = createStatLabel("Cash Balance: $0.00");
        totalValueLabel = createStatLabel("Total Value: $0.00");
        roiLabel = createStatLabel("ROI: 0.00%");

        statsPanel.add(balanceLabel);
        statsPanel.add(totalValueLabel);
        statsPanel.add(roiLabel);

        centerWrapper.add(statsPanel, BorderLayout.NORTH);

        // Holdings area
        holdingsPanel = new JPanel();
        holdingsPanel.setLayout(new BoxLayout(holdingsPanel, BoxLayout.Y_AXIS));
        holdingsPanel.setBackground(UIConstants.BG_PANEL_LIGHT);

        JScrollPane scrollPane = new JScrollPane(holdingsPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));
        scrollPane.getVerticalScrollBar().setUI(new PremiumScrollBarUI());
        
        // Add a subtle title to holdings
        JPanel holdingsContainer = new JPanel(new BorderLayout());
        holdingsContainer.setOpaque(false);
        JLabel holdingsTitle = new JLabel("Current Holdings");
        holdingsTitle.setFont(UIConstants.FONT_SUBHEADER);
        holdingsTitle.setForeground(UIConstants.TEXT_SECONDARY);
        holdingsTitle.setBorder(new EmptyBorder(0, 0, 5, 0));
        holdingsContainer.add(holdingsTitle, BorderLayout.NORTH);
        holdingsContainer.add(scrollPane, BorderLayout.CENTER);
        
        centerWrapper.add(holdingsContainer, BorderLayout.CENTER);
        
        add(centerWrapper, BorderLayout.CENTER);
        
        updatePortfolio(portfolio, engine);
    }

    private JLabel createStatLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UIConstants.FONT_HEADER);
        label.setForeground(UIConstants.TEXT_PRIMARY);
        return label;
    }

    public void updatePortfolio(Portfolio portfolio, MarketEngine engine) {
        balanceLabel.setText(String.format("Cash Balance: $%,.2f", portfolio.getCashBalance()));
        double totalVal = portfolio.getTotalValue(engine);
        totalValueLabel.setText(String.format("Total Value: $%,.2f", totalVal));
        
        double roi = portfolio.getROI(engine);
        roiLabel.setText(String.format("ROI: %.2f%%", roi));
        if (roi > 0) roiLabel.setForeground(UIConstants.ACCENT_GREEN);
        else if (roi < 0) roiLabel.setForeground(UIConstants.ACCENT_RED);
        else roiLabel.setForeground(UIConstants.TEXT_PRIMARY);

        // Update Holdings
        holdingsPanel.removeAll();
        Map<String, Integer> owned = portfolio.getOwnedStocks();
        if (owned.isEmpty()) {
            JLabel emptyLabel = new JLabel("  No stocks owned yet.");
            emptyLabel.setForeground(UIConstants.TEXT_SECONDARY);
            holdingsPanel.add(emptyLabel);
        } else {
            for (Map.Entry<String, Integer> entry : owned.entrySet()) {
                Stock stock = engine.getStock(entry.getKey());
                double currentPrice = (stock != null) ? stock.getCurrentPrice() : 0.0;
                double value = currentPrice * entry.getValue();
                
                JLabel lbl = new JLabel(String.format("  %-6s  |  Shares: %-5d  |  Value: $%,.2f", entry.getKey(), entry.getValue(), value));
                lbl.setFont(UIConstants.FONT_MONO);
                lbl.setForeground(UIConstants.TEXT_PRIMARY);
                lbl.setBorder(new EmptyBorder(5, 5, 5, 5));
                holdingsPanel.add(lbl);
            }
        }
        holdingsPanel.revalidate();
        holdingsPanel.repaint();
    }
}
