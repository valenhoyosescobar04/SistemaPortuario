package cue.edu.co;

/**
 * Clase Principal - SistemaPortuario
 * Simula operaciones de gestión de contenedores en un puerto marítimo
 */
public class SistemaPortuario {

    public static void main(String[] args) {
        System.out.println("SISTEMA DE GESTION DE CONTENEDORES - PUERTO MARITIMO");
        System.out.println("=".repeat(55) + "\n");

        PilaContenedores columna = new PilaContenedores();

        // FASE 1: Descarga de contenedores del barco
        System.out.println("FASE 1: DESCARGA DE CONTENEDORES DEL BARCO");
        System.out.println("-".repeat(55) + "\n");

        columna.push(new Contenedor("CONT-001", "Refrigerado", 28.5, "Bogotá"));
        columna.push(new Contenedor("CONT-002", "Seco", 24.0, "Medellín"));
        columna.push(new Contenedor("CONT-003", "Frágil", 18.3, "Cali"));
        columna.push(new Contenedor("CONT-004", "Seco", 30.2, "Barranquilla"));

        columna.mostrarPila();

        // FASE 2: Consultar contenedor en la cima
        System.out.println("FASE 2: CONSULTAR CONTENEDOR EN LA CIMA");
        System.out.println("-".repeat(55) + "\n");

        Contenedor enLaCima = columna.peek();
        if (enLaCima != null) {
            System.out.println("Contenedor accesible: " + enLaCima);
            System.out.println();
        }

        // FASE 3: Retiro de contenedores (LIFO)
        System.out.println("FASE 3: RETIRO DE CONTENEDORES (LIFO)");
        System.out.println("-".repeat(55) + "\n");

        System.out.println("Cliente solicita retirar contenedor...");
        Contenedor retirado1 = columna.pop();
        System.out.println("Entregado: " + retirado1 + "\n");

        columna.mostrarPila();

        System.out.println("Otro cliente solicita su contenedor...");
        Contenedor retirado2 = columna.pop();
        System.out.println("Entregado: " + retirado2 + "\n");

        columna.mostrarPila();

        // FASE 4: Problema - Contenedor en el fondo
        System.out.println("FASE 4: PROBLEMA - CONTENEDOR EN EL FONDO");
        System.out.println("-".repeat(55) + "\n");

        System.out.println("Cliente necesita CONT-001 (está en el fondo)");
        System.out.println("Solución: Remover todos los contenedores de arriba\n");

        PilaContenedores pilaTemporaria = new PilaContenedores();

        System.out.println("Moviendo contenedores a área temporal...");
        while (!columna.isEmpty()) {
            Contenedor temp = columna.pop();
            if (temp.getId().equals("CONT-001")) {
                System.out.println("Contenedor CONT-001 encontrado y entregado.");
                System.out.println("-> " + temp + "\n");
                break;
            } else {
                pilaTemporaria.push(temp);
                System.out.println("Movido a temporal: " + temp.getId());
            }
        }

        System.out.println("\nDevolviendo contenedores a la columna...");
        while (!pilaTemporaria.isEmpty()) {
            Contenedor temp = pilaTemporaria.pop();
            columna.push(temp);
        }

        columna.mostrarPila();

        // FASE 5: Vaciar columna completamente
        System.out.println("FASE 5: VACIAR COLUMNA COMPLETAMENTE");
        System.out.println("-".repeat(55) + "\n");

        while (!columna.isEmpty()) {
            columna.pop();
        }

        columna.mostrarPila();

        System.out.println("Intentando desapilar de columna vacía...");
        columna.pop();

        System.out.println("\nSimulación completada.");
    }
}