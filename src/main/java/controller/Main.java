package controller;

public class Main {
    public static void main(String[] resignation) {
        // Arrancamos el flujo de la aplicación llamando al controlador principal
        controller.AppController appController = new controller.AppController();
        appController.iniciarApp();
    }
}