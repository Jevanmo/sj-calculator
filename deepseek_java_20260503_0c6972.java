import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * A simple calculator application using Java Swing
 * Supports addition, subtraction, multiplication, and division
 */
public class SimpleCalculator extends JFrame implements ActionListener {
    
    // UI Components
    private JTextField displayField;      // Text field to show input and results
    private JButton[] numberButtons;      // Array for number buttons (0-9)
    private JButton[] operatorButtons;    // Array for operator buttons (+, -, ×, ÷)
    private JButton equalsButton;         // Equals button (=)
    private JButton clearButton;          // Clear button (C)
    private JButton decimalButton;        // Decimal point button (.)
    
    // Calculator logic variables
    private double firstNumber = 0;       // Stores the first operand
    private double secondNumber = 0;      // Stores the second operand
    private String currentOperator = "";  // Stores the current operator
    private boolean isNewInput = true;    // Tracks if we're starting a new number
    
    /**
     * Constructor - Sets up the calculator UI
     */
    public SimpleCalculator() {
        // Set up the main window
        setTitle("Simple Calculator");           // Window title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit app when window closes
        setLayout(new BorderLayout(10, 10));    // Border layout with gaps
        setSize(350, 450);                       // Window size
        setLocationRelativeTo(null);             // Center window on screen
        
        // Create and add the display field at the top
        displayField = new JTextField();
        displayField.setFont(new Font("Arial", Font.BOLD, 24));  // Large font
        displayField.setHorizontalAlignment(JTextField.RIGHT);   // Right-align text
        displayField.setEditable(false);          // User cannot type directly
        displayField.setBackground(Color.WHITE);
        add(displayField, BorderLayout.NORTH);    // Add to top of border layout
        
        // Create the panel for buttons (center area)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));  // 5x4 grid with gaps
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Initialize button arrays
        numberButtons = new JButton[10];          // 0-9
        operatorButtons = new JButton[4];         // 4 operators
        
        // Create number buttons (0-9)
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].setFont(new Font("Arial", Font.BOLD, 18));
            numberButtons[i].addActionListener(this);  // Register for click events
            numberButtons[i].setFocusPainted(false);   // Remove focus border
        }
        
        // Create operator buttons
        String[] operators = {"+", "-", "×", "÷"};
        for (int i = 0; i < operators.length; i++) {
            operatorButtons[i] = new JButton(operators[i]);
            operatorButtons[i].setFont(new Font("Arial", Font.BOLD, 18));
            operatorButtons[i].setBackground(new Color(255, 200, 100)); // Light orange
            operatorButtons[i].addActionListener(this);
            operatorButtons[i].setFocusPainted(false);
        }
        
        // Create equals button
        equalsButton = new JButton("=");
        equalsButton.setFont(new Font("Arial", Font.BOLD, 18));
        equalsButton.setBackground(new Color(100, 200, 100)); // Light green
        equalsButton.addActionListener(this);
        equalsButton.setFocusPainted(false);
        
        // Create clear button
        clearButton = new JButton("C");
        clearButton.setFont(new Font("Arial", Font.BOLD, 18));
        clearButton.setBackground(new Color(255, 100, 100)); // Light red
        clearButton.addActionListener(this);
        clearButton.setFocusPainted(false);
        
        // Create decimal button
        decimalButton = new JButton(".");
        decimalButton.setFont(new Font("Arial", Font.BOLD, 18));
        decimalButton.addActionListener(this);
        decimalButton.setFocusPainted(false);
        
        // Add buttons to the panel in the correct order
        // Row 1: 7, 8, 9, ÷
        buttonPanel.add(numberButtons[7]);
        buttonPanel.add(numberButtons[8]);
        buttonPanel.add(numberButtons[9]);
        buttonPanel.add(operatorButtons[3]);  // ÷
        
        // Row 2: 4, 5, 6, ×
        buttonPanel.add(numberButtons[4]);
        buttonPanel.add(numberButtons[5]);
        buttonPanel.add(numberButtons[6]);
        buttonPanel.add(operatorButtons[2]);  // ×
        
        // Row 3: 1, 2, 3, -
        buttonPanel.add(numberButtons[1]);
        buttonPanel.add(numberButtons[2]);
        buttonPanel.add(numberButtons[3]);
        buttonPanel.add(operatorButtons[1]);  // -
        
        // Row 4: 0, ., C, +
        buttonPanel.add(numberButtons[0]);
        buttonPanel.add(decimalButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(operatorButtons[0]);  // +
        
        // Row 5: Empty, Empty, Empty, =
        buttonPanel.add(new JLabel());  // Empty cell for spacing
        buttonPanel.add(new JLabel());  // Empty cell for spacing
        buttonPanel.add(new JLabel());  // Empty cell for spacing
        buttonPanel.add(equalsButton);
        
        // Add button panel to the center of the window
        add(buttonPanel, BorderLayout.CENTER);
        
        // Initialize display
        displayField.setText("0");
    }
    
    /**
     * Handles all button click events
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Handle number buttons (0-9)
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                appendToDisplay(String.valueOf(i));
                return;
            }
        }
        
        // Handle decimal point
        if (e.getSource() == decimalButton) {
            appendToDisplay(".");
            return;
        }
        
        // Handle clear button
        if (e.getSource() == clearButton) {
            clearAll();
            return;
        }
        
        // Handle operator buttons
        for (int i = 0; i < operatorButtons.length; i++) {
            if (e.getSource() == operatorButtons[i]) {
                handleOperator(operatorButtons[i].getText());
                return;
            }
        }
        
        // Handle equals button
        if (e.getSource() == equalsButton) {
            calculateResult();
        }
    }
    
    /**
     * Appends a value to the display
     * @param value The value to append (digit or decimal point)
     */
    private void appendToDisplay(String value) {
        String currentText = displayField.getText();
        
        // If starting new input, replace display instead of appending
        if (isNewInput) {
            displayField.setText(value);
            isNewInput = false;
        } else {
            // Don't allow multiple decimal points
            if (value.equals(".") && currentText.contains(".")) {
                return;
            }
            displayField.setText(currentText + value);
        }
    }
    
    /**
     * Handles operator button clicks
     * @param operator The operator clicked (+, -, ×, ÷)
     */
    private void handleOperator(String operator) {
        // If there's already an operator, calculate first
        if (!currentOperator.isEmpty() && !isNewInput) {
            calculateResult();
        }
        
        // Store the first number and operator
        try {
            firstNumber = Double.parseDouble(displayField.getText());
            currentOperator = operator;
            isNewInput = true;  // Ready for second number input
        } catch (NumberFormatException e) {
            displayField.setText("Error");
            clearAll();
        }
    }
    
    /**
     * Performs the calculation based on the stored operator and numbers
     */
    private void calculateResult() {
        if (currentOperator.isEmpty()) {
            return;  // No operator to calculate
        }
        
        try {
            // Get the second number
            secondNumber = Double.parseDouble(displayField.getText());
            double result = 0;
            boolean error = false;
            
            // Perform the calculation based on the operator
            switch (currentOperator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "×":
                    result = firstNumber * secondNumber;
                    break;
                case "÷":
                    // Handle division by zero
                    if (secondNumber == 0) {
                        displayField.setText("Error: Division by zero");
                        error = true;
                    } else {
                        result = firstNumber / secondNumber;
                    }
                    break;
            }
            
            // Display the result
            if (!error) {
                // Check if result is an integer to display nicely
                if (result == (long) result) {
                    displayField.setText(String.valueOf((long) result));
                } else {
                    displayField.setText(String.valueOf(result));
                }
            }
            
            // Reset for next calculation
            currentOperator = "";
            isNewInput = true;
            
        } catch (NumberFormatException e) {
            displayField.setText("Error");
            clearAll();
        }
    }
    
    /**
     * Clears all calculator state and resets display to 0
     */
    private void clearAll() {
        firstNumber = 0;
        secondNumber = 0;
        currentOperator = "";
        isNewInput = true;
        displayField.setText("0");
    }
    
    /**
     * Main method - Entry point of the application
     */
    public static void main(String[] args) {
        // Use SwingUtilities.invokeLater to ensure proper threading
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Create and show the calculator
                SimpleCalculator calculator = new SimpleCalculator();
                calculator.setVisible(true);
            }
        });
    }
}