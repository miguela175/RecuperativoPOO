package Controlador;

import Modelo.*;
import java.util.ArrayList;

public class ControladorJuego {
    private ArrayList<Personaje> inventario;
    private Personaje personajeSeleccionado;
    private ArrayList<String> registroAcciones;

    public ControladorJuego() {
        this.inventario = new ArrayList<>();
        this.registroAcciones = new ArrayList<>();
    }


    public void crearPersonaje(String nombre, String tipo, int nivel, int hp, int mp) {
        Personaje personaje = null;

        switch (tipo) {
            case "Mago":
                personaje = new Mago(nombre, nivel, hp, mp);
                break;
            case "Arquero":
                personaje = new Arquero(nombre, nivel, hp, mp);
                break;
            case "Caballero":
                personaje = new Caballero(nombre, nivel, hp, mp);
                break;
            default:
                System.out.println("Tipo de personaje no válido: " + tipo);
                return;
        }

        if (personaje != null) {

            inventario.add(personaje);


            agregarAccion("Personaje creado: " + nombre + " (" + tipo + ") - Nivel: " + nivel);
        }
    }


    public ArrayList<Personaje> getInventario() {
        return new ArrayList<>(inventario);
    }


    public void seleccionarPersonaje(Personaje personaje) {
        this.personajeSeleccionado = personaje;
        if (personaje != null) {
            agregarAccion("Personaje seleccionado: " + personaje.getNombre());
        }
    }


    public Personaje getPersonajeSeleccionado() {
        return personajeSeleccionado;
    }


    public void ejecutarAccion(String accion) {
        if (personajeSeleccionado == null) {
            agregarAccion("ERROR: No hay personaje seleccionado para " + accion);
            return;
        }


        switch (accion) {
            case "Atacar":
                personajeSeleccionado.atacar();
                agregarAccion(personajeSeleccionado.getNombre() + " realizó un ataque");
                break;
            case "Mover":
                personajeSeleccionado.mover();
                agregarAccion(personajeSeleccionado.getNombre() + " se movió");
                break;
            case "Defender":
                personajeSeleccionado.defender();
                agregarAccion(personajeSeleccionado.getNombre() + " se defendió");
                break;
            case "Habilidad":
                personajeSeleccionado.usarHabilidad();
                agregarAccion(personajeSeleccionado.getNombre() + " usó: " +
                        personajeSeleccionado.getHabilidadEspecial());
                break;
            default:
                agregarAccion("Acción desconocida: " + accion);
        }
    }

    public void agregarAccion(String accion) {
        registroAcciones.add(accion);


        if (registroAcciones.size() > 50) {
            registroAcciones.remove(0);
        }
    }


    public ArrayList<String> getRegistroAcciones() {
        return new ArrayList<>(registroAcciones);
    }


    public void limpiarRegistro() {
        registroAcciones.clear();
        agregarAccion("Registro de acciones limpiado");
    }


    public Personaje buscarPersonaje(String nombre) {
        for (Personaje p : inventario) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }


    public Personaje getPersonajePorIndice(int index) {
        if (index >= 0 && index < inventario.size()) {
            return inventario.get(index);
        }
        return null;
    }


    public boolean eliminarPersonaje(Personaje personaje) {
        if (inventario.contains(personaje)) {
            inventario.remove(personaje);
            agregarAccion("Personaje eliminado: " + personaje.getNombre());


            if (personajeSeleccionado == personaje) {
                personajeSeleccionado = null;
            }
            return true;
        }
        return false;
    }


    public boolean tienePersonajes() {
        return !inventario.isEmpty();
    }


    public int getCantidadPersonajes() {
        return inventario.size();
    }


    public String getEstadisticasPersonaje() {
        if (personajeSeleccionado == null) {
            return "No hay personaje seleccionado";
        }

        Personaje p = personajeSeleccionado;
        StringBuilder stats = new StringBuilder();

        stats.append("=== ").append(p.getNombre()).append(" ===\n");
        stats.append("Tipo: ").append(p.getTipo()).append("\n");
        stats.append("Nivel: ").append(p.getNivel()).append("\n");
        stats.append("Vida: ").append(p.getVida()).append("\n");
        stats.append("MP: ").append(p.getMp()).append("\n");
        stats.append("Velocidad: ").append(p.getVelocidad()).append("\n");
        stats.append("Defensa: ").append(p.getDefensa()).append("\n");
        stats.append(p.getNombreAtributoEspecial()).append(": ").append(p.getAtributoEspecial()).append("\n");
        stats.append("Habilidad Especial: ").append(p.getHabilidadEspecial()).append("\n");

        return stats.toString();
    }


    public String getEstadisticasDePersonaje(Personaje p) {
        if (p == null) {
            return "Personaje no encontrado";
        }

        StringBuilder stats = new StringBuilder();

        stats.append("=== ").append(p.getNombre()).append(" ===\n");
        stats.append("Tipo: ").append(p.getTipo()).append("\n");
        stats.append("Nivel: ").append(p.getNivel()).append("\n");
        stats.append("Vida: ").append(p.getVida()).append("\n");
        stats.append("MP: ").append(p.getMp()).append("\n");
        stats.append("Velocidad: ").append(p.getVelocidad()).append("\n");
        stats.append("Defensa: ").append(p.getDefensa()).append("\n");
        stats.append(p.getNombreAtributoEspecial()).append(": ").append(p.getAtributoEspecial()).append("\n");
        stats.append("Habilidad Especial: ").append(p.getHabilidadEspecial()).append("\n");

        return stats.toString();
    }


    public void actualizarEstadisticas(Personaje personaje, int nivel, int vida, int mp) {
        if (personaje != null) {
            personaje.setNivel(nivel);
            personaje.setVida(vida);
            personaje.setMp(mp);
            agregarAccion("Estadísticas actualizadas para: " + personaje.getNombre());
        }
    }


    public void reiniciarJuego() {
        inventario.clear();
        personajeSeleccionado = null;
        registroAcciones.clear();
        agregarAccion("Juego reiniciado");
    }
}