/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package ciitinda;

/**
 *
 * @author Allen
 */
public class CreateListingDialog extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CreateListingDialog.class.getName());

    
    public CreateListingDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }
    
    private User owner;

    public CreateListingDialog(java.awt.Frame parent, boolean modal, User owner) {
        super(parent, modal);
        initComponents();
        this.owner = owner;
        setLocationRelativeTo(parent);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtTitle = new javax.swing.JTextField();
        txtDescription = new javax.swing.JTextField();
        txtPrice = new javax.swing.JTextField();
        txtQuantity = new javax.swing.JTextField();
        txtSpot = new javax.swing.JTextField();
        cmbBuilding = new javax.swing.JComboBox<>();
        cmbCategory = new javax.swing.JComboBox<>();
        chkAvailable = new javax.swing.JCheckBox();
        btnSave = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        lblMessage = new javax.swing.JLabel();
        btnChoosePhoto = new javax.swing.JButton();
        lblPhotoName = new javax.swing.JLabel();
        randlbl = new javax.swing.JLabel();
        randlbl1 = new javax.swing.JLabel();
        randlbl2 = new javax.swing.JLabel();
        randlbl3 = new javax.swing.JLabel();
        randlbl4 = new javax.swing.JLabel();
        randlbl5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        txtTitle.addActionListener(this::txtTitleActionPerformed);

        txtDescription.addActionListener(this::txtDescriptionActionPerformed);

        cmbBuilding.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Interweave Building", "Glitch Tower" }));

        cmbCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Stickers", "Keychains", "Crochet", "Accessories", "Art", "Others" }));

        chkAvailable.setSelected(true);
        chkAvailable.setText("Available");

        btnSave.setText("Save");
        btnSave.addActionListener(this::btnSaveActionPerformed);

        btnCancel.setText("Cancel");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        lblMessage.setText("label for feedback message");

        btnChoosePhoto.setText("Choose Photo");
        btnChoosePhoto.addActionListener(this::btnChoosePhotoActionPerformed);

        lblPhotoName.setText("No Photo chosen");

        randlbl.setText("Price:");

        randlbl1.setText("Description:");

        randlbl2.setText("Quantity:");

        randlbl3.setText("Location:");

        randlbl4.setText("Building:");

        randlbl5.setText("Category:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(randlbl1)
                            .addComponent(randlbl)
                            .addComponent(randlbl2)
                            .addComponent(randlbl3)
                            .addComponent(randlbl4)
                            .addComponent(randlbl5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, 15, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtPrice, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnCancel, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnSave, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(chkAvailable, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtQuantity, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtSpot, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbBuilding, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbCategory, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblMessage, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(lblPhotoName)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnChoosePhoto)
                            .addComponent(txtTitle))))
                .addGap(26, 26, 26))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(txtTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnChoosePhoto))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(lblPhotoName)))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(randlbl1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(randlbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(randlbl2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSpot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(randlbl3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbBuilding, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(randlbl4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(randlbl5))
                .addGap(18, 18, 18)
                .addComponent(chkAvailable)
                .addGap(18, 18, 18)
                .addComponent(btnSave)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCancel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblMessage)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTitleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTitleActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        String title = txtTitle.getText().trim();
        String description = txtDescription.getText().trim();
        String priceText = txtPrice.getText().trim();
        String qtyText = txtQuantity.getText().trim();

        if (title.isEmpty() || priceText.isEmpty()) {
            lblMessage.setText("Title and price are required.");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            lblMessage.setText("Price must be a number.");
            return;
        }

        int quantity = -1;  // -1 = not tracked
        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
            } catch (NumberFormatException e) {
                lblMessage.setText("Quantity must be a whole number.");
                return;
            }
        }

        Listing listing = new Listing(title, description, price,
                cmbCategory.getSelectedItem().toString(),
                quantity,
                chkAvailable.isSelected(),
                cmbBuilding.getSelectedItem().toString(),
                txtSpot.getText().trim(),
                owner.getUsername());
        
        byte[] photoBytes = existingPhoto;       
        if (chosenPhoto != null) { 
            byte[] converted = ImageHelper.toBytes(chosenPhoto);
            if (converted == null) {
                lblMessage.setText("Could not read that picture.");
                return;
            }
            photoBytes = converted;
        }
    listing.setPhoto(photoBytes);

        if (editing == null) {
            ListingStore.addListing(listing);  
        } else {
            listing.setId(editing.getId());     
            ListingStore.updateListing(listing);
        }
        dispose();
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void txtDescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDescriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDescriptionActionPerformed

    private void btnChoosePhotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChoosePhotoActionPerformed
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Images (jpg, png, gif)", "jpg", "jpeg", "png", "gif"));
        if (chooser.showOpenDialog(this) == javax.swing.JFileChooser.APPROVE_OPTION) {
            chosenPhoto = chooser.getSelectedFile();
            lblPhotoName.setText(chosenPhoto.getName());
        }
    }//GEN-LAST:event_btnChoosePhotoActionPerformed

    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                CreateListingDialog dialog = new CreateListingDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }
    
    private Listing editing;

    public CreateListingDialog(java.awt.Frame parent, boolean modal, User owner, Listing editing) {
        this(parent, modal, owner);
        this.editing = editing;
        setTitle("Edit Listing");
        txtTitle.setText(editing.getTitle());
        txtDescription.setText(editing.getDescription());
        txtPrice.setText(String.valueOf(editing.getPrice()));
        if (editing.getQuantity() >= 0) {
            txtQuantity.setText(String.valueOf(editing.getQuantity()));
        }
        
        txtSpot.setText(editing.getSpot());
        cmbCategory.setSelectedItem(editing.getCategory());
        cmbBuilding.setSelectedItem(editing.getBuilding());
        chkAvailable.setSelected(editing.isAvailable());
        
        existingPhoto = editing.getPhoto();
        lblPhotoName.setText(existingPhoto == null ? "No photo chosen"   
            : "Current photo kept");
    }

    private java.io.File chosenPhoto; 
    private byte[] existingPhoto = null;
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnChoosePhoto;
    private javax.swing.JButton btnSave;
    private javax.swing.JCheckBox chkAvailable;
    private javax.swing.JComboBox<String> cmbBuilding;
    private javax.swing.JComboBox<String> cmbCategory;
    private javax.swing.JLabel lblMessage;
    private javax.swing.JLabel lblPhotoName;
    private javax.swing.JLabel randlbl;
    private javax.swing.JLabel randlbl1;
    private javax.swing.JLabel randlbl2;
    private javax.swing.JLabel randlbl3;
    private javax.swing.JLabel randlbl4;
    private javax.swing.JLabel randlbl5;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtQuantity;
    private javax.swing.JTextField txtSpot;
    private javax.swing.JTextField txtTitle;
    // End of variables declaration//GEN-END:variables
}
