package com.project;

// Importación de los componentes JavaFX que se utilizan en el controlador
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

// Clase controladora asociada a la vista FXML
public class Controller {

    // Campo de texto para introducir el primer número
    @FXML
    private TextField inputNum1;

    // Campo de texto para introducir el segundo número
    @FXML
    private TextField inputNum2;

    // ComboBox que permite seleccionar la operación matemática
    @FXML
    private ComboBox<String> comboOperacio;

    // Etiqueta donde se mostrará el resultado
    @FXML
    private Label lblResultat;

    // Método que se ejecuta automáticamente al cargar la ventana
    @FXML
    public void initialize() {

        // Añade las operaciones disponibles al ComboBox
        comboOperacio.getItems().addAll("+", "-", "*", "/");

        // Establece la suma como operación por defecto
        comboOperacio.setValue("+");
    }

    // Método ejecutado al pulsar el botón Calcular
    @FXML
    private void onCalcularClick() {

        try {
            // Obtiene y convierte los valores introducidos por el usuario
            double num1 = Double.parseDouble(inputNum1.getText());
            double num2 = Double.parseDouble(inputNum2.getText());

            // Obtiene la operación seleccionada
            String operacio = comboOperacio.getValue();

            // Variable que almacenará el resultado
            double resultat = 0;

            // Realiza la operación correspondiente
            switch (operacio) {

                case "+":
                    resultat = num1 + num2;
                    break;

                case "-":
                    resultat = num1 - num2;
                    break;

                case "*":
                    resultat = num1 * num2;
                    break;

                case "/":

                    // Comprueba división por cero
                    if (num2 == 0) {
                        lblResultat.setText("Error: Divisió per zero");
                        return;
                    }

                    resultat = num1 / num2;
                    break;
            }

            // Muestra el resultado en la etiqueta
            lblResultat.setText("Resultat: " + resultat);

        } catch (NumberFormatException ex) {

            // Se ejecuta si el usuario introduce texto no numérico
            lblResultat.setText("Error: Introdueix números vàlids");
        }
    }
}