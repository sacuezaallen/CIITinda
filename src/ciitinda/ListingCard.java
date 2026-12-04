/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciitinda;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.ImageIcon;

/**
 *
 * @author Allen
 */

public class ListingCard extends JPanel {

    // Colors you can tweak later
    private static final Color CARD_BG = Color.WHITE;
    private static final Color CARD_BORDER = new Color(90, 90, 90);
    private static final Color PHOTO_BG = new Color(135, 175, 225);
    private static final Color TITLE_COLOR = new Color(80, 100, 170);
    private static final Color PRICE_COLOR = new Color(60, 90, 180);

    public ListingCard(Listing l) {
        this(l, true);
    }

    // clickableSeller = false is used inside the seller's own profile window
    public ListingCard(Listing l, boolean clickableSeller) {
        setLayout(new BorderLayout(12, 0));
        setBackground(CARD_BG);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CARD_BORDER, 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));

        // Right: the details, stacked top to bottom
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel lblTitle = new JLabel(l.getTitle());
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 16f));
        lblTitle.setForeground(TITLE_COLOR);
        addLine(info, lblTitle);

        // Seller (clickable) + category on one row
        JPanel sellerRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        sellerRow.setOpaque(false);

        JLabel lblSeller = new JLabel("@" + l.getOwnerUsername());
        if (clickableSeller) {
            lblSeller.setText("<html><u>@" + l.getOwnerUsername() + "</u></html>");
            lblSeller.setForeground(TITLE_COLOR);
            lblSeller.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            lblSeller.setToolTipText("View profile");
            lblSeller.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    openSellerProfile(l.getOwnerUsername());
                }
            });
        }
        sellerRow.add(lblSeller);
        sellerRow.add(new JLabel("  |  " + l.getCategory()));
        sellerRow.setMaximumSize(sellerRow.getPreferredSize());
        addLine(info, sellerRow);

        if (!l.getDescription().isEmpty()) {
            JLabel lblDesc = new JLabel(shorten(l.getDescription(), 80));
            lblDesc.setForeground(Color.DARK_GRAY);
            addLine(info, lblDesc);
        }

        info.add(Box.createVerticalStrut(8));   // spacing after the description

        String statusText = l.isAvailable() ? "Available" : "Sold Out";
        if (l.getQuantity() >= 0) {
            statusText += "  |  " + l.getQuantity() + " left";
        }
        JLabel lblStatus = new JLabel(statusText);
        lblStatus.setForeground(l.isAvailable() ? new Color(30, 130, 60) : new Color(190, 40, 40));
        addLine(info, lblStatus);

        String location = l.getBuilding();
        if (!l.getSpot().isEmpty()) {
            location = l.getSpot() + " - " + l.getBuilding();
        }
        addLine(info, new JLabel(location));

        info.add(Box.createVerticalGlue());   // pushes the price to the bottom

        JLabel lblPrice = new JLabel("PHP " + String.format("%.2f", l.getPrice()));
        lblPrice.setFont(lblPrice.getFont().deriveFont(Font.BOLD, 18f));
        lblPrice.setForeground(PRICE_COLOR);
        addLine(info, lblPrice);

        add(info, BorderLayout.CENTER);
        
        JPanel photo = new JPanel(new BorderLayout());
        photo.setBackground(PHOTO_BG);
        photo.setPreferredSize(new Dimension(130, 130));
        ImageIcon icon = ImageHelper.toIcon(l.getPhoto(), 130, 130);
        if (icon != null) {
            photo.add(new JLabel(icon, JLabel.CENTER), BorderLayout.CENTER);
        }
        add(photo, BorderLayout.WEST);
    }

    // Opens the seller's profile window
    private void openSellerProfile(String username) {
        User seller = UserStore.findByUsername(username);
        if (seller == null) {
            return;
        }
        Window parent = SwingUtilities.getWindowAncestor(this);
        Frame frame = (parent instanceof Frame) ? (Frame) parent : null;
        SellerProfileDialog dialog = new SellerProfileDialog(frame, true, seller);
        dialog.setVisible(true);
    }

    // Fills a scroll pane with one card per listing (used by Home, Search, and the seller window)
    public static void showInScrollPane(JScrollPane scrollPane, ArrayList<Listing> list,
                                        boolean clickableSeller) {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(new Color(226, 226, 226));
        container.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        if (list.isEmpty()) {
            container.add(new JLabel("No listings found."));
        }
        for (Listing l : list) {
            container.add(new ListingCard(l, clickableSeller));
            container.add(Box.createVerticalStrut(8));   // gap between cards
        }

        scrollPane.setViewportView(container);
        scrollPane.setBorder(BorderFactory.createLineBorder(CARD_BORDER, 2));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
    }

    // Adds a component to the details panel, left-aligned
    private void addLine(JPanel info, JComponent component) {
        component.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(component);
    }

    // Cuts long descriptions so the card stays tidy
    private String shorten(String text, int max) {
        if (text.length() <= max) {
            return text;
        }
        return text.substring(0, max - 3) + "...";
    }

    // Stops one very wide card from forcing a horizontal scrollbar
    @Override
    public Dimension getPreferredSize() {
        Dimension d = super.getPreferredSize();
        return new Dimension(Math.min(d.width, 380), d.height);
    }
}