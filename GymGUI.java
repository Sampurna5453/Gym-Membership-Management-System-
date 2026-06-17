import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

public class GymGUI {
    private JFrame frame1;
    private JPanel panel1;
    private ArrayList<GymMember> memberList = new ArrayList<>();

    // Text fields
    private JTextField idField, nameField, locationField, phoneField, emailField,
    referralField, paidAmountField, removalReasonField, trainerNameField,
    activatememberIdField, deactivatememberIDField, upgradeplanField, regmarkattendaceField;

    // Combo boxes
    private JComboBox<String> dobYearComboBox, dobMonthComboBox, dobDayComboBox;
    private JComboBox<String> msYearComboBox, msMonthComboBox, msDayComboBox;
    private JComboBox<String> planComboBox;

    // Radio buttons
    private JRadioButton maleRadioButton, femaleRadioButton;

    public static void main(String[] args) {
        new GymGUI();
    }

    public GymGUI() 
    {
        frame1 = new JFrame("Gym GUI (Regular Member)");
        frame1.setBounds(400, 200, 760, 750);
        frame1.setResizable(true);
        frame1.setLayout(null);
        frame1.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        panel1 = new JPanel();
        panel1.setBounds(0, 0, 760, 750);
        panel1.setBackground(new Color(211, 211, 211));
        panel1.setLayout(null);
        panel1.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createEtchedBorder(),
        "Regular Member",
        TitledBorder.CENTER, TitledBorder.TOP, new Font("Arial", Font.BOLD, 18), Color.WHITE));

        Font font1 = new Font("Arial", Font.PLAIN, 15);
        Color fontcolor = Color.BLACK;


        // ID
        JLabel idLabel = new JLabel("ID:");
        idLabel.setBounds(30, 30, 100, 25);
        idLabel.setFont(font1);
        idLabel.setForeground(fontcolor);
        panel1.add(idLabel);

        idField = new JTextField();
        idField.setBounds(150, 30, 200, 25);
        panel1.add(idField);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(380, 30, 100, 25);
        nameLabel.setFont(font1);
        nameLabel.setForeground(fontcolor);
        panel1.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(500, 30, 200, 25);
        panel1.add(nameField);

        // Location
        JLabel locationLabel = new JLabel("Location:");
        locationLabel.setBounds(30, 70, 100, 25);
        locationLabel.setFont(font1);
        locationLabel.setForeground(fontcolor);
        panel1.add(locationLabel);

        locationField = new JTextField();
        locationField.setBounds(150, 70, 200, 25);
        panel1.add(locationField);

        // Phone
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(380, 70, 100, 25);
        phoneLabel.setFont(font1);
        phoneLabel.setForeground(fontcolor);
        panel1.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(500, 70, 200, 25);
        panel1.add(phoneField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 110, 100, 25);
        emailLabel.setFont(font1);
        emailLabel.setForeground(fontcolor);
        panel1.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 110, 200, 25);
        panel1.add(emailField);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(30, 150, 100, 25);
        genderLabel.setFont(font1);
        genderLabel.setForeground(fontcolor);
        panel1.add(genderLabel);

        maleRadioButton = new JRadioButton("Male");
        maleRadioButton.setBounds(150, 150, 100, 25);
        maleRadioButton.setForeground(fontcolor);
        panel1.add(maleRadioButton);

        femaleRadioButton = new JRadioButton("Female");
        femaleRadioButton.setBounds(250, 150, 100, 25);
        femaleRadioButton.setForeground(fontcolor);
        panel1.add(femaleRadioButton);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadioButton);
        genderGroup.add(femaleRadioButton);

        // DOB
        JLabel dobLabel = new JLabel("DOB:");
        dobLabel.setBounds(30, 190, 100, 25);
        dobLabel.setFont(font1);
        dobLabel.setForeground(fontcolor);
        panel1.add(dobLabel);

        String[] years = {"2000", "2001", "2002", "2003", "2004", "2005", "2006", "2005", 
                          "2004", "2003", "2002", "2001", "2000", "1999", "1998", "1997", "1996", "1995"};
        String[] months = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        String[] days = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", 
                         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
                         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};

        dobYearComboBox = new JComboBox<>(years);
        dobYearComboBox.setBounds(150, 190, 80, 25);
        panel1.add(dobYearComboBox);

        dobMonthComboBox = new JComboBox<>(months);
        dobMonthComboBox.setBounds(230, 190,80, 25);
        panel1.add(dobMonthComboBox);

        dobDayComboBox = new JComboBox<>(days);
        dobDayComboBox.setBounds(300, 190, 80, 25);
        panel1.add(dobDayComboBox);

        // Membership Start Date (MS)
        JLabel msLabel = new JLabel("Membership:");
        msLabel.setBounds(380, 110, 180, 25);
        msLabel.setFont(font1);
        msLabel.setForeground(fontcolor);
        panel1.add(msLabel);

        String[] msYears = {"2020", "2021", "2022", "2023", "2024"};
        String[] msMonths = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        String[] msDays = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", 
                           "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
                           "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};

        msYearComboBox = new JComboBox<>(msYears);
        msYearComboBox.setBounds(500, 110, 80, 25);
        panel1.add(msYearComboBox);

        msMonthComboBox = new JComboBox<>(msMonths);
        msMonthComboBox.setBounds(580, 110, 80, 25);
        panel1.add(msMonthComboBox);

        msDayComboBox = new JComboBox<>(msDays);
        msDayComboBox.setBounds(660, 110, 80, 25);
        panel1.add(msDayComboBox);

        // Referral Source
        JLabel referralLabel = new JLabel("Referral Source:");
        referralLabel.setBounds(380, 150, 120, 25);
        referralLabel.setFont(font1);
        referralLabel.setForeground(fontcolor);
        panel1.add(referralLabel);

        referralField = new JTextField();
        referralField.setBounds(500, 150, 200, 25);
        panel1.add(referralField);

    // Removal Reason
    JLabel removalReasonLabel = new JLabel("Removal Reason:");
    removalReasonLabel.setBounds(400, 400, 120, 25);
    removalReasonLabel.setFont(font1);
    removalReasonLabel.setForeground(fontcolor);
    panel1.add(removalReasonLabel);

    removalReasonField = new JTextField();
    removalReasonField.setBounds(540, 400, 200, 25);
    panel1.add(removalReasonField);

    // Plan for regular member only
    
     JLabel PlanLabel = new JLabel("Plan:");
    PlanLabel.setBounds(35, 400, 120, 25);
    PlanLabel.setFont(font1);
    PlanLabel.setForeground(fontcolor);
    panel1.add(PlanLabel);
    
    planComboBox = new JComboBox<>(new String[]{"basic", "standard", "deluxe"});
    planComboBox.setBounds(75, 400, 200, 25);
    planComboBox.setEnabled(true);
    panel1.add(planComboBox);

    // Add Regular Member Button
JButton regularMemberButton = new JButton("Add Regular Member");
regularMemberButton.setBounds(245, 245, 250, 40);
panel1.add(regularMemberButton);

regularMemberButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get input values
        String idText = idField.getText();
        String name = nameField.getText();
        String location = locationField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        String gender = maleRadioButton.isSelected() ? "Male" : "Female";
        String dob = dobYearComboBox.getSelectedItem() + "-" + dobMonthComboBox.getSelectedItem() + "-" + dobDayComboBox.getSelectedItem();
        String membershipStart = msYearComboBox.getSelectedItem() + "-" + msMonthComboBox.getSelectedItem() + "-" + msDayComboBox.getSelectedItem();
        String referralSource = referralField.getText();

        // Check if any field is empty
        //if (idText.isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || referralSource.isEmpty()) {

        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please fill in all the fields.");
            return;
        }

        int parsedId;
        try {
            // Convert ID to integer
            parsedId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "ID must be a valid number.");
            return;
        }

        // Check if ID already exists
        for (GymMember member : memberList) {
            if (member.getId() == parsedId) {
                JOptionPane.showMessageDialog(frame1, "A member with this ID already exists.");
                return;
            }
        }

        // Create the RegularMember object
        RegularMember regularMember = new RegularMember(parsedId, name, location, phone, email, gender, dob, membershipStart, referralSource);

        // Add to the list and show success message
        memberList.add(regularMember);
        JOptionPane.showMessageDialog(frame1, "Regular Member added successfully");
    }
});

   // Add Activate Membership Button
activatememberIdField = new JTextField();
activatememberIdField.setBounds(80, 300, 50, 25);
panel1.add(activatememberIdField);

JLabel activatememberidLabel = new JLabel("ID:");
activatememberidLabel.setBounds(50, 300, 120, 25);
activatememberidLabel.setFont(font1);
activatememberidLabel.setForeground(fontcolor);
panel1.add(activatememberidLabel);

JButton activateMembershipButton = new JButton("Activate Membership");
activateMembershipButton.setBounds(50, 330, 220, 35);
panel1.add(activateMembershipButton);

activateMembershipButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get entered Member ID
        String idText = activatememberIdField.getText();

        // Validate the Member ID
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid numeric ID.");
            return;
        }

        int memberId;
        try {
            // Convert ID to integer
            memberId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "ID must be a valid number.");
            return;
        }

        // Check if the Member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                // Call the activateMembership method
                member.activateMembership();
                found = true;
                break;
            }
        }

        if (found) {
            JOptionPane.showMessageDialog(frame1, "Membership successfully activated!");
        } else {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.");
        }
    }
});

    // Deactivate Membership Button
    deactivatememberIDField = new JTextField();
    deactivatememberIDField.setBounds(320, 300, 50, 25);
    panel1.add(deactivatememberIDField);

    JLabel deactivatememberidLabel = new JLabel("ID:");
    deactivatememberidLabel.setBounds(290, 300, 120, 25);
    deactivatememberidLabel.setFont(font1);
    deactivatememberidLabel.setForeground(fontcolor);
    panel1.add(deactivatememberidLabel);

    JButton deactivateMembershipButton = new JButton("Deactivate Membership");
    deactivateMembershipButton.setBounds(290, 330, 220, 35);
    panel1.add(deactivateMembershipButton);
    
deactivateMembershipButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get entered Member ID
        String idText = deactivatememberIDField.getText();

        // Validate the Member ID
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid numeric ID.");
            return;
        }

        int memberId;
        try {
            // Convert ID to integer
            memberId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "ID must be a valid number.");
            return;
        }

        // Check if the Member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                // Call the deactivateMembership method
                member.deactivateMembership();
                found = true;
                break;
            }
        }

       if (found) {
            JOptionPane.showMessageDialog(frame1, "Membership successfully deactivated");
        } else {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.");
        }
    }
});

    // Mark Attendance Button
    regmarkattendaceField= new JTextField();
    regmarkattendaceField.setBounds(540, 300, 50, 25);
    panel1.add(regmarkattendaceField);

    JLabel regmarkattendaceLabel = new JLabel("ID:");
    regmarkattendaceLabel.setBounds(520, 300, 120, 25);
    regmarkattendaceLabel.setFont(font1);
    regmarkattendaceLabel.setForeground(fontcolor);
    panel1.add(regmarkattendaceLabel);

    JButton regmarkattendanceButton = new JButton("Mark Attendance");
    regmarkattendanceButton.setBounds(530, 330, 220, 35);
    panel1.add(regmarkattendanceButton);
    
    regmarkattendanceButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get the member ID from the text field
        String memberIdText = regmarkattendaceField.getText();

        // Validate the member ID
        if (memberIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int memberId;
        try {
            // Convert the member ID to an integer
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Member ID must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                found = true;
                if (member.activeStatus()) {
                    // Cast the member to RegularMember and call markAttendance
                    if (member instanceof RegularMember) {
                        RegularMember regularMember = (RegularMember) member;
                        regularMember.markAttendance();
                        JOptionPane.showMessageDialog(frame1, "Attendance marked successfully for member ID " + memberId, "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame1, "This member is not a Regular Member.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame1, "Member is not active.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
    

    // Upgrade Plan Button
    upgradeplanField = new JTextField();
    upgradeplanField.setBounds(75, 440, 50, 25);
    panel1.add(upgradeplanField);

    JLabel upgradeplanLabel = new JLabel("ID:");
    upgradeplanLabel.setBounds(35, 440, 120, 25);
    upgradeplanLabel.setFont(font1);
    upgradeplanLabel.setForeground(fontcolor);
    panel1.add(upgradeplanLabel);

    JButton upgradePlanButton = new JButton("Upgrade Plan");
    upgradePlanButton.setBounds(60, 480, 220, 35);
    panel1.add(upgradePlanButton);
    
    upgradePlanButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get the member ID from the text field
        String memberIdText = upgradeplanField.getText();

        // Validate the member ID
        if (memberIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int memberId;
        try {
            // Convert the member ID to an integer
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Member ID must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Get the selected plan from the combo box
        String selectedPlan = (String) planComboBox.getSelectedItem();

        // Check if the member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                found = true;
                if (member.activeStatus()) {
                    // Cast the member to RegularMember and call upgradePlan
                    if (member instanceof RegularMember) {
                        RegularMember regularMember = (RegularMember) member;
                        String result = regularMember.upgradePlan(selectedPlan);
                        JOptionPane.showMessageDialog(frame1, result, "Upgrade Result", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame1, "This member is not a Regular Member.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame1, "Member is not active.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
    

    // Revert Regular Member Button
    JButton revertRegularMemberButton = new JButton("Revert Regular Member");
    revertRegularMemberButton.setBounds(480, 480, 220, 35);
    panel1.add(revertRegularMemberButton);
    
    JTextField revertIDField = new JTextField();
    revertIDField.setBounds(540, 440, 50, 30);
    panel1.add(revertIDField);
    
    JLabel revertIDLabel = new JLabel("ID:");
    revertIDLabel.setBounds(500, 440, 120, 25);
    revertIDLabel.setFont(font1);
    revertIDLabel.setForeground(fontcolor);
    panel1.add(revertIDLabel);
    
    revertRegularMemberButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get the member ID from the text field
        String memberIdText = revertIDField.getText();

        // Validate the member ID
        if (memberIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int memberId;
        try {
            // Convert the member ID to an integer
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Member ID must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                found = true;
                // Cast the member to RegularMember and call revertRegularMember
                if (member instanceof RegularMember) {
                    RegularMember regularMember = (RegularMember) member;
                    regularMember.revertRegularMember("Reverted by admin");
                    JOptionPane.showMessageDialog(frame1, "Regular membership for member ID " + memberId + " has been successfully reverted.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame1, "This member is not a Regular Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
    
      //Add display Button
        JButton displayButton = new JButton("Display");
        displayButton.setBounds(50, 610, 200, 30);
        panel1.add(displayButton);
        
        displayButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        displayAllMembers();
    }
    });
        
        //Add clear Button
        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(270, 610, 200, 30);
        panel1.add(clearButton);
        
clearButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        clearFields();
    }
});
        
        //Add SavetoFile Button
        JButton SavetoFileButton = new JButton("Save to File");
        SavetoFileButton.setBounds(480, 610, 200, 30);
        panel1.add(SavetoFileButton);
        
        // Add read from file Button
         JButton readfromfileButton = new JButton("Read from file");
         readfromfileButton.setBounds(270, 640, 200, 30);
            panel1.add(readfromfileButton);

    // Change to Premium Member Button
    JButton changeButton = new JButton("Change to Premium Member");
    changeButton.setBounds(245, 550, 250, 40); 
    panel1.add(changeButton);

    changeButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            //Open a new frame for upgrading to premium member
          JFrame premiumFrame = new JFrame("Gym GUI Premium Member");
          premiumFrame.setBounds(400, 200, 760, 750);
          premiumFrame.setResizable(true);
          premiumFrame.setLayout(null);
          frame1.setVisible(false); // hides the current frame

            JPanel premiumPanel = new JPanel();
            premiumPanel.setBounds(0, 0, 760, 750);
            premiumPanel.setBackground(new Color(54, 69, 79));
            premiumPanel.setLayout(null);
            premiumFrame.add(premiumPanel);
            premiumPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(),
           "Premium Member",
            TitledBorder.CENTER, TitledBorder.TOP, new Font("Arial", Font.BOLD, 18), Color.WHITE));

            Font font1 = new Font("Arial", Font.PLAIN, 15);
            Color fontcolor = Color.WHITE;

            // ID
            JLabel idLabel = new JLabel("ID:");
            idLabel.setBounds(30, 30, 100, 25);
            idLabel.setFont(font1);
            idLabel.setForeground(fontcolor);
            premiumPanel.add(idLabel);

            JTextField idField = new JTextField();
            idField.setBounds(150, 30, 200, 25);
            premiumPanel.add(idField);

            // Name
            JLabel nameLabel = new JLabel("Name:");
            nameLabel.setBounds(380, 30, 100, 25);
            nameLabel.setFont(font1);
            nameLabel.setForeground(fontcolor);
            premiumPanel.add(nameLabel);

            JTextField nameField = new JTextField();
            nameField.setBounds(500, 30, 200, 25);
            premiumPanel.add(nameField);

            // Location
            JLabel locationLabel = new JLabel("Location:");
            locationLabel.setBounds(30, 70, 100, 25);
            locationLabel.setFont(font1);
            locationLabel.setForeground(fontcolor);
            premiumPanel.add(locationLabel);

            JTextField locationField = new JTextField();
            locationField.setBounds(150, 70, 200, 25);
            premiumPanel.add(locationField);

            // Phone
            JLabel phoneLabel = new JLabel("Phone:");
            phoneLabel.setBounds(380, 70, 100, 25);
            phoneLabel.setFont(font1);
            phoneLabel.setForeground(fontcolor);
            premiumPanel.add(phoneLabel);

            JTextField phoneField = new JTextField();
            phoneField.setBounds(500, 70, 200, 25);
            premiumPanel.add(phoneField);

            // Email
            JLabel emailLabel = new JLabel("Email:");
            emailLabel.setBounds(30, 110, 100, 25);
            emailLabel.setFont(font1);
            emailLabel.setForeground(fontcolor);
            premiumPanel.add(emailLabel);

            JTextField emailField = new JTextField();
            emailField.setBounds(150, 110, 200, 25);
            premiumPanel.add(emailField);

            // Gender
            JLabel genderLabel = new JLabel("Gender:");
            genderLabel.setBounds(30, 150, 100, 25);
            genderLabel.setFont(font1);
            genderLabel.setForeground(fontcolor);
            premiumPanel.add(genderLabel);

            JRadioButton maleRadio = new JRadioButton("Male");
            maleRadio.setBounds(150, 150, 100, 25);
            maleRadio.setForeground(fontcolor);
            premiumPanel.add(maleRadio);

            JRadioButton femaleRadio = new JRadioButton("Female");
            femaleRadio.setBounds(250, 150, 100, 25);
            femaleRadio.setForeground(fontcolor);
            premiumPanel.add(femaleRadio);

            ButtonGroup genderGroup = new ButtonGroup();
            genderGroup.add(maleRadio);
            genderGroup.add(femaleRadio);

            // DOB
            JLabel dobLabel = new JLabel("DOB:");
            dobLabel.setBounds(30, 190, 100, 25);
            dobLabel.setFont(font1);
            dobLabel.setForeground(fontcolor);
            premiumPanel.add(dobLabel);

            String[] years = {"2000", "2001", "2002", "2003", "2004", "2005", "2006", "2005", 
                              "2004", "2003", "2002", "2001", "2000", "1999", "1998", "1997", "1996", "1995"};
            String[] months = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
            String[] days = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", 
                             "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
                             "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};

            JComboBox<String> dobYearBox = new JComboBox<>(years);
            dobYearBox.setBounds(150, 190, 80, 25);
            premiumPanel.add(dobYearBox);

            JComboBox<String> dobMonthBox = new JComboBox<>(months);
            dobMonthBox.setBounds(230, 190, 80, 25);
            premiumPanel.add(dobMonthBox);

            JComboBox<String> dobDayBox = new JComboBox<>(days);
            dobDayBox.setBounds(300, 190, 80, 25);
            premiumPanel.add(dobDayBox);

            // Membership Date
            JLabel msLabel = new JLabel("Membership:");
            msLabel.setBounds(380, 110, 180, 25);
            msLabel.setFont(font1);
            msLabel.setForeground(fontcolor);
            premiumPanel.add(msLabel);

            String[] msYears = {"2020", "2021", "2022", "2023", "2024"};
            JComboBox<String> msYearBox = new JComboBox<>(msYears);
            msYearBox.setBounds(500, 110, 80, 25);
            premiumPanel.add(msYearBox);

            JComboBox<String> msMonthBox = new JComboBox<>(months);
            msMonthBox.setBounds(580, 110, 80, 25);
            premiumPanel.add(msMonthBox);

            JComboBox<String> msDayBox = new JComboBox<>(days);
            msDayBox.setBounds(660, 110, 80, 25);
            premiumPanel.add(msDayBox);


            
            
            // Trainer's Name
            JLabel trainerNameLabel = new JLabel("Trainer's Name:");
            trainerNameLabel.setBounds(380, 150, 120, 25);
            trainerNameLabel.setFont(font1);
            trainerNameLabel.setForeground(fontcolor);
            premiumPanel.add(trainerNameLabel);

            JTextField trainerNameField = new JTextField();
            trainerNameField.setBounds(500, 150, 200, 25);
            premiumPanel.add(trainerNameField);

 
            
           // Paid Amount Field
JTextField paidAmountField = new JTextField();
paidAmountField.setBounds(340, 400, 70, 25);
premiumPanel.add(paidAmountField);

// Paid Amount Label
JLabel paidAmountLabel = new JLabel("Amount:");
paidAmountLabel.setBounds(280, 400, 160, 25);
paidAmountLabel.setFont(font1);
paidAmountLabel.setForeground(fontcolor);
premiumPanel.add(paidAmountLabel);

// Pay Due Amount Button
JButton paydueButton = new JButton("Pay Due Amount");
paydueButton.setBounds(280, 480,  200, 35);
premiumPanel.add(paydueButton);

// Pay Due Label
JLabel paydueLabel = new JLabel("ID:");
paydueLabel.setBounds(280, 440, 120, 25);
paydueLabel.setFont(font1);
paydueLabel.setForeground(fontcolor);
premiumPanel.add(paydueLabel);

// Pay Due Text Field
JTextField payduetextField = new JTextField();
payduetextField.setBounds(340, 440, 50, 25);
premiumPanel.add(payduetextField);

paydueButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get the member ID from the text field
        String memberIdText = payduetextField.getText();

        // Validate the member ID
        if (memberIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int memberId;
        try {
            // Convert the member ID to an integer
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Member ID must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Get the payment amount from the text field
        String paymentText = paidAmountField.getText();

        // Validate the payment amount
        if (paymentText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid payment amount.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double payment;
        try {
            // Convert the payment amount to a double
            payment = Double.parseDouble(paymentText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Payment amount must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                found = true;
                // Cast the member to PremiumMember and call payDueAmount
                if (member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    String result = premiumMember.payDueAmount(payment);
                    JOptionPane.showMessageDialog(frame1, result, "Payment Result", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame1, "This member is not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
           
           
           
           // Calculate Discount Button
// Calculate Discount Button
JButton calcdiscountButton = new JButton("Calculate Discount");
calcdiscountButton.setBounds(55, 480, 220, 35);
premiumPanel.add(calcdiscountButton);

// Text field for Member ID to calculate discount
JTextField calcdisField = new JTextField();
calcdisField.setBounds(75, 440, 50, 25);
premiumPanel.add(calcdisField);

  JLabel calcdiscountLabel = new JLabel("ID:");
            calcdiscountLabel.setBounds(35, 440, 120, 25);
             calcdiscountLabel.setFont(font1);
            calcdiscountLabel.setForeground(fontcolor);
            premiumPanel.add(calcdiscountLabel);

// Text field for Payment Amount
JTextField payfield = new JTextField();
payfield.setBounds(130, 400, 130, 25);
premiumPanel.add(payfield);

JLabel payLabel = new JLabel("Pay Amount:");
payLabel.setBounds(35, 400, 120, 25);
payLabel.setFont(font1);
payLabel.setForeground(fontcolor);
premiumPanel.add(payLabel);

calcdiscountButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get the member ID from the text field
        String memberIdText = calcdisField.getText();

        // Validate the member ID
        if (memberIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int memberId;
        try {
            // Convert the member ID to an integer
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Member ID must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Get the payment amount from the text field
        String paymentText = payfield.getText();

        // Validate the payment amount
        if (paymentText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid payment amount.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double payment;
        try {
            // Convert the payment amount to a double
            payment = Double.parseDouble(paymentText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Payment amount must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                found = true;
                // Cast the member to PremiumMember and call calculateDiscount
                if (member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    double discount = premiumMember.calculateDiscount(payment);
                    JOptionPane.showMessageDialog(frame1, "Discount calculated: " + discount, "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame1, "This member is not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
            
            // Add Premium Member Button
// Add Premium Member Button
JButton premiumMemberButton = new JButton("Add Premium Member");
premiumMemberButton.setBounds(245, 245, 250, 40);
premiumPanel.add(premiumMemberButton);

premiumMemberButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get input values
        String idText = idField.getText();
        String name = nameField.getText();
        String location = locationField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        String gender = maleRadio.isSelected() ? "Male" : "Female";
        String dob = dobYearBox.getSelectedItem() + "-" + dobMonthBox.getSelectedItem() + "-" + dobDayBox.getSelectedItem();
        String membershipStart = msYearBox.getSelectedItem() + "-" + msMonthBox.getSelectedItem() + "-" + msDayBox.getSelectedItem();
        String personalTrainer = trainerNameField.getText();

        // Check if any field is empty
    //        if (idText.isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || personalTrainer.isEmpty()) {

        if (idText.isEmpty() ) {
            JOptionPane.showMessageDialog(frame1, "Please fill in all the fields.");
            return;
        }

        int parsedId;
        try {
            // Convert ID to integer
            parsedId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "ID must be a valid number.");
            return;
        }

        // Check if ID already exists
        for (GymMember member : memberList) {
            if (member.getId() == parsedId) {
                JOptionPane.showMessageDialog(frame1, "A member with this ID already exists.");
                return;
            }
        }

        // Create the PremiumMember object
        PremiumMember premiumMember = new PremiumMember(parsedId, name, location, phone, email, gender, dob, membershipStart, personalTrainer);

        // Add to the list and show success message
        memberList.add(premiumMember);
        JOptionPane.showMessageDialog(frame1, "Premium Member added successfully");
    }
});

            // Activate Membership Button
JButton activateMembershipButton = new JButton("Activate Membership");
activateMembershipButton.setBounds(50, 330, 220, 35);
premiumPanel.add(activateMembershipButton);

// Text field for Member ID to activate
activatememberIdField = new JTextField();
activatememberIdField.setBounds(80, 300, 50, 25);
premiumPanel.add(activatememberIdField);

JLabel activatememberidLabel = new JLabel("ID:");
activatememberidLabel.setBounds(50, 300, 120, 25);
activatememberidLabel.setFont(font1);
activatememberidLabel.setForeground(fontcolor);
premiumPanel.add(activatememberidLabel);

activateMembershipButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get entered Member ID
        String idText = activatememberIdField.getText();

        // Validate the Member ID
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid numeric ID.");
            return;
        }

        int memberId;
        try {
            // Convert ID to integer
            memberId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "ID must be a valid number.");
            return;
        }

        // Check if the Member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                // Call the activateMembership method
                member.activateMembership();
                found = true;
                break;
            }
        }

        if (found) {
            JOptionPane.showMessageDialog(frame1, "Membership successfully activated!");
        } else {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.");
        }
    }
});
            // Add deactivate Member Button
            JButton deactivateMembershipButton = new JButton("Deactivate Membership");
            deactivateMembershipButton.setBounds(290, 330, 220, 35);
            premiumPanel.add(deactivateMembershipButton);

            JTextField predeactivatememberIDField = new JTextField();
            predeactivatememberIDField.setBounds(320, 300, 50, 25);
            premiumPanel.add(predeactivatememberIDField);

            JLabel deactivatememberidLabel = new JLabel("ID:");
            deactivatememberidLabel.setBounds(290, 300, 120, 25);
            deactivatememberidLabel.setFont(font1);
            deactivatememberidLabel.setForeground(fontcolor);
            premiumPanel.add(deactivatememberidLabel);

  
            
            deactivateMembershipButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get entered Member ID
        String idText = predeactivatememberIDField.getText();

        // Validate the Member ID
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid numeric ID.");
            return;
        }

        int memberId;
        try {
            // Convert ID to integer
            memberId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "ID must be a valid number.");
            return;
        }

        // Check if the Member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                // Call the deactivateMembership method
                member.deactivateMembership();
                found = true;
                break;
            }
        }

       if (found) {
            JOptionPane.showMessageDialog(frame1, "Membership successfully deactivated");
        } else {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.");
        }
    }
});
            
            // Add markattendance Button
            // Mark Attendance Button
JButton premarkattendanceButton = new JButton("Mark Attendance");
premarkattendanceButton.setBounds(530, 330, 220, 35);
premiumPanel.add(premarkattendanceButton);

// Text field for Member ID to mark attendance
JTextField premarkattendaceField = new JTextField();
premarkattendaceField.setBounds(540, 300, 50, 25);
premiumPanel.add(premarkattendaceField);

JLabel premarkattendaceLabel = new JLabel("ID:");
premarkattendaceLabel.setBounds(520, 300, 120, 25);
premarkattendaceLabel.setFont(font1);
premarkattendaceLabel.setForeground(fontcolor);
premiumPanel.add(premarkattendaceLabel);

premarkattendanceButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get the member ID from the text field
        String memberIdText = premarkattendaceField.getText();

        // Validate the member ID
        if (memberIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int memberId;
        try {
            // Convert the member ID to an integer
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Member ID must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                found = true;
                if (member.activeStatus()) {
                    // Cast the member to PremiumMember and call markAttendance
                    if (member instanceof PremiumMember) {
                        PremiumMember premiumMember = (PremiumMember) member;
                        premiumMember.markAttendance();
                        JOptionPane.showMessageDialog(frame1, "Attendance marked successfully for member ID " + memberId, "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame1, "This member is not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame1, "Member is not active.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});


            // Display Button
         JButton displayButton = new JButton("Display");
           displayButton.setBounds(50, 610, 200, 30);
           premiumPanel.add(displayButton);
            displayButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        displayAllMembers();
    }
    });
    
            // Add clear Button
            JButton clearButton = new JButton("Clear");
            clearButton.setBounds(270, 610, 200, 30);
             premiumPanel.add(clearButton);

             clearButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        clearFields();
    }
});
            // Add SavetoFile Button
            JButton SavetoFileButton = new JButton("Save to File");
            SavetoFileButton.setBounds(480, 610, 200, 30);
             premiumPanel.add(SavetoFileButton);

            // Add change to preimum Button
            JButton changepreButton = new JButton("Change to Regular Member");
            changepreButton.setBounds(250, 550, 250, 40);
             premiumPanel.add(changepreButton);
            
            // Add revertopremiumrMember Button
        JButton revertPremiumMemberButton = new JButton("Revert Premium Member");
        revertPremiumMemberButton.setBounds(480, 480, 220, 35);
        premiumPanel.add(revertPremiumMemberButton);
        
// Text field for Member ID to revert premium membership
JTextField revertIDField = new JTextField();
revertIDField.setBounds(540, 440, 50, 30);
premiumPanel.add(revertIDField);

JLabel revertIDLabel = new JLabel("ID:");
revertIDLabel.setBounds(500, 440, 120, 25);
revertIDLabel.setFont(font1);
revertIDLabel.setForeground(fontcolor);
premiumPanel.add(revertIDLabel);

revertPremiumMemberButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // Get the member ID from the text field
        String memberIdText = revertIDField.getText();

        // Validate the member ID
        if (memberIdText.isEmpty()) {
            JOptionPane.showMessageDialog(frame1, "Please enter a valid Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int memberId;
        try {
            // Convert the member ID to an integer
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame1, "Member ID must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the member ID exists in the memberList
        boolean found = false;
        for (GymMember member : memberList) {
            if (member.getId() == memberId) {
                found = true;
                // Cast the member to PremiumMember and call revertPremiumMember
                if (member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    premiumMember.revertPremiumMember();
                    JOptionPane.showMessageDialog(frame1, "Premium membership for member ID " + memberId + " has been successfully reverted.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame1, "This member is not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(frame1, "Member ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
        
        // Add read from file Button
            JButton readfromfileButton = new JButton("Read from file");
            readfromfileButton.setBounds(270, 640, 200, 30);
             premiumPanel.add(readfromfileButton);
             
         // Action listener for Change to Regular Member button
        changepreButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                 premiumFrame.setVisible(false); // Hide the premium frame
                 frame1.setVisible(true); // Show the regular frame
             }
            });
        
            premiumFrame.setVisible(true);
            premiumFrame.add(premiumPanel);
        }
    });

    frame1.add(panel1);
    frame1.setVisible(true);
    
}
private void displayAllMembers() {
    for (GymMember member : memberList) {
        member.display();
    }
}
private void clearFields() {
    idField.setText("");
    nameField.setText("");
    locationField.setText("");
    phoneField.setText("");
    emailField.setText("");
    referralField.setText("");
    removalReasonField.setText("");
    paidAmountField.setText("");
    trainerNameField.setText("");
    regmarkattendaceField.setText("");
    upgradeplanField.setText("");
    activatememberIdField.setText("");
    deactivatememberIDField.setText("");
    maleRadioButton.setSelected(false);
    femaleRadioButton.setSelected(false);
    dobYearComboBox.setSelectedIndex(0);
    dobMonthComboBox.setSelectedIndex(0);
    dobDayComboBox.setSelectedIndex(0);
    msYearComboBox.setSelectedIndex(0);
    msMonthComboBox.setSelectedIndex(0);
    msDayComboBox.setSelectedIndex(0);
    planComboBox.setSelectedIndex(0);
}
}