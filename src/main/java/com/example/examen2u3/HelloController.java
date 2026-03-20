package com.example.examen2u3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

import javax.swing.*;

public class HelloController {
    @FXML
    private Label respuesta;
    @FXML
    private TextField txt1;
    @FXML
    private TextField txt2;
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle resctangulo;
    @FXML
    private Rectangle cuadrado;

    @FXML
    public void onCirculo(){
        circulo.setVisible(true);
        cuadrado.setVisible(false);
    }
    @FXML
    public void onRectangulo(){
        resctangulo.setVisible(true);
        circulo.setVisible(false);
    }
    @FXML
    public void onCuadrado(){
        cuadrado.setVisible(true);
        resctangulo.setVisible(false);
    }

    @FXML
    public void onLimpiar(){
        cuadrado.setVisible(false);
        resctangulo.setVisible(false);
        circulo.setVisible(false);
        respuesta.setVisible(false);
    }

    @FXML
    public void onArea(){
    double rec1 = Double.parseDouble(txt1.getText());
    double rec2 = Double.parseDouble(txt2.getText());
    double res =  rec1*rec2;
    double res2 = (rec1*rec1)*3.1416;
    double res3 = rec1*rec1;
    respuesta.setText("respuesta"+res);
    respuesta.setText("respuesta "+res2);
    respuesta.setText("respuesta "+res3);
    }
}
