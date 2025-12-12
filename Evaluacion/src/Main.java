import Controlador.ControladorJuego;
import Vista.PantallaPrincipal;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            ControladorJuego controlador = new ControladorJuego();
            PantallaPrincipal pantalla = new PantallaPrincipal(controlador);
            pantalla.setVisible(true);
        });
    }
}