package com.example.examen2u3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle resctangulo;
    @FXML
    private Rectangle cuadrado;
    @FXML
    public void onCirculo(){
        circulo.setVisible(true);
    }
    @FXML
    public void onRectangulo(){
        resctangulo.setVisible(true);
    }
    @FXML
    public void onCuadrado(){
        cuadrado.setVisible(true);
    }

    @FXML
    public void onLimpiar(){
        circulo.setVisible(false);
        resctangulo.setVisible(false);
        cuadrado.setVisible(false);
    }

    @FXML
    public void onArea(){

    }
}
