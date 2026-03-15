package stocksimulator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TradingTerminal extends JFrame {
    
    private MarketEngine marketEngine;
    private Portfolio portfolio;
    private DataManager dataManager;

    private MarketPanel marketPanel;
    private PortfolioPanel portfolioPanel;
    private ActionPanel actionPanel;
    private HistoryPanel historyPanel;

    public TradingTerminal() {
        setTitle("Stock Trading Simulator - Premium Edition");
        setSize(1300, 850);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UIConstants.BG_APP);
        
        // Initialize Core Systems
        dataManager = new DataManager();
        portfolio = dataManager.loadPortfolio();
        marketEngine = new MarketEngine();
        
        setupUI();
        setupWindowListeners();

        // Start Market Engine and subscribe Panels
        marketEngine.addMarketUpdateListener(() -> {
            SwingUtilities.invokeLater(() -> {
                marketPanel.updateTable(marketEngine.getAllStocks());
                portfolioPanel.updatePortfolio(portfolio, marketEngine);
                // Also could update ActionPanel if needed
            });
        });
        
        marketEngine.start();
    }

    private void setupUI() {
        setLayout(new BorderLayout(10, 10));
        ((JPanel)getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        // Create Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UIConstants.BG_APP);
        
        JLabel titleLabel = new JLabel(" TRADING TERMINAL", SwingConstants.LEFT);
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.TEXT_PRIMARY);
        titleLabel.setBorder(new EmptyBorder(15, 10, 25, 0));
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // Center Split (Market on left, Action/Portfolio on right)
        marketPanel = new MarketPanel();
        
        JPanel rightPanel = new JPanel(new BorderLayout(0, 15));
        rightPanel.setBackground(UIConstants.BG_APP);
        
        portfolioPanel = new PortfolioPanel(portfolio, marketEngine);
        actionPanel = new ActionPanel(marketEngine, portfolio, this);
        historyPanel = new HistoryPanel(portfolio);

        rightPanel.add(portfolioPanel, BorderLayout.NORTH);
        rightPanel.add(actionPanel, BorderLayout.CENTER);
        rightPanel.add(historyPanel, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, marketPanel, rightPanel);
        splitPane.setDividerLocation(650);
        splitPane.setBackground(UIConstants.BG_APP);
        splitPane.setBorder(null);
        splitPane.setDividerSize(0); // Invisible modern divider

        add(splitPane, BorderLayout.CENTER);
        
        // Initial Update
        marketPanel.updateTable(marketEngine.getAllStocks());
    }

    private void setupWindowListeners() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // Save state before closing
                System.out.println("Saving portfolio and stopping engine...");
                marketEngine.stop();
                dataManager.savePortfolio(portfolio);
                dispose();
                System.exit(0);
            }
        });
    }

    public void updateHistory() {
        historyPanel.updateHistory(portfolio);
        portfolioPanel.updatePortfolio(portfolio, marketEngine);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            TradingTerminal terminal = new TradingTerminal();
            terminal.setVisible(true);
        });
    }
}
