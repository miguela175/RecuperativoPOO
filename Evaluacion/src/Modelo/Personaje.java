package Modelo;

public abstract class Personaje {
    protected String nombre;
    protected int nivel;
    protected String tipo;
    protected int vida;
    protected int mp;
    protected int velocidad;
    protected int defensa;
    protected String habilidadEspecial;

    public Personaje(String nombre, String tipo, int nivel, int vida, int mp) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
        this.vida = vida;
        this.mp = mp;
    }


    protected abstract void inicializarEstadisticasEspecificas();


    public abstract int getAtributoEspecial();
    public abstract String getNombreAtributoEspecial();

    public String getNombre() { return nombre; }
    public int getNivel() { return nivel; }
    public String getTipo() { return tipo; }
    public int getVida() { return vida; }
    public int getMp() { return mp; }
    public int getVelocidad() { return velocidad; }
    public int getDefensa() { return defensa; }
    public String getHabilidadEspecial() { return habilidadEspecial; }


    public void setNivel(int nivel) { this.nivel = nivel; }
    public void setVida(int vida) { this.vida = vida; }
    public void setMp(int mp) { this.mp = mp; }
    public void setVelocidad(int velocidad) { this.velocidad = velocidad; }
    public void setDefensa(int defensa) { this.defensa = defensa; }


    public void atacar() {
        System.out.println(nombre + " está atacando!");
    }

    public void mover() {
        System.out.println(nombre + " se está moviendo!");
    }

    public void defender() {
        System.out.println(nombre + " se está defendiendo!");
    }

    public void usarHabilidad() {
        System.out.println(nombre + " usa habilidad especial: " + habilidadEspecial);
    }
}