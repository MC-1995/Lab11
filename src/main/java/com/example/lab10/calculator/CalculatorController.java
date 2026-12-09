package com.example.lab10.calculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;

public class CalculatorController {
    @FXML private TextField displayField;
    @FXML private AnchorPane root;

    private String currentInput = "0";
    private double previousValue = 0;
    private String operation = null;
    private boolean waitingForOperand = true;

    @FXML
    public void initialize() {
        displayField.setText(currentInput);
        root.setOnKeyPressed(this::handleKeyPressed);
        root.requestFocus();
    }

    private void handleKeyPressed(KeyEvent event) {
        KeyCode code = event.getCode();
        if (code.isDigitKey()) {
            appendDigit(code.getChar());
        } else if (code == KeyCode.PERIOD || code == KeyCode.DECIMAL) {
            appendDot();
        } else if (code == KeyCode.PLUS || code == KeyCode.ADD) {
            applyOperator("+");
        } else if (code == KeyCode.MINUS || code == KeyCode.SUBTRACT) {
            applyOperator("-");
        } else if (code == KeyCode.MULTIPLY) {
            applyOperator("*");
        } else if (code == KeyCode.DIVIDE) {
            applyOperator("/");
        } else if (code == KeyCode.ENTER) {
            calculateEquals();
        } else if (code == KeyCode.BACK_SPACE) {
            backspace();
        } else if (code == KeyCode.ESCAPE) {
            clear();
        }
        event.consume();
    }

    private void appendDigit(String digit) {
        if (waitingForOperand) {
            currentInput = digit;
            waitingForOperand = false;
        } else {
            if (currentInput.equals("0")) {
                currentInput = digit;
            } else {
                currentInput += digit;
            }
        }
        displayField.setText(currentInput);
    }

    private void appendDot() {
        if (waitingForOperand) {
            currentInput = "0.";
            waitingForOperand = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        displayField.setText(currentInput);
    }

    private void applyOperator(String op) {
        if (operation != null && !waitingForOperand) {
            calculate();
        }
        previousValue = Double.parseDouble(currentInput);
        operation = op;
        waitingForOperand = true;
    }

    private void calculateEquals() {
        if (operation != null && !waitingForOperand) {
            calculate();
        }
        operation = null;
        waitingForOperand = true;
    }

    private void calculate() {
        double current = Double.parseDouble(currentInput);
        double result = 0;
        switch (operation) {
            case "+": result = previousValue + current; break;
            case "-": result = previousValue - current; break;
            case "*": result = previousValue * current; break;
            case "/":
                if (current == 0) {
                    showError("Деление на ноль невозможно");
                    resetAfterError();
                    return;
                }
                result = previousValue / current;
                break;
            default: return;
        }
        currentInput = String.valueOf(result);
        displayField.setText(currentInput);
        previousValue = result;
        operation = null;
        waitingForOperand = true;
    }

    private void resetAfterError() {
        currentInput = "0";
        previousValue = 0;
        operation = null;
        waitingForOperand = true;
        displayField.setText("Ошибка");
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }

    private void clear() {
        currentInput = "0";
        previousValue = 0;
        operation = null;
        waitingForOperand = true;
        displayField.setText(currentInput);
    }

    private void backspace() {
        if (currentInput.length() > 1) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
        } else {
            currentInput = "0";
        }
        displayField.setText(currentInput);
    }

    @FXML
    private void onDigit(ActionEvent event) {
        String text = ((Button) event.getSource()).getText();
        if (text.equals(".")) {
            appendDot();
        } else {
            appendDigit(text);
        }
    }

    @FXML
    private void onOperator(ActionEvent event) {
        applyOperator(((Button) event.getSource()).getText());
    }

    @FXML
    private void onEquals(ActionEvent event) {
        calculateEquals();
    }

    @FXML
    private void onClear(ActionEvent event) {
        clear();
    }

    @FXML
    private void onBackspace(ActionEvent event) {
        backspace();
    }
}