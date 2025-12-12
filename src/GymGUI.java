import java.util.ArrayList;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.ButtonGroup;
import javax.swing.BorderFactory;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

import java.util.Scanner;

/**
 * This is a gym member GUI class that shows the graphical interface of the app.
 * It allows the user to add, remove, and manage gym members.
 * 
 * @author Shaurabh koirala
 * @version 1.0
 */

public class GymGUI {
    private JFrame frame, revertMemberFrame;

    private JTextField idTextField, nameTextField, locationTextField, phoneTextField, emailTextField,
            discountTextField, amountTextField, regPriceTextField, premiumPriceTextField, referralTextField,
            trainerTextField, idTextField1, removalReasonTextField;

    private JTabbedPane tabbedPane;

    private JPanel generalPanel, addMemberPanel, inputPanel, displayPanel;

    private JButton activateMemBtn, deactivateMemBtn, markAttendanceBtn, upgradePlanBtn, calculateDiscountBtn,
            revertMemBtn, payDueAmountBtn, displayBtn, clearBtn, readFromFileBtn, saveToFileBtn, addRegularMemBtn,
            addPremiumMemBtn, clearBtn1, revertRegularMemBtn, revertPremiumMemBtn;

    private JLabel idLabel, planLabel, amountLabel, discountLabel, idLabel1, nameLabel, locationLabel, phoneLabel,
            emailLabel, genderLabel, dobLabel, memStartLabel, referralLabel, trainerLabel, planLabel1, regPriceLabel,
            premiumPriceLabel, removalReasonLabel;

    private JComboBox<String> planComboBox, dayCombo, monthCombo, yearCombo, startDayCombo, startMonthCombo,
            startYearCombo, planComboBox1;

    private JRadioButton maleRadio, femaleRadio;
    private ButtonGroup genderGroup;
    private JTextArea displayMemberInfoArea;

    private ArrayList<GymMember> members = new ArrayList<>();

    /**
     * GymGUI constructor initializes the GUI components and sets up the layout.
     * It creates a JFrame, JTabbedPane, and various panels and components for user
     * input
     * and display. The constructor also sets up action listeners for buttons to
     * handle user interactions.
     * 
     */
    public GymGUI() {

        frame = new JFrame("Gym Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLayout(null);

        tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(0, 0, 1600, 900);

        generalPanel = new JPanel();
        generalPanel.setLayout(null);

        addMemberPanel = new JPanel();
        addMemberPanel.setLayout(null);

        inputPanel = new JPanel();
        inputPanel.setLayout(null);
        inputPanel.setBounds(20, 20, 750, 800);
        inputPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        displayPanel = new JPanel();
        displayPanel.setLayout(null);
        displayPanel.setBounds(790, 20, 750, 800);
        displayPanel.setBorder(BorderFactory.createTitledBorder("Display"));

        idLabel = new JLabel("ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 16));
        idLabel.setBounds(50, 50, 100, 40);

        idTextField = new JTextField();
        idTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        idTextField.setBounds(200, 50, 500, 40);

        planLabel = new JLabel("Plan:");
        planLabel.setFont(new Font("Arial", Font.BOLD, 16));
        planLabel.setBounds(50, 120, 100, 40);

        String[] plan = { "Basic", "Standard", "Deluxe" };

        planComboBox = new JComboBox<>(plan);
        planComboBox.setFont(new Font("Arial", Font.PLAIN, 16));
        planComboBox.setBounds(200, 120, 500, 40);

        amountLabel = new JLabel("Amount:");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 16));
        amountLabel.setBounds(50, 190, 100, 40);

        amountTextField = new JTextField();
        amountTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        amountTextField.setBounds(200, 190, 500, 40);

        discountLabel = new JLabel("Discount:");
        discountLabel.setFont(new Font("Arial", Font.BOLD, 16));
        discountLabel.setBounds(50, 260, 100, 40);

        discountTextField = new JTextField();
        discountTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        discountTextField.setEditable(false);
        discountTextField.setBounds(200, 260, 500, 40);

        removalReasonLabel = new JLabel("Removal Reason:");
        removalReasonLabel.setFont(new Font("Arial", Font.BOLD, 16));
        removalReasonLabel.setBounds(50, 330, 150, 40);

        removalReasonTextField = new JTextField();
        removalReasonTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        removalReasonTextField.setBounds(200, 330, 500, 40);

        activateMemBtn = new JButton("Activate Membership");
        activateMemBtn.setFont(new Font("Arial", Font.BOLD, 14));
        activateMemBtn.setBounds(50, 400, 190, 50);

        deactivateMemBtn = new JButton("Deactivate Membership");
        deactivateMemBtn.setFont(new Font("Arial", Font.BOLD, 14));
        deactivateMemBtn.setBounds(280, 400, 200, 50);

        markAttendanceBtn = new JButton("Mark Attendance");
        markAttendanceBtn.setFont(new Font("Arial", Font.BOLD, 14));
        markAttendanceBtn.setBounds(520, 400, 190, 50);

        upgradePlanBtn = new JButton("Upgrade Plan");
        upgradePlanBtn.setFont(new Font("Arial", Font.BOLD, 14));
        upgradePlanBtn.setBounds(50, 480, 190, 50);

        calculateDiscountBtn = new JButton("Calculate Discount");
        calculateDiscountBtn.setFont(new Font("Arial", Font.BOLD, 14));
        calculateDiscountBtn.setBounds(280, 480, 200, 50);

        revertMemBtn = new JButton("Revert Member");
        revertMemBtn.setFont(new Font("Arial", Font.BOLD, 14));
        revertMemBtn.setBounds(520, 480, 190, 50);

        payDueAmountBtn = new JButton("Pay Due Amount");
        payDueAmountBtn.setFont(new Font("Arial", Font.BOLD, 14));
        payDueAmountBtn.setBounds(50, 560, 190, 50);

        displayBtn = new JButton("Display Members");
        displayBtn.setFont(new Font("Arial", Font.BOLD, 14));
        displayBtn.setBounds(280, 560, 200, 50);

        clearBtn = new JButton("Clear Fields");
        clearBtn.setFont(new Font("Arial", Font.BOLD, 14));
        clearBtn.setBounds(520, 560, 190, 50);

        readFromFileBtn = new JButton("Read From File");
        readFromFileBtn.setFont(new Font("Arial", Font.BOLD, 14));
        readFromFileBtn.setBounds(150, 630, 190, 50);

        saveToFileBtn = new JButton("Save To File");
        saveToFileBtn.setFont(new Font("Arial", Font.BOLD, 14));
        saveToFileBtn.setBounds(390, 630, 190, 50);
        // ================================================================================================

        idLabel1 = new JLabel("ID:");
        idLabel1.setFont(new Font("Arial", Font.BOLD, 16));
        idLabel1.setBounds(50, 50, 100, 40);

        idTextField1 = new JTextField();
        idTextField1.setFont(new Font("Arial", Font.PLAIN, 16));
        idTextField1.setBounds(200, 50, 500, 40);

        nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setBounds(50, 120, 100, 40);

        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        nameTextField.setBounds(200, 120, 500, 40);

        locationLabel = new JLabel("Location:");
        locationLabel.setFont(new Font("Arial", Font.BOLD, 16));
        locationLabel.setBounds(50, 190, 100, 40);

        locationTextField = new JTextField();
        locationTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        locationTextField.setBounds(200, 190, 500, 40);

        phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 16));
        phoneLabel.setBounds(50, 260, 100, 40);

        phoneTextField = new JTextField();
        phoneTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        phoneTextField.setBounds(200, 260, 500, 40);

        emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 16));
        emailLabel.setBounds(50, 330, 100, 40);

        emailTextField = new JTextField();
        emailTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        emailTextField.setBounds(200, 330, 500, 40);

        genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Arial", Font.BOLD, 16));
        genderLabel.setBounds(50, 400, 100, 40);

        maleRadio = new JRadioButton("Male");
        maleRadio.setFont(new Font("Arial", Font.PLAIN, 16));
        maleRadio.setBounds(200, 400, 100, 40);

        femaleRadio = new JRadioButton("Female");
        femaleRadio.setFont(new Font("Arial", Font.PLAIN, 16));
        femaleRadio.setBounds(320, 400, 100, 40);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        dobLabel = new JLabel("DOB:");
        dobLabel.setFont(new Font("Arial", Font.BOLD, 16));
        dobLabel.setBounds(50, 470, 100, 40);

        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = String.valueOf(i + 1);
        }
        dayCombo = new JComboBox<>(days);
        dayCombo.setBounds(200, 470, 100, 40);

        String[] months = { "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec" };
        monthCombo = new JComboBox<>(months);
        monthCombo.setBounds(320, 470, 100, 40);

        String[] years = new String[30];
        for (int i = 0; i < 30; i++) {
            years[i] = String.valueOf(2025 - i);
        }
        yearCombo = new JComboBox<>(years);
        yearCombo.setBounds(440, 470, 100, 40);

        memStartLabel = new JLabel("Mem. start date:");
        memStartLabel.setFont(new Font("Arial", Font.BOLD, 16));
        memStartLabel.setBounds(50, 540, 150, 40);

        startDayCombo = new JComboBox<>(days);
        startDayCombo.setBounds(200, 540, 100, 40);

        startMonthCombo = new JComboBox<>(months);
        startMonthCombo.setBounds(320, 540, 100, 40);

        startYearCombo = new JComboBox<>(years);
        startYearCombo.setBounds(440, 540, 100, 40);

        referralLabel = new JLabel("Referral source:");
        referralLabel.setFont(new Font("Arial", Font.BOLD, 16));
        referralLabel.setBounds(50, 610, 150, 40);

        referralTextField = new JTextField();
        referralTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        referralTextField.setBounds(200, 610, 500, 40);

        trainerLabel = new JLabel("Personal Trainer:");
        trainerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        trainerLabel.setBounds(50, 680, 150, 40);

        trainerTextField = new JTextField();
        trainerTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        trainerTextField.setBounds(200, 680, 500, 40);

        planLabel1 = new JLabel("Plan:");
        planLabel1.setFont(new Font("Arial", Font.BOLD, 16));
        planLabel1.setBounds(800, 120, 100, 40);

        planComboBox1 = new JComboBox<>(plan);
        planComboBox1.setFont(new Font("Arial", Font.PLAIN, 16));
        planComboBox1.setBounds(950, 120, 500, 40);

        regPriceLabel = new JLabel("Regular price:");
        regPriceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        regPriceLabel.setBounds(800, 190, 150, 40);

        regPriceTextField = new JTextField();
        regPriceTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        regPriceTextField.setEditable(false);
        regPriceTextField.setText("6,500");
        regPriceTextField.setBounds(950, 190, 500, 40);

        premiumPriceLabel = new JLabel("Premium price:");
        premiumPriceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        premiumPriceLabel.setBounds(800, 260, 150, 40);

        premiumPriceTextField = new JTextField();
        premiumPriceTextField.setFont(new Font("Arial", Font.PLAIN, 16));
        premiumPriceTextField.setEditable(false);
        premiumPriceTextField.setText("50,000");
        premiumPriceTextField.setBounds(950, 260, 500, 40);

        clearBtn1 = new JButton("Clear Fields");
        clearBtn1.setFont(new Font("Arial", Font.BOLD, 14));
        clearBtn1.setBounds(925, 400, 250, 50);

        addRegularMemBtn = new JButton("Add Regular Member");
        addRegularMemBtn.setFont(new Font("Arial", Font.BOLD, 16));
        addRegularMemBtn.setBounds(900, 500, 300, 50);

        addPremiumMemBtn = new JButton("Add Premium Member");
        addPremiumMemBtn.setFont(new Font("Arial", Font.BOLD, 16));
        addPremiumMemBtn.setBounds(900, 600, 300, 50);

        displayMemberInfoArea = new JTextArea();
        displayMemberInfoArea.setFont(new Font("Consolas", Font.BOLD, 10));
        displayMemberInfoArea.setBounds(20, 20, 700, 700);
        displayMemberInfoArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(displayMemberInfoArea);
        scrollPane.setBounds(30, 30, 700, 680);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

        inputPanel.add(idLabel);
        inputPanel.add(idTextField);
        inputPanel.add(planLabel);
        inputPanel.add(planComboBox);
        inputPanel.add(amountLabel);
        inputPanel.add(amountTextField);
        inputPanel.add(discountLabel);
        inputPanel.add(discountTextField);
        inputPanel.add(removalReasonLabel);
        inputPanel.add(removalReasonTextField);
        inputPanel.add(activateMemBtn);
        inputPanel.add(deactivateMemBtn);
        inputPanel.add(markAttendanceBtn);
        inputPanel.add(upgradePlanBtn);
        inputPanel.add(calculateDiscountBtn);
        inputPanel.add(revertMemBtn);
        inputPanel.add(payDueAmountBtn);
        inputPanel.add(displayBtn);
        inputPanel.add(clearBtn);
        inputPanel.add(readFromFileBtn);
        inputPanel.add(saveToFileBtn);

        addMemberPanel.add(idLabel1);
        addMemberPanel.add(idTextField1);
        addMemberPanel.add(nameLabel);
        addMemberPanel.add(nameTextField);
        addMemberPanel.add(locationLabel);
        addMemberPanel.add(locationTextField);
        addMemberPanel.add(phoneLabel);
        addMemberPanel.add(phoneTextField);
        addMemberPanel.add(emailLabel);
        addMemberPanel.add(emailTextField);
        addMemberPanel.add(genderLabel);
        addMemberPanel.add(maleRadio);
        addMemberPanel.add(femaleRadio);
        addMemberPanel.add(dobLabel);
        addMemberPanel.add(dayCombo);
        addMemberPanel.add(monthCombo);
        addMemberPanel.add(yearCombo);
        addMemberPanel.add(memStartLabel);
        addMemberPanel.add(startDayCombo);
        addMemberPanel.add(startMonthCombo);
        addMemberPanel.add(startYearCombo);
        addMemberPanel.add(referralLabel);
        addMemberPanel.add(referralTextField);
        addMemberPanel.add(trainerLabel);
        addMemberPanel.add(trainerTextField);
        addMemberPanel.add(planLabel1);
        addMemberPanel.add(planComboBox1);
        addMemberPanel.add(regPriceLabel);
        addMemberPanel.add(regPriceTextField);
        addMemberPanel.add(premiumPriceLabel);
        addMemberPanel.add(premiumPriceTextField);
        addMemberPanel.add(addRegularMemBtn);
        addMemberPanel.add(addPremiumMemBtn);
        addMemberPanel.add(clearBtn1);

        displayPanel.add(scrollPane);

        generalPanel.add(inputPanel);
        generalPanel.add(displayPanel);

        tabbedPane.addTab("General", generalPanel);
        tabbedPane.addTab("Add Member", addMemberPanel);

        frame.add(tabbedPane);

        frame.setVisible(true);

        regPriceCheck();

        // ==============================================================================================================

        addRegularMemBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddRegularMember();
            }

        });

        addPremiumMemBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddPremiumMember();
            }

        });

        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearInputFields();
            }
        });

        clearBtn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearInputFields();
            }
        });

        activateMemBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleActivateMember();
            }
        });

        deactivateMemBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleDeactivateMem();
            }
        });

        markAttendanceBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleMarkAttendance();
            }
        });

        revertMemBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                handleRevertMember();
            }
        });

        displayBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleDisplayMembers();
            }
        });

        upgradePlanBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleUpgradePlan();
            }
        });

        calculateDiscountBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleCalculateDiscount();
            }
        });

        payDueAmountBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handlePayDueAmount();
            }
        });

        saveToFileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSaveToFile();
            }
        });

        readFromFileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleReadFromFile();
            }
        });

    }

    // ==================================================================================================================

    private int getId() {
        if (idTextField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID field cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
        try {
            int id = Integer.parseInt(idTextField.getText().trim());

            if (id <= 0) {
                JOptionPane.showMessageDialog(null, "ID cannot be negative or 0! Input valid ID.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            return id;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid ID.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    public int getId1() {
        if (idTextField1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID field cannot be empty! Please enter a valid ID.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
        try {
            int id1 = Integer.parseInt(idTextField1.getText().trim());
            if (id1 <= 0) {
                JOptionPane.showMessageDialog(null, "ID cannot be negative or 0! Input valid ID.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            return id1;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid ID.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }

    }

    public String getName() {
        String name = nameTextField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Name field cannot be empty! Please enter a valid name.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return name;
    }

    public String getLocation() {
        String location = locationTextField.getText().trim();
        if (location.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Location field cannot be empty! Please enter a valid location.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return location;
    }

    public String getPhone() {
        String phone = phoneTextField.getText().trim();
        if (phone.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Phone field cannot be empty! Please enter a valid phone number.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        } else if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(null, "Invalid phone number format! Please enter a valid phone number.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return phone;
    }

    public String getEmail() {
        String email = emailTextField.getText().trim();
        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Email field cannot be empty! Please enter a valid email.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(null, "Invalid email format! Please enter a valid email.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return email;
    }

    public String getGender() {
        if (maleRadio.isSelected()) {
            String gender = maleRadio.getText();
            return gender;
        } else if (femaleRadio.isSelected()) {
            String gender = femaleRadio.getText();
            return gender;
        } else {
            JOptionPane.showMessageDialog(null, "Please Select a valid Gender", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

    }

    public String getDob() {
        String day = dayCombo.getSelectedItem().toString();
        String month = monthCombo.getSelectedItem().toString();
        String year = yearCombo.getSelectedItem().toString();
        return year + "-" + month + "-" + day;
    }

    public String getMembershipStartDate() {
        String day = startDayCombo.getSelectedItem().toString();
        String month = startMonthCombo.getSelectedItem().toString();
        String year = startYearCombo.getSelectedItem().toString();
        return year + "-" + month + "-" + day;
    }

    public String getReferralSource() {
        String referralSource = referralTextField.getText().trim();
        if (referralSource.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Referral source field cannot be empty! Please enter a valid referral source.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return referralSource;
    }

    public String getTrainerName() {
        String trainerName = trainerTextField.getText().trim();
        if (trainerName.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Trainer name field cannot be empty! Please enter a valid trainer name.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return trainerName;
    }

    public String getPlan1() {
        String plan = planComboBox1.getSelectedItem().toString();
        if (plan.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Plan field cannot be empty! Please select a valid plan.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return plan;
    }

    public String getPlan() {
        String plan = planComboBox.getSelectedItem().toString();
        if (plan.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Plan field cannot be empty! Please select a valid plan.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return plan;
    }

    public double getRegPrice() {
        String regPrice = regPriceTextField.getText();
        if (regPrice.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Regular price field cannot be empty! Please enter a valid price.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
        try {
            double price = Double.parseDouble(regPrice);
            return price;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid regular price format! Please enter a valid price.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    public double getPremiumPrice() {
        String premiumPrice = premiumPriceTextField.getText();
        if (premiumPrice.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Premium price field cannot be empty! Please enter a valid premium price.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
        try {
            double price = Double.parseDouble(premiumPrice);
            return price;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid premium price format! Please enter a valid price.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    public double getAmount() {
        String amount = amountTextField.getText();
        if (amount.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Amount field cannot be empty! Please enter a valid amount.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return 0;// not using -1, because in case of any error it add by one in the operations
        }
        try {
            double amt = Double.parseDouble(amount);

            if (amt < 0) {
                JOptionPane.showMessageDialog(null, "Amount cannot be negative! Please enter a valid amount.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return 0;// not using -1, because in case of any error it add by one in the operations
            }
            return amt;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid amount format! Please enter a valid amount.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return 0;// not using -1, because in case of any error it add by one in the operations
        }

    }

    public String getRemovalReason() {
        String removalReason = removalReasonTextField.getText().trim();
        if (removalReason.isEmpty()) {
            removalReason = null;

        }
        return removalReason;
    }

    public double getDiscount() {
        String discount = discountTextField.getText();
        if (discount.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Discount field cannot be empty! Please enter a valid discount.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
        try {
            double disc = Double.parseDouble(discount);
            return disc;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid discount format! Please enter a valid discount.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    // =============================================================================================

    /**
     * This method sets up an action listener for the planComboBox1 component.
     * When the user selects a plan from the combo box, it updates the
     * regPriceTextField
     * with the corresponding price based on the selected plan.
     * 
     */
    public void regPriceCheck() {
        planComboBox1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedPlan = planComboBox1.getSelectedItem().toString();

                if (selectedPlan.equals("Basic")) {
                    regPriceTextField.setText("6,500");
                } else if (selectedPlan.equals("Standard")) {
                    regPriceTextField.setText("12,500");
                } else if (selectedPlan.equals("Deluxe")) {
                    regPriceTextField.setText("18,500");
                }
            }
        });
    }

    /**
     * this methods clears all the input fields in the GUI.
     * It sets the text of each input field to an empty string and resets the
     * selected index of the combo boxes to the first item.
     * it also clears group selection.
     */

    private void clearInputFields() {
        idTextField.setText("");
        nameTextField.setText("");
        locationTextField.setText("");
        phoneTextField.setText("");
        emailTextField.setText("");
        referralTextField.setText("");
        trainerTextField.setText("");
        idTextField1.setText("");
        amountTextField.setText("");
        discountTextField.setText("");
        removalReasonTextField.setText("");
        premiumPriceTextField.setText("50,000");
        regPriceTextField.setText("6,500");

        planComboBox.setSelectedIndex(0);
        dayCombo.setSelectedIndex(0);
        monthCombo.setSelectedIndex(0);
        yearCombo.setSelectedIndex(0);
        startDayCombo.setSelectedIndex(0);
        startMonthCombo.setSelectedIndex(0);
        startYearCombo.setSelectedIndex(0);
        planComboBox1.setSelectedIndex(0);

        genderGroup.clearSelection();

    }

    /**
     * * This method checks the validity of the input fields in the GUI.
     * It verifies that the ID is a valid integer, checks for duplicate IDs,
     * and ensures that all required fields are filled.
     * 
     * @return true if all fields are valid, false otherwise.
     *         It shows error messages using JOptionPane if any validation fails.
     * 
     */
    private boolean fieldsValidatyCheck() {
        int id = getId1();
        if (id == -1)
            return false;

        for (GymMember member : members) {
            if (member.getId() == id) {
                JOptionPane.showMessageDialog(null, "Member ID already exists! Please input valid ID", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }

        if (getName().isEmpty() || getLocation().isEmpty() || getPhone().isEmpty() || getEmail().isEmpty()
                || getGender().isEmpty() || getDob().isEmpty() || getMembershipStartDate().isEmpty()
                || getPlan1().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all the fields", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * 
     * This method reverts a regular member's status by calling the
     * revertRegularMember
     * method of the RegularMember class.
     * It checks if the member is a regular member and if the ID matches the input
     * ID it reverts the member's status.
     * 
     * 
     */
    private void RevertRegularMember() {

        for (GymMember member : members) {
            if (member.getId() == getId()) {
                if (member instanceof RegularMember) {
                    RegularMember regMember = (RegularMember) member;
                    regMember.revertRegularMember(getRemovalReason());
                    JOptionPane.showMessageDialog(null, "Regular member reverted successfully!", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                JOptionPane.showMessageDialog(null,
                        "This is not a regular member! Please enter a regular member ID.", "Error",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }
        }
    }

    /**
     * This method reverts a premium member's status by calling the
     * revertPremiumMember
     * method of the PremiumMember class.
     * It checks if the member is a premium member and if the ID matches the input
     * ID it reverts the member's status.
     * 
     * 
     */

    private void RevertPremiumMember() {
        for (GymMember member : members) {
            if (member.getId() == getId()) {
                if (member instanceof PremiumMember) {
                    PremiumMember premMember = (PremiumMember) member;
                    premMember.revertPremiumMember();
                    JOptionPane.showMessageDialog(null, "Premium member reverted successfully!", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(null,
                        "This is not a premium member! Please enter a premium member ID.", "Error",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }
        }
    }

    /**
     * * This method handles the addition of a regular member to the gym system.
     * It checks the validity of the input fields and ensures that the referral
     * source
     * is not empty..
     * It creates a new RegularMember object with the provided details and adds it
     * to the members list.
     * It shows a success message using JOptionPane after adding the member.
     * 
     * 
     */

    private void handleAddRegularMember() {
        if (!fieldsValidatyCheck()) {
            return;
        }
        if (getReferralSource().isEmpty()) {
            return;
        }

        RegularMember newRegMember = new RegularMember(getId1(), getName(), getLocation(), getPhone(),
                getEmail(), getGender(), getDob(), getMembershipStartDate(), getReferralSource());

        members.add(newRegMember);

        JOptionPane.showMessageDialog(null, "Regular member added successfully!", "Success",
                JOptionPane.INFORMATION_MESSAGE);

        clearInputFields();
    }

    /**
     * This method handles the addition of a premium member to the gym system.
     * It checks the validity of the input fields and ensures that the trainer name
     * is not empty.
     * It creates a new PremiumMember object with the provided details and adds it
     * to the members list.
     * It shows a success message using JOptionPane after adding the member.
     */

    private void handleAddPremiumMember() {
        if (!fieldsValidatyCheck()) {
            return;
        }
        if (getTrainerName().isEmpty()) {
            return;
        }

        PremiumMember newPremiumMember = new PremiumMember(getId1(), getName(), getLocation(), getPhone(),
                getEmail(), getGender(), getDob(), getMembershipStartDate(), getTrainerName());

        members.add(newPremiumMember);

        JOptionPane.showMessageDialog(null, "Premium member added successfully!", "Success",
                JOptionPane.INFORMATION_MESSAGE);

        clearInputFields();
    }

    /**
     * this method handles the activation of a member's membership.
     * It checks if the member ID is valid and if the member is found in the list
     * of members it checks if the membership is already active or not .
     * And if is active Shows already active message through JOptionPane.
     * If the membership is inactive,it calls the activateMembership method and it
     * activates the membership and shows a success
     * message.
     * 
     */

    private void handleActivateMember() {
        int id = getId();
        if (id == -1)
            return;

        for (GymMember member : members) {
            if (member.getId() == id) {
                if (member.getIsActiveStatus()) {
                    JOptionPane.showMessageDialog(null, "Membership is already active!", "Info",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    member.activateMembership();
                    JOptionPane.showMessageDialog(null, "Membership activated successfully!", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                }

                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * this method handles the deactivation of a member's membership.
     * It checks if the member ID is valid and if the member is found in the list
     * of members it checks if the membership is already inactive or not .
     * And if is inactive Shows already inactive message through JOptionPane.
     * If the membership is active, it calls the deactivateMembership method and it
     * deactivates the membership and shows a success
     * message.
     * 
     */

    private void handleDeactivateMem() {
        int id = getId();
        if (id == -1)
            return;

        for (GymMember member : members) {
            if (member.getId() == id) {
                if (!member.getIsActiveStatus()) {
                    JOptionPane.showMessageDialog(null, "Membership is already inactive!", "Info",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    member.deactivateMembership();
                    JOptionPane.showMessageDialog(null, "Membership deactivated successfully!", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                }

                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * This method handles the marking of attendance for a member.
     * It checks if the member ID is valid and if the member is found in the list
     * of members, it checks if the membership is inactive or not .
     * And if is inactive Shows inactive message through JOptionPane.
     * If the membership is active, it calls the markAttendance method and it marks
     * the attendance and shows a success
     * message.
     * 
     */

    private void handleMarkAttendance() {
        int id = getId();
        if (id == -1)
            return;

        for (GymMember member : members) {
            if (member.getId() == id) {
                if (member.getIsActiveStatus()) {
                    member.markAttendance();
                    JOptionPane.showMessageDialog(null, "Attendance marked successfully!", "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                } else {
                    JOptionPane.showMessageDialog(null, "Membership is inactive! Cannot mark attendance.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * This method handles the reverting the status of a member.
     * It checks if the member ID is valid and if the member is found in the list
     * of members.
     * It creates a new JFrame for the revert member action and adds buttons for
     * reverting regular and premium members.
     * It shows an error message if the member ID is not found.
     * 
     */
    private void handleRevertMember() {
        int id = getId();
        if (id == -1)
            return;

        for (GymMember member : members) {
            if (member.getId() == id) {
                revertMemberFrame = new JFrame("Revert Member");
                revertMemberFrame.setSize(400, 300);
                revertMemberFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                revertMemberFrame.setLayout(null);

                revertRegularMemBtn = new JButton("Revert Regular Member");
                revertRegularMemBtn.setFont(new Font("Arial", Font.BOLD, 14));
                revertRegularMemBtn.setBounds(50, 50, 300, 50);
                revertMemberFrame.add(revertRegularMemBtn);

                revertPremiumMemBtn = new JButton("Revert Premium Member");
                revertPremiumMemBtn.setFont(new Font("Arial", Font.BOLD, 14));
                revertPremiumMemBtn.setBounds(50, 120, 300, 50);
                revertMemberFrame.add(revertPremiumMemBtn);

                revertMemberFrame.setLocationRelativeTo(frame);
                revertMemberFrame.setVisible(true);

                revertRegularMemBtn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        RevertRegularMember();
                        revertMemberFrame.dispose();
                    }
                });

                revertPremiumMemBtn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        RevertPremiumMember();
                        revertMemberFrame.dispose();
                    }
                });

                return;

            }
        }
        JOptionPane.showMessageDialog(null, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);

    }

    /**
     * This method handles the display of all members in the gym system.
     * It iterates through the list of members and appends their details to a
     * StringBuilder.
     * It shows a message if no members are found and updates the display area with
     * the member information.
     * 
     */

    private void handleDisplayMembers() {
        StringBuilder displayMemberInfo = new StringBuilder();
        if (members.isEmpty()) {
            displayMemberInfo.append("No members found.");
        } else {
            String header = String.format(
                    "| %-5s | %-20s | %-15s | %-12s | %-25s | %-8s | %-12s | %-15s | %-8s | %-8s | %-8s | %-12s | %-10s |\n",
                    "ID", "Name", "Location", "Phone", "Email", "Gender", "DOB", "Start Date", "Active", "Attendance",
                    "Points", "Type", "Plan");
            String separator = "-".repeat(header.length()) + "\n";

            displayMemberInfo.append(separator);
            displayMemberInfo.append(header);
            displayMemberInfo.append(separator);

            for (GymMember member : members) {
                String membershipType = (member instanceof RegularMember) ? "Regular" : "Premium";
                String plan = (member instanceof RegularMember) ? ((RegularMember) member).getPlan() : "N/A";

                String data_row = String.format(
                        "| %-5s | %-20s | %-15s | %-12s | %-25s | %-8s | %-12s | %-15s | %-8s | %-8s   | %-8s | %-12s | %-10s |\n",
                        member.getId(),
                        member.getName(),
                        member.getLocation(),
                        member.getPhone(),
                        member.getEmail(),
                        member.getGender(),
                        member.getDOB(),
                        member.getMembershipStartDate(),
                        member.getIsActiveStatus(),
                        member.getAttendance(),
                        member.getLoyaltyPoints(),
                        membershipType,
                        plan);

                displayMemberInfo.append(data_row);
                displayMemberInfo.append(separator);
            }
        }
        displayMemberInfoArea.setText(displayMemberInfo.toString());
    }

    /**
     * This method upgrades the membership plan of a regular member.
     * It first checks if the entered member ID is valid.
     * Then, it checks if the member is a RegularMember, is active, and is eligible
     * for an upgrade.
     * If all checks pass, it calls the upgradePlan method and shows a success
     * message.
     * Otherwise, it shows appropriate error or info messages.
     */
    private void handleUpgradePlan() {
        int id = getId();
        if (id == -1)
            return;

        for (GymMember member : members) {
            if (member.getId() == id) {
                if (member instanceof RegularMember) {
                    RegularMember regMember = (RegularMember) member;
                    if (regMember.getIsActiveStatus()) {
                        String message = regMember.upgradePlan(getPlan());
                        JOptionPane.showMessageDialog(null, message, "Upgrade Status", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Member is not active yet. Please activate the member first.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null,
                            "This is not a regular member! Please enter a regular member ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * This method calculates the discount for a premium member.
     * It checks if the entered member ID is valid and exists in the system,
     * then calls the calculateDiscount method from the PremiumMember class.
     */
    private void handleCalculateDiscount() {
        int id = getId();
        if (id == -1)
            return;

        for (GymMember member : members) {
            if (member.getId() == id) {
                if (member instanceof PremiumMember) {
                    PremiumMember premMember = (PremiumMember) member;
                    double discount = premMember.calculateDiscount();
                    discountTextField.setText(String.valueOf(discount));
                    JOptionPane.showMessageDialog(null, "Discount calculated: " + discount, "Discount",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "This is not a premium member! Please enter a premium member ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * This method handles the payment of the due amount for a premium member.
     * It first checks if the entered member ID is valid.
     * Then, it checks if the member is a PremiumMember and calls the payDueAmount
     * method.
     * It shows a success or error message based on the payment status.
     */

    private void handlePayDueAmount() {
        int id = getId();
        if (id == -1)
            return;

        for (GymMember member : members) {
            if (member.getId() == id) {
                if (member instanceof PremiumMember) {
                    PremiumMember premMember = (PremiumMember) member;
                    String message = premMember.payDueAmount(getAmount());
                    JOptionPane.showMessageDialog(null, message, "Payment Status", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "This is not a premium member! Please enter a premium member ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * This method handles the saving of member details to a file.
     * It creates a new file if it doesn't exist and writes the member details in a
     * formatted manner.
     * It shows a success message after saving the details.
     * If an error occurs during file operations, it shows an error message.
     */
    private void handleSaveToFile() {
        try {
            File file = new File("MemberDetails.txt");
            FileWriter writer = new FileWriter("MemberDetails.txt", true);// will append data if the value is true

            if (!file.exists()) {

                String header = String.format(
                        "| %-5s | %-20s | %-15s | %-15s | %-25s | %-20s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s |\n",
                        "ID", "Name", "Location", "Phone", "Email", "Membership Start Date", "Type", "Plan", "Price",
                        "Attendance", "Loyalty Points", "Active Status", "Full Payment");

                String separator = "-".repeat(header.length()) + "\n";

                writer.write(separator);
                writer.write(header);
                writer.write(separator);
            }

            for (GymMember member : members) {
                String membershipType = (member instanceof RegularMember) ? "Regular" : "Premium";
                String plan = (member instanceof RegularMember) ? ((RegularMember) member).getPlan() : "N/A";
                double price = (member instanceof RegularMember) ? ((RegularMember) member).getPrice() : 50000.0;

                String data_row = String.format(
                        "| %-5s | %-20s | %-15s | %-15s | %-25s | %-20s  | %-10s | %-10s | %-10s | %-10s | %-10s     | %-10s    | %-10s   |\n",
                        member.getId(),
                        member.getName(),
                        member.getLocation(),
                        member.getPhone(),
                        member.getEmail(),
                        member.getMembershipStartDate(),
                        membershipType,
                        plan,
                        price,
                        member.getAttendance(),
                        member.getLoyaltyPoints(),
                        member.getIsActiveStatus(),
                        price);

                writer.write(data_row);
                writer.write("-".repeat(data_row.length()) + "\n");
            }
            writer.close();
            JOptionPane.showMessageDialog(null, "Member details saved successfully to MemberDetails.txt!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving to file: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * This method handles the reading of member details from a file.
     * It creates a new JFrame to display the member details in a JTextArea.
     * It shows a success message after loading the details.
     * If an error occurs during file operations, it shows an error message.
     */

    private void handleReadFromFile() {
        try {
            File file = new File("MemberDetails.txt");
            Scanner scanner = new Scanner(file);
            StringBuilder content = new StringBuilder();

            while (scanner.hasNextLine()) {
                String data = scanner.nextLine();
                content.append(data).append("\n");
            }

            JFrame fileFrame = new JFrame("Member Details from File");
            fileFrame.setSize(1200, 600);
            fileFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JTextArea fileContentArea = new JTextArea();
            fileContentArea.setFont(new Font("Consolas", Font.PLAIN, 12));
            fileContentArea.setEditable(false);
            fileContentArea.setText(content.toString());

            JScrollPane scrollPane = new JScrollPane(fileContentArea);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

            fileFrame.add(scrollPane);
            fileFrame.setLocationRelativeTo(frame);
            fileFrame.setVisible(true);

            scanner.close();

            JOptionPane.showMessageDialog(null, "Member details loaded successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error reading from file: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new GymGUI();
    }
}
