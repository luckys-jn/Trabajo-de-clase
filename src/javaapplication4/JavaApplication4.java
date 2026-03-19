package javaapplication4;

public class JavaApplication4 {
    public static void main(String[] args) {

        ArbolNavidad arbol = new ArbolNavidad(150, "Verde", 80, true, "Pino");
        BugsBunnyBebe bugs = new BugsBunnyBebe("Bugs", 1, "Gris", true, "Zanahoria");
        HomeroSimpson homero = new HomeroSimpson("Homero", 39, "Planta Nuclear", "Donas", true);

        // Imprimir un atributo de cada objeto
        System.out.println(arbol.getColor());
        System.out.println(bugs.getNombre());
        System.out.println(homero.getComidaFavorita());
    }
}