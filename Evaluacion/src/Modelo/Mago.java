package Modelo;

public class Mago extends Personaje {
    private int magia;

    public Mago(String nombre, int nivel, int vida, int mp) {
        super(nombre, "Mago", nivel, vida, mp);
        inicializarEstadisticasEspecificas();
    }

    @Override
    protected void inicializarEstadisticasEspecificas() {

        this.velocidad = 40;
        this.defensa = 30;
        this.magia = 150;
        this.habilidadEspecial = "Bola de Fuego";
    }

    @Override
    public int getAtributoEspecial() {
        return magia;
    }

    @Override
    public String getNombreAtributoEspecial() {
        return "Magia";
    }
}