package com.example.interfacesworkspaceut5.UT4_FXML.AC_Calculator;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class HelloController {

    @FXML
    private Button btn0;

    @FXML
    private Button btn1;

    @FXML
    private Button btn2;

    @FXML
    private Button btn3;

    @FXML
    private Button btn4;

    @FXML
    private Button btn5;

    @FXML
    private Button btn6;

    @FXML
    private Button btn7;

    @FXML
    private Button btn8;

    @FXML
    private Button btn9;

    @FXML
    private Button btnCero;

    @FXML
    private Button btnDivi;

    @FXML
    private Button btnIgual;

    @FXML
    private Button btnMulti;

    @FXML
    private Button btnRestar;

    @FXML
    private Button btnSumar;

    @FXML
    private TextField txtResults1;

    @FXML
    private TextField txtResults2;

    @FXML
    void pressCero(ActionEvent event) {
        //Pongo a cero el numero de abajo
        if (!txtResults1.getText().isEmpty()) {
            //Mantengo el operador seleccionado
            String operador = txtResults1.getText().split(" ")[0];
            if (operador != null) {
                switch (operador) {
                    case "+":
                        txtResults1.setText(operador + " ");
                        break;
                    case "-":
                        txtResults1.setText(operador + " ");
                        break;
                    case "x":
                        txtResults1.setText(operador + " ");
                        break;
                    case "/":
                        txtResults1.setText(operador + " ");
                        break;
                    default:
                        txtResults1.setText("");
                        break;
                }
            } else {
                txtResults1.setText("");
            }
        } else {
            //pongo a cero el numero de arriba
            //No llega a este else
            txtResults2.setText("");
        }
    }

    @FXML
    void pressEquals(ActionEvent event) {
        double op1 = Double.parseDouble(txtResults2.getText());
        double op2 = Double.parseDouble(txtResults1.getText().split(" ")[1]);
        String operacion = txtResults1.getText().split(" ")[0];

        double result = 0;
        int resultado = 0;
        txtResults2.appendText(" " + txtResults1.getText());

        switch (operacion) {
            case "+":
                result = op1 + op2;
                break;
            case "-":
                result = op1 - op2;
                break;
            case "x":
                result = op1 * op2;
                break;
            case "/":
                result = op1 / op2;
                break;
            default:
                txtResults1.setText("Error");
                break;
        }

        if (result % 2 == 0) {
            resultado = (int) result;
            txtResults1.setText(String.valueOf(resultado));
        } else {
            txtResults1.setText(String.valueOf(result));
        }
    }

    @FXML
    void pressNum(ActionEvent event) {
        Button btnNum = (Button) event.getSource();
        txtResults1.appendText(btnNum.getText());
    }

    @FXML
    void pressOperador(ActionEvent event) {
        Button btnOperador = (Button) event.getSource();
        String operacion = txtResults1.getText().split(" ")[0];
        if(operacion!="") {
            switch (operacion) {
                case "+":
                    txtResults1.setText(btnOperador.getText() + " ");
                    break;
                case "-":
                    txtResults1.setText(btnOperador.getText() + " ");
                    break;
                case "x":
                    txtResults1.setText(btnOperador.getText() + " ");
                    break;
                case "/":
                    txtResults1.setText(btnOperador.getText() + " ");
                    break;
                default:
                    txtResults2.setText(txtResults1.getText());
                    txtResults1.setText(btnOperador.getText() + " ");
                    break;
            }
        }
    }

    @FXML
    void btnCerrar(MouseEvent event) {
        Platform.exit();
    }

}
