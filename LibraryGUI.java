import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Date;

public class LibraryGUI {
    private JFrame frame;
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();

    // Color scheme - LIGHTER COLORS with BLACK TEXT
    private final Color PRIMARY_COLOR = new Color(173, 216, 230);    // Light Blue
    private final Color SECONDARY_COLOR = new Color(135, 206, 250);  // Light Sky Blue
    private final Color ACCENT_COLOR = new Color(144, 238, 144);     // Light Green
    private final Color WARNING_COLOR = new Color(255, 182, 193);    // Light Red
    private final Color BG_COLOR = new Color(245, 245, 245);         // Light Gray
    private final Color CARD_COLOR = Color.WHITE;
    private final Color LIGHT_PURPLE = new Color(216, 191, 216);     // Light Purple
    private final Color LIGHT_ORANGE = new Color(255, 218, 185);     // Light Orange
    private final Color LIGHT_YELLOW = new Color(255, 255, 224);     // Light Yellow

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new LibraryGUI().createAndShowGUI();
        });
    }

    private void createAndShowGUI() {
        frame = new JFrame("Library Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);

        // Add sample data
        addSampleData();

        createMenuBar();
        showDashboardPanel();

        frame.setVisible(true);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(PRIMARY_COLOR);
        menuBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // Books Menu
        JMenu bookMenu = createStyledMenu("Books");
        JMenuItem addBookItem = createStyledMenuItem("Add Book");
        JMenuItem viewBooksItem = createStyledMenuItem("View Books");
        JMenuItem buyBookItem = createStyledMenuItem("Buy Book");
        JMenuItem sellBookItem = createStyledMenuItem("Sell Book");

        bookMenu.add(addBookItem);
        bookMenu.add(viewBooksItem);
        bookMenu.add(buyBookItem);
        bookMenu.add(sellBookItem);

        // Members Menu
        JMenu memberMenu = createStyledMenu("Members");
        JMenuItem addMemberItem = createStyledMenuItem("Add Member");
        JMenuItem viewMembersItem = createStyledMenuItem("View Members");
        JMenuItem subscriptionItem = createStyledMenuItem("Manage Subscription");

        memberMenu.add(addMemberItem);
        memberMenu.add(viewMembersItem);
        memberMenu.add(subscriptionItem);

        // Transactions Menu
        JMenu transactionMenu = createStyledMenu("Transactions");
        JMenuItem issueBookItem = createStyledMenuItem("Issue Book");
        JMenuItem returnBookItem = createStyledMenuItem("Return Book");
        JMenuItem viewTransactionsItem = createStyledMenuItem("View Transactions");

        transactionMenu.add(issueBookItem);
        transactionMenu.add(returnBookItem);
        transactionMenu.add(viewTransactionsItem);

        // Dashboard Menu
        JMenu dashboardMenu = createStyledMenu("Dashboard");
        JMenuItem dashboardItem = createStyledMenuItem("Dashboard");
        dashboardMenu.add(dashboardItem);

        menuBar.add(dashboardMenu);
        menuBar.add(bookMenu);
        menuBar.add(memberMenu);
        menuBar.add(transactionMenu);

        frame.setJMenuBar(menuBar);

        // Add action listeners
        dashboardItem.addActionListener(e -> showDashboardPanel());
        addBookItem.addActionListener(e -> showAddBookPanel());
        viewBooksItem.addActionListener(e -> showBooksPanel());
        buyBookItem.addActionListener(e -> showBuyBookPanel());
        sellBookItem.addActionListener(e -> showSellBookPanel());

        addMemberItem.addActionListener(e -> showAddMemberPanel());
        viewMembersItem.addActionListener(e -> showMembersPanel());
        subscriptionItem.addActionListener(e -> showSubscriptionPanel());

        issueBookItem.addActionListener(e -> showIssueBookPanel());
        returnBookItem.addActionListener(e -> showReturnBookPanel());
        viewTransactionsItem.addActionListener(e -> showTransactionsPanel());
    }

    private JMenu createStyledMenu(String text) {
        JMenu menu = new JMenu(text);
        menu.setForeground(Color.BLACK); // BLACK TEXT
        menu.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return menu;
    }

    private JMenuItem createStyledMenuItem(String text) {
        JMenuItem item = new JMenuItem(text);
        item.setForeground(Color.BLACK); // BLACK TEXT
        item.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        item.setBackground(Color.WHITE);
        item.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        return item;
    }

    private void showDashboardPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = createHeaderPanel("Library Dashboard");

        // Stats Cards
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        statsPanel.setBackground(BG_COLOR);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Calculate stats
        int totalBooksCount = 0;
        int availableBooksCount = 0;
        double totalBookValue = 0;

        for (Book book : books) {
            totalBooksCount += book.getQuantity();
            if (book.isAvailable()) {
                availableBooksCount += book.getQuantity();
            }
            totalBookValue += book.getPrice() * book.getQuantity();
        }

        long activeTransactions = 0;
        for (Transaction t : transactions) {
            if (t.getStatus().equals("ISSUED")) {
                activeTransactions++;
            }
        }

        long premiumMembers = 0;
        for (Member m : members) {
            if (m.getSubscriptionType().equals("PREMIUM")) {
                premiumMembers++;
            }
        }

        // Create stat cards
        statsPanel.add(createStatCard("Total Books", String.valueOf(totalBooksCount), PRIMARY_COLOR));
        statsPanel.add(createStatCard("Available Books", String.valueOf(availableBooksCount), ACCENT_COLOR));
        statsPanel.add(createStatCard("Total Value", "$" + String.format("%.2f", totalBookValue), LIGHT_PURPLE));
        statsPanel.add(createStatCard("Total Members", String.valueOf(members.size()), LIGHT_YELLOW));
        statsPanel.add(createStatCard("Active Issues", String.valueOf(activeTransactions), WARNING_COLOR));
        statsPanel.add(createStatCard("Premium Members", String.valueOf(premiumMembers), LIGHT_ORANGE));

        // Quick Actions Panel - BLACK TEXT on light colors
        JPanel quickActionsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        quickActionsPanel.setBackground(BG_COLOR);
        quickActionsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Quick Actions"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        // Using LIGHT colors with BLACK TEXT
        quickActionsPanel.add(createQuickActionButton("Issue Book", PRIMARY_COLOR, e -> showIssueBookPanel()));
        quickActionsPanel.add(createQuickActionButton("Add Book", ACCENT_COLOR, e -> showAddBookPanel()));
        quickActionsPanel.add(createQuickActionButton("Add Member", LIGHT_PURPLE, e -> showAddMemberPanel()));
        quickActionsPanel.add(createQuickActionButton("Sell Book", LIGHT_ORANGE, e -> showSellBookPanel()));

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(statsPanel, BorderLayout.CENTER);
        mainPanel.add(quickActionsPanel, BorderLayout.SOUTH);

        updateContent(mainPanel);
    }

    private JPanel createHeaderPanel(String title) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.BLACK); // BLACK TEXT

        JLabel dateLabel = new JLabel(new Date().toString());
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        dateLabel.setForeground(Color.BLACK); // BLACK TEXT

        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(dateLabel, BorderLayout.EAST);

        return panel;
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.brighter(), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        card.setPreferredSize(new Dimension(200, 120));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(Color.BLACK); // BLACK TEXT

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(Color.BLACK); // BLACK TEXT

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private JButton createQuickActionButton(String text, Color color, ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.BLACK); // BLACK TEXT
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(action);

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(color.darker());
                button.setForeground(Color.BLACK); // BLACK TEXT on hover
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(color);
                button.setForeground(Color.BLACK); // BLACK TEXT
            }
        });

        return button;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK); // BLACK TEXT
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bgColor.darker(), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(bgColor.darker());
                button.setForeground(Color.BLACK); // BLACK TEXT on hover
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(bgColor);
                button.setForeground(Color.BLACK); // BLACK TEXT
            }
        });

        return button;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(Color.BLACK); // BLACK TEXT
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }

    private JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setForeground(Color.BLACK); // BLACK TEXT
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return combo;
    }

    private void showAddBookPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Add New Book"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Book ID
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(idLabel, gbc);
        gbc.gridx = 1;
        JTextField idField = createStyledTextField();
        formPanel.add(idField, gbc);

        // Title
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(titleLabel, gbc);
        gbc.gridx = 1;
        JTextField titleField = createStyledTextField();
        formPanel.add(titleField, gbc);

        // Author
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(authorLabel, gbc);
        gbc.gridx = 1;
        JTextField authorField = createStyledTextField();
        formPanel.add(authorField, gbc);

        // ISBN
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel isbnLabel = new JLabel("ISBN:");
        isbnLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(isbnLabel, gbc);
        gbc.gridx = 1;
        JTextField isbnField = createStyledTextField();
        formPanel.add(isbnField, gbc);

        // Price
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(priceLabel, gbc);
        gbc.gridx = 1;
        JTextField priceField = createStyledTextField();
        formPanel.add(priceField, gbc);

        // Quantity
        gbc.gridx = 0; gbc.gridy = 5;
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(quantityLabel, gbc);
        gbc.gridx = 1;
        JTextField quantityField = createStyledTextField();
        quantityField.setText("1");
        formPanel.add(quantityField, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton addButton = createStyledButton("Add Book", ACCENT_COLOR);
        JButton backButton = createStyledButton("Back", Color.LIGHT_GRAY);

        addButton.addActionListener(e -> {
            try {
                String id = idField.getText();
                String title = titleField.getText();
                String author = authorField.getText();
                String isbn = isbnField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                if (!id.isEmpty() && !title.isEmpty() && quantity > 0) {
                    books.add(new Book(id, title, author, isbn, price, quantity, price));
                    JOptionPane.showMessageDialog(frame,
                            "Book added successfully!\n" +
                                    "Title: " + title + "\n" +
                                    "Quantity: " + quantity,
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    showDashboardPanel();
                } else {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields correctly!",
                            "Warning", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid number format!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showDashboardPanel());

        buttonPanel.add(addButton);
        buttonPanel.add(backButton);
        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        updateContent(panel);
    }

    private void showBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Book Inventory"), BorderLayout.NORTH);

        // Table data
        String[] columns = {"ID", "Title", "Author", "ISBN", "Price", "Quantity", "Status"};
        Object[][] data = new Object[books.size()][7];

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            data[i][0] = book.getId();
            data[i][1] = book.getTitle();
            data[i][2] = book.getAuthor();
            data[i][3] = book.getIsbn();
            data[i][4] = "$" + String.format("%.2f", book.getPrice());
            data[i][5] = book.getQuantity();
            data[i][6] = book.isAvailable() ? "Available" : "Out of Stock";
        }

        JTable table = new JTable(data, columns);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(Color.BLACK); // BLACK TEXT for all rows
        table.setBackground(Color.WHITE);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(PRIMARY_COLOR);
        table.getTableHeader().setForeground(Color.BLACK); // BLACK TEXT for header

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));

        JButton backButton = createStyledButton("Back to Dashboard", Color.LIGHT_GRAY);
        backButton.addActionListener(e -> showDashboardPanel());

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(backButton, BorderLayout.SOUTH);

        updateContent(panel);
    }

    private void showBuyBookPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Buy Books"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LIGHT_YELLOW, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(idLabel, gbc);
        gbc.gridx = 1;
        JTextField idField = createStyledTextField();
        formPanel.add(idField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(quantityLabel, gbc);
        gbc.gridx = 1;
        JTextField quantityField = createStyledTextField();
        formPanel.add(quantityField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel priceLabel = new JLabel("Purchase Price (per book):");
        priceLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(priceLabel, gbc);
        gbc.gridx = 1;
        JTextField priceField = createStyledTextField();
        formPanel.add(priceField, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton buyButton = createStyledButton("Buy Books", LIGHT_YELLOW);
        JButton backButton = createStyledButton("Back", Color.LIGHT_GRAY);

        buyButton.addActionListener(e -> {
            try {
                String id = idField.getText();
                int quantity = Integer.parseInt(quantityField.getText());
                double purchasePrice = Double.parseDouble(priceField.getText());

                if (!id.isEmpty() && quantity > 0 && purchasePrice > 0) {
                    Book existingBook = findBookById(id);

                    if (existingBook != null) {
                        existingBook.addQuantity(quantity);
                        existingBook.setPurchasePrice(purchasePrice);
                        JOptionPane.showMessageDialog(frame,
                                "Purchase successful!\n" +
                                        "Added " + quantity + " copies to inventory\n" +
                                        "Total quantity now: " + existingBook.getQuantity(),
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                        showDashboardPanel();
                    } else {
                        showAddBookForPurchase(id, quantity, purchasePrice);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields correctly!",
                            "Warning", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input format!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showDashboardPanel());

        buttonPanel.add(buyButton);
        buttonPanel.add(backButton);
        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        updateContent(panel);
    }

    private void showAddBookForPurchase(String id, int quantity, double purchasePrice) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Add New Book from Purchase"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LIGHT_YELLOW, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(idLabel, gbc);
        gbc.gridx = 1;
        JTextField idField = new JTextField(id);
        idField.setEditable(false);
        idField.setForeground(Color.BLACK); // BLACK TEXT
        idField.setBackground(new Color(240, 240, 240));
        idField.setFont(new Font("Segoe UI", Font.BOLD, 14));
        idField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(idField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(titleLabel, gbc);
        gbc.gridx = 1;
        JTextField titleField = createStyledTextField();
        formPanel.add(titleField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(authorLabel, gbc);
        gbc.gridx = 1;
        JTextField authorField = createStyledTextField();
        formPanel.add(authorField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel isbnLabel = new JLabel("ISBN:");
        isbnLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(isbnLabel, gbc);
        gbc.gridx = 1;
        JTextField isbnField = createStyledTextField();
        formPanel.add(isbnField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        JLabel priceLabel = new JLabel("Selling Price:");
        priceLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(priceLabel, gbc);
        gbc.gridx = 1;
        JTextField priceField = createStyledTextField();
        formPanel.add(priceField, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(qtyLabel, gbc);
        gbc.gridx = 1;
        JTextField qtyField = new JTextField(String.valueOf(quantity));
        qtyField.setForeground(Color.BLACK); // BLACK TEXT
        qtyField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(qtyField, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton addButton = createStyledButton("Add to Inventory", ACCENT_COLOR);
        JButton cancelButton = createStyledButton("Cancel", Color.LIGHT_GRAY);

        addButton.addActionListener(e -> {
            try {
                String title = titleField.getText();
                String author = authorField.getText();
                String isbn = isbnField.getText();
                double sellingPrice = Double.parseDouble(priceField.getText());
                int qty = Integer.parseInt(qtyField.getText());

                if (!title.isEmpty() && !author.isEmpty()) {
                    books.add(new Book(id, title, author, isbn, sellingPrice, qty, purchasePrice));
                    JOptionPane.showMessageDialog(frame,
                            "Book added to inventory!\n" +
                                    "Title: " + title + "\n" +
                                    "Quantity: " + qty,
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    showDashboardPanel();
                } else {
                    JOptionPane.showMessageDialog(frame, "Please fill title and author!",
                            "Warning", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid price or quantity!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> showDashboardPanel());

        buttonPanel.add(addButton);
        buttonPanel.add(cancelButton);
        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        updateContent(panel);
    }

    private void showSellBookPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Sell Book"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LIGHT_ORANGE, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel bookLabel = new JLabel("Select Book:");
        bookLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(bookLabel, gbc);
        gbc.gridx = 1;
        JComboBox<String> bookCombo = new JComboBox<>();
        for (Book book : books) {
            if (book.isAvailable() && book.getQuantity() > 0) {
                bookCombo.addItem(book.getId() + " - " + book.getTitle() + " (Qty: " + book.getQuantity() + ", Price: $" + book.getPrice() + ")");
            }
        }
        bookCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bookCombo.setForeground(Color.BLACK); // BLACK TEXT
        bookCombo.setBackground(Color.WHITE);
        bookCombo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(bookCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel quantityLabel = new JLabel("Quantity to Sell:");
        quantityLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(quantityLabel, gbc);
        gbc.gridx = 1;
        JTextField quantityField = createStyledTextField();
        quantityField.setText("1");
        formPanel.add(quantityField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel customerLabel = new JLabel("Customer Name:");
        customerLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(customerLabel, gbc);
        gbc.gridx = 1;
        JTextField customerField = createStyledTextField();
        formPanel.add(customerField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel priceLabel = new JLabel("Selling Price (per book):");
        priceLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(priceLabel, gbc);
        gbc.gridx = 1;
        JTextField priceField = createStyledTextField();
        formPanel.add(priceField, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton sellButton = createStyledButton("Sell Book", LIGHT_ORANGE);
        JButton backButton = createStyledButton("Back", Color.LIGHT_GRAY);

        sellButton.addActionListener(e -> {
            try {
                String selected = (String) bookCombo.getSelectedItem();
                int quantity = Integer.parseInt(quantityField.getText());
                String customer = customerField.getText();
                double sellingPrice = Double.parseDouble(priceField.getText());

                if (selected != null && !customer.isEmpty() && quantity > 0) {
                    String bookId = selected.split(" - ")[0];
                    Book book = findBookById(bookId);

                    if (book != null && book.getQuantity() >= quantity) {
                        if (book.removeQuantity(quantity)) {
                            double totalAmount = sellingPrice * quantity;
                            transactions.add(new Transaction(
                                    "T" + (transactions.size() + 1),
                                    bookId,
                                    "SALE",
                                    customer,
                                    new Date(),
                                    null,
                                    totalAmount
                            ));
                            JOptionPane.showMessageDialog(frame,
                                    "Sale successful!\n" +
                                            "Sold " + quantity + " copy(ies) of '" + book.getTitle() + "'\n" +
                                            "To: " + customer + "\n" +
                                            "Total: $" + totalAmount + "\n" +
                                            "Remaining stock: " + book.getQuantity(),
                                    "Success",
                                    JOptionPane.INFORMATION_MESSAGE);
                            showDashboardPanel();
                        }
                    } else {
                        JOptionPane.showMessageDialog(frame, "Not enough stock available!",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields correctly!",
                            "Warning", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error processing sale!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showDashboardPanel());

        buttonPanel.add(sellButton);
        buttonPanel.add(backButton);
        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        updateContent(panel);
    }

    private void showAddMemberPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Add New Member"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LIGHT_PURPLE, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] fieldLabels = {"Member ID:", "Name:", "Email:", "Phone:"};
        JTextField[] textFields = new JTextField[fieldLabels.length];

        for (int i = 0; i < fieldLabels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            JLabel label = new JLabel(fieldLabels[i]);
            label.setForeground(Color.BLACK); // BLACK TEXT
            formPanel.add(label, gbc);
            gbc.gridx = 1;
            textFields[i] = createStyledTextField();
            formPanel.add(textFields[i], gbc);
        }

        gbc.gridx = 0; gbc.gridy = fieldLabels.length;
        JLabel typeLabel = new JLabel("Subscription Type:");
        typeLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(typeLabel, gbc);
        gbc.gridx = 1;
        String[] types = {"REGULAR", "PREMIUM", "STUDENT"};
        JComboBox<String> typeCombo = createStyledComboBox(types);
        formPanel.add(typeCombo, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = fieldLabels.length + 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton addButton = createStyledButton("Add Member", LIGHT_PURPLE);
        JButton backButton = createStyledButton("Back", Color.LIGHT_GRAY);

        addButton.addActionListener(e -> {
            String id = textFields[0].getText();
            String name = textFields[1].getText();
            String email = textFields[2].getText();
            String phone = textFields[3].getText();
            String type = (String) typeCombo.getSelectedItem();

            if (!id.isEmpty() && !name.isEmpty()) {
                members.add(new Member(id, name, email, phone, type));
                JOptionPane.showMessageDialog(frame,
                        "Member added successfully!\n" +
                                "Name: " + name + "\n" +
                                "Subscription: " + type,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                showDashboardPanel();
            } else {
                JOptionPane.showMessageDialog(frame, "Please fill all required fields!",
                        "Warning", JOptionPane.WARNING_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showDashboardPanel());

        buttonPanel.add(addButton);
        buttonPanel.add(backButton);
        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        updateContent(panel);
    }

    private void showMembersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Members"), BorderLayout.NORTH);

        String[] columns = {"ID", "Name", "Email", "Phone", "Subscription Type", "Status"};
        Object[][] data = new Object[members.size()][6];

        for (int i = 0; i < members.size(); i++) {
            Member member = members.get(i);
            data[i][0] = member.getId();
            data[i][1] = member.getName();
            data[i][2] = member.getEmail();
            data[i][3] = member.getPhone();
            data[i][4] = member.getSubscriptionType();
            data[i][5] = member.isActive() ? "Active" : "Inactive";
        }

        JTable table = new JTable(data, columns);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(Color.BLACK); // BLACK TEXT for all rows
        table.setBackground(Color.WHITE);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(PRIMARY_COLOR);
        table.getTableHeader().setForeground(Color.BLACK); // BLACK TEXT for header

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));

        JButton backButton = createStyledButton("Back to Dashboard", Color.LIGHT_GRAY);
        backButton.addActionListener(e -> showDashboardPanel());

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(backButton, BorderLayout.SOUTH);

        updateContent(panel);
    }

    private void showSubscriptionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Manage Subscription"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SECONDARY_COLOR, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel memberLabel = new JLabel("Select Member:");
        memberLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(memberLabel, gbc);
        gbc.gridx = 1;
        JComboBox<String> memberCombo = new JComboBox<>();
        for (Member member : members) {
            memberCombo.addItem(member.getId() + " - " + member.getName());
        }
        memberCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        memberCombo.setForeground(Color.BLACK); // BLACK TEXT
        memberCombo.setBackground(Color.WHITE);
        memberCombo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(memberCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel typeLabel = new JLabel("Subscription Type:");
        typeLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(typeLabel, gbc);
        gbc.gridx = 1;
        String[] types = {"REGULAR", "PREMIUM", "STUDENT"};
        JComboBox<String> typeCombo = createStyledComboBox(types);
        formPanel.add(typeCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel durationLabel = new JLabel("Duration (months):");
        durationLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(durationLabel, gbc);
        gbc.gridx = 1;
        JTextField durationField = createStyledTextField();
        formPanel.add(durationField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel feeLabel = new JLabel("Fee:");
        feeLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(feeLabel, gbc);
        gbc.gridx = 1;
        JTextField feeField = createStyledTextField();
        formPanel.add(feeField, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton updateButton = createStyledButton("Update Subscription", PRIMARY_COLOR);
        JButton renewButton = createStyledButton("Renew Subscription", ACCENT_COLOR);
        JButton backButton = createStyledButton("Back", Color.LIGHT_GRAY);

        updateButton.addActionListener(e -> {
            String selected = (String) memberCombo.getSelectedItem();
            String type = (String) typeCombo.getSelectedItem();

            if (selected != null) {
                String memberId = selected.split(" - ")[0];
                Member member = findMemberById(memberId);

                if (member != null) {
                    member.setSubscriptionType(type);
                    JOptionPane.showMessageDialog(frame,
                            "Subscription updated to " + type + " for " + member.getName(),
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        renewButton.addActionListener(e -> {
            try {
                String selected = (String) memberCombo.getSelectedItem();
                int duration = Integer.parseInt(durationField.getText());
                double fee = Double.parseDouble(feeField.getText());

                if (selected != null && duration > 0) {
                    String memberId = selected.split(" - ")[0];
                    Member member = findMemberById(memberId);

                    if (member != null) {
                        member.setActive(true);
                        JOptionPane.showMessageDialog(frame,
                                "Subscription renewed for " + duration + " months\n" +
                                        "Fee: $" + fee + "\n" +
                                        "Member: " + member.getName(),
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showDashboardPanel());

        buttonPanel.add(updateButton);
        buttonPanel.add(renewButton);
        buttonPanel.add(backButton);
        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        updateContent(panel);
    }

    private void showIssueBookPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Issue Book"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ACCENT_COLOR, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel bookLabel = new JLabel("Select Book:");
        bookLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(bookLabel, gbc);
        gbc.gridx = 1;
        JComboBox<String> bookCombo = new JComboBox<>();
        for (Book book : books) {
            if (book.isAvailable() && book.getQuantity() > 0) {
                bookCombo.addItem(book.getId() + " - " + book.getTitle() + " (Qty: " + book.getQuantity() + ")");
            }
        }
        bookCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bookCombo.setForeground(Color.BLACK); // BLACK TEXT
        bookCombo.setBackground(Color.WHITE);
        bookCombo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(bookCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel memberLabel = new JLabel("Select Member:");
        memberLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(memberLabel, gbc);
        gbc.gridx = 1;
        JComboBox<String> memberCombo = new JComboBox<>();
        for (Member member : members) {
            if (member.isActive()) {
                memberCombo.addItem(member.getId() + " - " + member.getName());
            }
        }
        memberCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        memberCombo.setForeground(Color.BLACK); // BLACK TEXT
        memberCombo.setBackground(Color.WHITE);
        memberCombo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(memberCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel dueLabel = new JLabel("Due Days:");
        dueLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(dueLabel, gbc);
        gbc.gridx = 1;
        JTextField dueDaysField = createStyledTextField();
        dueDaysField.setText("14");
        formPanel.add(dueDaysField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel quantityLabel = new JLabel("Quantity to Issue:");
        quantityLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(quantityLabel, gbc);
        gbc.gridx = 1;
        JTextField quantityField = createStyledTextField();
        quantityField.setText("1");
        formPanel.add(quantityField, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton issueButton = createStyledButton("Issue Book", ACCENT_COLOR);
        JButton backButton = createStyledButton("Back", Color.LIGHT_GRAY);

        issueButton.addActionListener(e -> {
            try {
                String bookSelected = (String) bookCombo.getSelectedItem();
                String memberSelected = (String) memberCombo.getSelectedItem();
                int dueDays = Integer.parseInt(dueDaysField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                if (bookSelected != null && memberSelected != null && dueDays > 0 && quantity > 0) {
                    String bookId = bookSelected.split(" - ")[0];
                    String memberId = memberSelected.split(" - ")[0];

                    Book book = findBookById(bookId);
                    Member member = findMemberById(memberId);

                    if (book != null && member != null && book.getQuantity() >= quantity) {
                        if (book.removeQuantity(quantity)) {
                            Date issueDate = new Date();
                            Date dueDate = new Date(issueDate.getTime() + (dueDays * 24L * 60 * 60 * 1000));

                            for (int i = 0; i < quantity; i++) {
                                transactions.add(new Transaction(
                                        "T" + (transactions.size() + 1),
                                        bookId,
                                        memberId,
                                        issueDate,
                                        dueDate,
                                        "ISSUED"
                                ));
                            }

                            JOptionPane.showMessageDialog(frame,
                                    quantity + " book(s) issued successfully!\n" +
                                            "Book: " + book.getTitle() + "\n" +
                                            "To: " + member.getName() + "\n" +
                                            "Due Date: " + dueDate + "\n" +
                                            "Remaining quantity: " + book.getQuantity(),
                                    "Success",
                                    JOptionPane.INFORMATION_MESSAGE);
                            showDashboardPanel();
                        }
                    } else {
                        JOptionPane.showMessageDialog(frame, "Not enough books available in stock!",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select book and member!",
                            "Warning", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error issuing book!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showDashboardPanel());

        buttonPanel.add(issueButton);
        buttonPanel.add(backButton);
        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        updateContent(panel);
    }

    private void showReturnBookPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Return Book"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(144, 238, 144), 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel transLabel = new JLabel("Select Transaction:");
        transLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(transLabel, gbc);
        gbc.gridx = 1;
        JComboBox<String> transactionCombo = new JComboBox<>();
        for (Transaction t : transactions) {
            if (t.getStatus().equals("ISSUED")) {
                Book book = findBookById(t.getBookId());
                if (book != null) {
                    transactionCombo.addItem(t.getId() + " - Book: " + book.getTitle());
                }
            }
        }
        transactionCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        transactionCombo.setForeground(Color.BLACK); // BLACK TEXT
        transactionCombo.setBackground(Color.WHITE);
        transactionCombo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(transactionCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel quantityLabel = new JLabel("Quantity to Return:");
        quantityLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(quantityLabel, gbc);
        gbc.gridx = 1;
        JTextField quantityField = createStyledTextField();
        quantityField.setText("1");
        formPanel.add(quantityField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel conditionLabel = new JLabel("Condition:");
        conditionLabel.setForeground(Color.BLACK); // BLACK TEXT
        formPanel.add(conditionLabel, gbc);
        gbc.gridx = 1;
        String[] conditions = {"GOOD", "DAMAGED", "LOST"};
        JComboBox<String> conditionCombo = createStyledComboBox(conditions);
        formPanel.add(conditionCombo, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(CARD_COLOR);

        JButton returnButton = createStyledButton("Return Book", new Color(144, 238, 144));
        JButton backButton = createStyledButton("Back", Color.LIGHT_GRAY);

        returnButton.addActionListener(e -> {
            try {
                String selected = (String) transactionCombo.getSelectedItem();
                int quantity = Integer.parseInt(quantityField.getText());
                String condition = (String) conditionCombo.getSelectedItem();

                if (selected != null && quantity > 0) {
                    String transactionId = selected.split(" - ")[0];
                    Transaction transaction = findTransactionById(transactionId);

                    if (transaction != null) {
                        transaction.setStatus("RETURNED");
                        Book book = findBookById(transaction.getBookId());

                        if (book != null) {
                            book.addQuantity(quantity);

                            if (condition.equals("DAMAGED")) {
                                JOptionPane.showMessageDialog(frame,
                                        quantity + " book(s) returned with damage. Fine may apply.\n" +
                                                "New quantity: " + book.getQuantity(),
                                        "Warning",
                                        JOptionPane.WARNING_MESSAGE);
                            } else if (condition.equals("LOST")) {
                                JOptionPane.showMessageDialog(frame,
                                        quantity + " book(s) marked as lost. Replacement cost: $" + (book.getPrice() * quantity),
                                        "Warning",
                                        JOptionPane.WARNING_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(frame,
                                        quantity + " book(s) returned successfully!\n" +
                                                "New quantity: " + book.getQuantity(),
                                        "Success",
                                        JOptionPane.INFORMATION_MESSAGE);
                            }
                            showDashboardPanel();
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a transaction!",
                            "Warning", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid quantity!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showDashboardPanel());

        buttonPanel.add(returnButton);
        buttonPanel.add(backButton);
        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        updateContent(panel);
    }

    private void showTransactionsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createHeaderPanel("Transactions"), BorderLayout.NORTH);

        String[] columns = {"ID", "Book ID", "Member ID", "Type", "Issue Date", "Due Date", "Status"};
        Object[][] data = new Object[transactions.size()][7];

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            data[i][0] = t.getId();
            data[i][1] = t.getBookId();
            data[i][2] = t.getMemberId();
            data[i][3] = t.getType();
            data[i][4] = t.getIssueDate();
            data[i][5] = t.getDueDate();
            data[i][6] = t.getStatus();
        }

        JTable table = new JTable(data, columns);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(Color.BLACK); // BLACK TEXT for all rows
        table.setBackground(Color.WHITE);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(PRIMARY_COLOR);
        table.getTableHeader().setForeground(Color.BLACK); // BLACK TEXT for header

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));

        JButton backButton = createStyledButton("Back to Dashboard", Color.LIGHT_GRAY);
        backButton.addActionListener(e -> showDashboardPanel());

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(backButton, BorderLayout.SOUTH);

        updateContent(panel);
    }

    private void updateContent(JPanel newPanel) {
        frame.getContentPane().removeAll();
        frame.getContentPane().add(newPanel);
        frame.revalidate();
        frame.repaint();
    }

    private Book findBookById(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    private Member findMemberById(String id) {
        for (Member member : members) {
            if (member.getId().equals(id)) {
                return member;
            }
        }
        return null;
    }

    private Transaction findTransactionById(String id) {
        for (Transaction t : transactions) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    private void addSampleData() {
        // Add sample books with quantity
        books.add(new Book("B001", "Java Programming", "John Doe", "9780134685991", 49.99, 5, 35.00));
        books.add(new Book("B002", "Data Structures", "Jane Smith", "9780132576273", 59.99, 3, 45.00));
        books.add(new Book("B003", "OOP Concepts", "Bob Johnson", "9780321714114", 44.99, 2, 32.00));
        books.add(new Book("B004", "Clean Code", "Robert Martin", "9780132350884", 54.99, 4, 40.00));
        books.add(new Book("B005", "Design Patterns", "Erich Gamma", "9780201633610", 64.99, 1, 50.00));

        // Add sample members
        members.add(new Member("M001", "Alice Brown", "alice@email.com", "1234567890", "PREMIUM"));
        members.add(new Member("M002", "Charlie Davis", "charlie@email.com", "0987654321", "STUDENT"));
        members.add(new Member("M003", "Emma Wilson", "emma@email.com", "1122334455", "REGULAR"));
        members.add(new Member("M004", "David Miller", "david@email.com", "6677889900", "PREMIUM"));

        // Add sample transaction
        transactions.add(new Transaction("T001", "B001", "M001", new Date(),
                new Date(new Date().getTime() + 14 * 24 * 60 * 60 * 1000L), "ISSUED"));
        findBookById("B001").removeQuantity(1);
    }
}