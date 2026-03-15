package stocksimulator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class ActionPanel extends PremiumPanel {
    private JComboBox<String> symbolDropdown;
    private JTextField quantityField;
    private PremiumButton buyButton;
    private PremiumButton sellButton;

    public ActionPanel(MarketEngine engine, Portfolio portfolio, TradingTerminal terminal) {
        super(15, UIConstants.BG_PANEL); // Rounded premium panel
        setLayout(new GridBagLayout());
        
        // Custom simple header instead of TitledBorder
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("Trade Station");
        titleLabel.setFont(UIConstants.FONT_HEADER);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);
        titleLabel.setBorder(new EmptyBorder(15, 15, 5, 15));
        add(titleLabel, new GridBagConstraints(0, 0, 2, 1, 1.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0,0,0,0), 0, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel symbolLabel = new JLabel("Symbol:");
        symbolLabel.setForeground(UIConstants.TEXT_PRIMARY);
        symbolLabel.setFont(UIConstants.FONT_BOLD);
        
        symbolDropdown = new JComboBox<>();
        symbolDropdown.setFont(UIConstants.FONT_REGULAR);
        for (Stock s : engine.getAllStocks()) {
            symbolDropdown.addItem(s.getSymbol());
        }

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setForeground(UIConstants.TEXT_PRIMARY);
        qtyLabel.setFont(UIConstants.FONT_BOLD);
        
        quantityField = new JTextField(10);
        quantityField.setFont(UIConstants.FONT_REGULAR);
        quantityField.setBackground(UIConstants.BG_PANEL_LIGHT);
        quantityField.setForeground(UIConstants.TEXT_PRIMARY);
        quantityField.setCaretColor(UIConstants.TEXT_PRIMARY);
        quantityField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.BORDER_COLOR),
                new EmptyBorder(5, 5, 5, 5)
        ));

        buyButton = new PremiumButton("BUY", UIConstants.ACCENT_GREEN, Color.WHITE);
        sellButton = new PremiumButton("SELL", UIConstants.ACCENT_RED, Color.WHITE);
        
        buyButton.setPreferredSize(new Dimension(100, 35));
        sellButton.setPreferredSize(new Dimension(100, 35));

        gbc.gridx = 0; gbc.gridy = 0; contentPanel.add(symbolLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; contentPanel.add(symbolDropdown, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; contentPanel.add(qtyLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; contentPanel.add(quantityField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; contentPanel.add(buyButton, gbc);
        gbc.gridx = 1; gbc.gridy = 2; contentPanel.add(sellButton, gbc);
        
        GridBagConstraints mainGbc = new GridBagConstraints();
        mainGbc.gridx = 0; mainGbc.gridy = 1;
        mainGbc.weightx = 1.0; mainGbc.weighty = 1.0;
        mainGbc.fill = GridBagConstraints.BOTH;
        add(contentPanel, mainGbc);

        buyButton.addActionListener(e -> {
            try {
                int qty = Integer.parseInt(quantityField.getText());
                String symbol = (String) symbolDropdown.getSelectedItem();
                Stock stock = engine.getStock(symbol);
                if (portfolio.buyStock(stock, qty)) {
                    JOptionPane.showMessageDialog(this, "Successfully bought " + qty + " of " + symbol, "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient funds to buy " + symbol, "Error", JOptionPane.ERROR_MESSAGE);
                }
                terminal.updateHistory();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        sellButton.addActionListener(e -> {
            try {
                int qty = Integer.parseInt(quantityField.getText());
                String symbol = (String) symbolDropdown.getSelectedItem();
                Stock stock = engine.getStock(symbol);
                if (portfolio.sellStock(stock, qty)) {
                    JOptionPane.showMessageDialog(this, "Successfully sold " + qty + " of " + symbol, "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient shares to sell " + symbol, "Error", JOptionPane.ERROR_MESSAGE);
                }
                terminal.updateHistory();
            } catch (NumberFormatException ex) {
                 JOptionPane.showMessageDialog(this, "Invalid quantity", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
