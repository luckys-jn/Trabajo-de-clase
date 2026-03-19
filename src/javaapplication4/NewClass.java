package javaapplication4;

// Clase ArbolNavidad
class ArbolNavidad {
    private int altura;
    private String color;
    private int numeroLuces;
    private boolean tieneEstrella;
    private String tipoArbol;

    public ArbolNavidad() {}

    public ArbolNavidad(int altura, String color, int numeroLuces, boolean tieneEstrella, String tipoArbol) {
        this.altura = altura;
        this.color = color;
        this.numeroLuces = numeroLuces;
        this.tieneEstrella = tieneEstrella;
        this.tipoArbol = tipoArbol;
    }

    public ArbolNavidad(int altura, String color) {
        this.altura = altura;
        this.color = color;
    }

    // Getters y Setters
    public int getAltura() { return altura; }
    public void setAltura(int altura) { this.altura = altura; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getNumeroLuces() { return numeroLuces; }
    public void setNumeroLuces(int numeroLuces) { this.numeroLuces = numeroLuces; }

    public boolean isTieneEstrella() { return tieneEstrella; }
    public void setTieneEstrella(boolean tieneEstrella) { this.tieneEstrella = tieneEstrella; }

    public String getTipoArbol() { return tipoArbol; }
    public void setTipoArbol(String tipoArbol) { this.tipoArbol = tipoArbol; }

    // Métodos
    public void encenderLuces() { System.out.println("Luces encendidas"); }
    public void apagarLuces() { System.out.println("Luces apagadas"); }
    public void decorar() { System.out.println("Árbol decorado"); }
    public void mostrarInfo() { System.out.println("Árbol color " + color); }
    public void mostrarInfo(String msg) { System.out.println(msg + " " + color); }
}

// Clase BugsBunnyBebe
class BugsBunnyBebe {
    private String nombre;
    private int edad;
    private String colorPelaje;
    private boolean usaPañal;
    private String comidaFavorita;

    public BugsBunnyBebe() {}

    public BugsBunnyBebe(String nombre, int edad, String colorPelaje, boolean usaPañal, String comidaFavorita) {
        this.nombre = nombre;
        this.edad = edad;
        this.colorPelaje = colorPelaje;
        this.usaPañal = usaPañal;
        this.comidaFavorita = comidaFavorita;
    }

    public BugsBunnyBebe(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters & Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getColorPelaje() { return colorPelaje; }
    public void setColorPelaje(String colorPelaje) { this.colorPelaje = colorPelaje; }

    public boolean isUsaPañal() { return usaPañal; }
    public void setUsaPañal(boolean usaPañal) { this.usaPañal = usaPañal; }

    public String getComidaFavorita() { return comidaFavorita; }
    public void setComidaFavorita(String comidaFavorita) { this.comidaFavorita = comidaFavorita; }

    // Métodos
    public void reir() { System.out.println("Bugs bebé ríe"); }
    public void llorar() { System.out.println("Bugs bebé llora"); }
    public void comer() { System.out.println("Come " + comidaFavorita); }
    public void gatear() { System.out.println("Está gateando"); }
    public void mostrarInfo() { System.out.println(nombre); }
    public void mostrarInfo(String msg) { System.out.println(msg + " " + nombre); }
}

// Clase HomeroSimpson
class HomeroSimpson {
    private String nombre;
    private int edad;
    private String trabajo;
    private String comidaFavorita;
    private boolean leGustaCerveza;

    public HomeroSimpson() {}

    public HomeroSimpson(String nombre, int edad, String trabajo, String comidaFavorita, boolean leGustaCerveza) {
        this.nombre = nombre;
        this.edad = edad;
        this.trabajo = trabajo;
        this.comidaFavorita = comidaFavorita;
        this.leGustaCerveza = leGustaCerveza;
    }

    public HomeroSimpson(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters & Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getTrabajo() { return trabajo; }
    public void setTrabajo(String trabajo) { this.trabajo = trabajo; }

    public String getComidaFavorita() { return comidaFavorita; }
    public void setComidaFavorita(String comidaFavorita) { this.comidaFavorita = comidaFavorita; }

    public boolean isLeGustaCerveza() { return leGustaCerveza; }
    public void setLeGustaCerveza(boolean leGustaCerveza) { this.leGustaCerveza = leGustaCerveza; }

    // Métodos
    public void trabajar() { System.out.println("Trabajando"); }
    public void comer() { System.out.println("Comiendo " + comidaFavorita); }
    public void dormir() { System.out.println("Durmiendo"); }
    public void verTV() { System.out.println("Viendo TV"); }
    public void mostrarInfo() { System.out.println(nombre); }
    public void mostrarInfo(String msg) { System.out.println(msg + " " + nombre); }
}