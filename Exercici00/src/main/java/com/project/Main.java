package com.project;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        // Carga el archivo FXML de la interfaz gráfica
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/assets/CalculadoraView.fxml"));

        // Crea la escena a partir del FXML cargado
        Scene scene = new Scene(loader.load());

        // Configura el título de la ventana
        primaryStage.setTitle("Calculadora JavaFX (MVC)");

        // Asigna la escena a la ventana principal
        primaryStage.setScene(scene);

        // Muestra la ventana
        primaryStage.show();
    }

    public static void main(String[] args) {

        launch(args);
    }
}