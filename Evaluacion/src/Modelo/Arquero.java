package Modelo;

public class Arquero extends Personaje {
    private int precision;

    public Arquero(String nombre, int nivel, int vida, int mp) {
        super(nombre, "Arquero", nivel, vida, mp);
        inicializarEstadisticasEspecificas();
    }

    @Override
    protected void inicializarEstadisticasEspecificas() {

        this.velocidad = 70;
        this.defensa = 40;
        this.precision = 90;
        this.habilidadEspecial = "Lluvia de Flechas";
    }

    @Override
    public int getAtributoEspecial() {
        return precision;
    }

    @Override
    public String getNombreAtributoEspecial() {
        return "Precisión";
    }
}