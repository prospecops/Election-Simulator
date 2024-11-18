// package gui;

// import javax.swing.*;
// import org.geotools.api.data.FileDataStore;
// import org.geotools.api.data.FileDataStoreFinder;
// import org.geotools.api.feature.simple.SimpleFeature;
// import org.geotools.data.simple.SimpleFeatureIterator;

// import java.awt.*;
// import java.awt.event.KeyAdapter;
// import java.awt.event.KeyEvent;
// import java.io.File;
// import java.util.ArrayList;
// import java.util.List;

// public class ConstituencyPanel {
//     private JPanel panel;
//     private JTextField searchField;
//     private DefaultListModel<String> constituencyListModel;
//     private JList<String> constituencyList;
//     private static final String SHAPE_FILE_PATH = "data/geospatial/FED_CA_2021_EN/FED_CA_2021_EN.SHP";

//     public ConstituencyPanel() {
//         panel = new JPanel(new BorderLayout());
//         JLabel label = new JLabel("Select Constituency", SwingConstants.CENTER);

//         searchField = new JTextField(20);
//         searchField.setToolTipText("Type to search for a constituency...");

//         constituencyListModel = new DefaultListModel<>();
//         List<String> constituencyNames = getConstituencyNames();
//         for (String name : constituencyNames) {
//             constituencyListModel.addElement(name);
//         }

//         constituencyList = new JList<>(constituencyListModel);
//         constituencyList.setVisibleRowCount(5);

//         JScrollPane scrollPane = new JScrollPane(constituencyList);
//         scrollPane.setPreferredSize(new Dimension(150, 80));

//         JButton selectButton = new JButton("Confirm Selection");
//         selectButton.addActionListener(e -> {
//             String selectedConstituency = constituencyList.getSelectedValue();
//             if (selectedConstituency != null) {
//                 JOptionPane.showMessageDialog(panel, "You selected: " + selectedConstituency);
//             } else {
//                 JOptionPane.showMessageDialog(panel, "Please select a constituency from the list.");
//             }
//         });

//         searchField.addKeyListener(new KeyAdapter() {
//             @Override
//             public void keyReleased(KeyEvent e) {
//                 filterConstituencyList();
//             }
//         });

//         panel.add(label, BorderLayout.NORTH);
//         panel.add(searchField, BorderLayout.NORTH);
//         panel.add(scrollPane, BorderLayout.CENTER);
//         panel.add(selectButton, BorderLayout.SOUTH);
//         panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
//     }

//     public JPanel getPanel() {
//         return panel;
//     }

//     private List<String> getConstituencyNames() {
//         List<String> names = new ArrayList<>();
//         try {
//             File shapeFile = new File(SHAPE_FILE_PATH);
//             FileDataStore store = FileDataStoreFinder.getDataStore(shapeFile);
//             var featureSource = store.getFeatureSource();

//             try (SimpleFeatureIterator iterator = featureSource.getFeatures().features()) {
//                 while (iterator.hasNext()) {
//                     SimpleFeature feature = iterator.next();
//                     String constituencyName = (String) feature.getAttribute("ED_NAMEE"); // Replace with the correct attribute name if needed
//                     names.add(constituencyName);
//                 }
//             }
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//         return names;
//     }

//     private void filterConstituencyList() {
//         String searchText = searchField.getText().trim().toLowerCase();
//         constituencyListModel.clear();
//         for (String name : getConstituencyNames()) {
//             if (name.toLowerCase().contains(searchText)) {
//                 constituencyListModel.addElement(name);
//             }
//         }
//     }
// }
