package controller;

import View.ConsolaView;

// CLASE CENTRAL

public class AppController {

    // Instanciamos los controladores de cada entidad.
    private ConsolaView view = new ConsolaView();
    private UsuarioController usuarioController = new UsuarioController();
    private RecursoController recursoController = new RecursoController();
    private HorarioController horarioController = new HorarioController();
    private ReservaController reservaController = new ReservaController();
    private DisponibleEnController disponibleEnController = new DisponibleEnController();

    public void iniciarApp() {
        int opcion = -1;

        // Bucle principal: Mantiene la aplicación hasta que el usuario elige salir.
        while (opcion != 0) {
            // Delegamos a la Vista la responsabilidad de mostrar el menú y capturar la opción.
            opcion = view.mostrarMenuPrincipal();

            // Estructura de control
            switch (opcion) {
                case 1:
                    // La clase madre delega el poder a cada una de sus subclases
                    usuarioController.iniciar();
                    break;
                case 2:
                    recursoController.iniciar();
                    break;
                case 3:
                    horarioController.iniciar();
                    break;
                case 4:
                    reservaController.iniciar();
                    break;
                case 5:
                    disponibleEnController.iniciar();
                    break;
                case 0:
                    System.out.println("Saliendo de la aplicación.");
                    break;
                default:
                    System.out.println("Opción no válida. Introduce un número del menú.");
                    break;
            }
        }
    }
}