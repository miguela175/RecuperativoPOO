package Modelo;

public class Caballero extends Personaje {
    private int fuerza;

    public Caballero(String nombre, int nivel, int vida, int mp) {
        super(nombre, "Caballero", nivel, vida, mp);
        inicializarEstadisticasEspecificas();
    }

    @Override
    protected void inicializarEstadisticasEspecificas() {

        this.velocidad = 50;
        this.defensa = 80;
        this.fuerza = 120;
        this.habilidadEspecial = "Golpe de Escudo";
    }

    @Override
    public int getAtributoEspecial() {
        return fuerza;
    }

    @Override
    public String getNombreAtributoEspecial() {
        return "Fuerza";
    }
}