package exp2semana5;

import java.util.*;

public class Exp2_Daniel_Caballero_S5 {

    // 3 Variables estáticas para estadísticas globales
    static int totalEntradasVendidas = 0;
    static double totalIngresos = 0;
    static String nombreTeatro = "Teatro Moro";

    // Clase interna para representar una entrada
    static class Entrada {
        // 4 variables de instancia
        int numero;
        String ubicacion;
        String tipoCliente;
        double precioFinal;

        // Constructor de la clase Entrada
        Entrada(int numero, String ubicacion, String tipoCliente, double precioFinal) {
            this.numero = numero;
            this.ubicacion = ubicacion;
            this.tipoCliente = tipoCliente;
            this.precioFinal = precioFinal;
        }

        // Método para mostrar los datos de la entrada (al buscar)
        void mostrar() {
            System.out.println("Número: " + numero + ", Ubicación: " + ubicacion +
                    ", Tipo Cliente: " + tipoCliente + ", Precio Final: $" + precioFinal);
        }
    }

    // Variables para datos persistentes
    List<Entrada> entradasVendidas = new ArrayList<>();
    int capacidadSala = 100;
    double precioBase = 10000;
    Scanner scanner = new Scanner(System.in);

    // Método principal que inicia el sistema
    public void iniciarSistema() {
        int opcion;
        do {
            System.out.println("\n..:: Menú "+nombreTeatro+"::..");
            System.out.println("1. Venta de entradas");
            System.out.println("2. Ver promociones");
            System.out.println("3. Buscar entrada");
            System.out.println("4. Eliminar entrada");
            System.out.println("5. Salir");
            System.out.print("\nSeleccione una opción (1-5): ");

            String entrada = scanner.nextLine().trim();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("\nEntrada inválida. Ingrese un número del 1 al 5.");
                continue;
            }

            switch (opcion) {
                case 1 -> venderEntrada();
                case 2 -> mostrarPromociones();
                case 3 -> buscarEntrada();
                case 4 -> eliminarEntrada();
                case 5 -> System.out.println("\nGracias por usar el sistema del "+nombreTeatro+".");
                default -> System.out.println("\nOpción inválida.");
            }
        } while (true);
    }

    // Método para vender una entrada
    void venderEntrada() {

        // valida la cantidad maxima de entradas, si el teatro está lleno sale del método venderEntrada().
        if (entradasVendidas.size() >= capacidadSala) {
            System.out.println("Capacidad máxima alcanzada. No se pueden vender más entradas.");
            return;
        }

        // variables locales
        String ubicacion = "", tipoCliente = "";
        double descuento = 0, precioFinal;
        int numeroEntrada = obtenerNumeroEntradaDisponible();

        while (true) {
            System.out.println("\nSeleccione ubicación:");
            System.out.println("1. VIP");
            System.out.println("2. Platea");
            System.out.println("3. General");
            System.out.print("\nOpción (1-3): ");

            String entrada = scanner.nextLine().trim();
            int ubicacionOpcion;
            try {
                ubicacionOpcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("\nEntrada inválida. Ingrese un número del 1 al 3.");
                continue;
            }

            switch (ubicacionOpcion) {
                case 1 -> ubicacion = "VIP";
                case 2 -> ubicacion = "Platea";
                case 3 -> ubicacion = "General";
                default -> {
                    System.out.println("\nOpción inválida. Intente nuevamente.");
                    continue;
                }
            }
            break;
        }

        while (true) {
            System.out.println("\nSeleccione tipo de beneficio:");
            System.out.println("1. Estudiante");
            System.out.println("2. Tercera edad");
            System.out.println("3. Ninguno");
            System.out.print("\nOpción (1-3): ");

            String entrada = scanner.nextLine().trim();
            int tipoOpcion;
            try {
                tipoOpcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("\nEntrada inválida. Ingrese un número del 1 al 3.");
                continue;
            }

            switch (tipoOpcion) {
                case 1 -> tipoCliente = "Estudiante";
                case 2 -> tipoCliente = "Tercera edad";
                case 3 -> tipoCliente = "Ninguno";
                default -> {
                    System.out.println("\nOpción inválida. Intente nuevamente.");
                    continue;
                }
            }
            break;
        }

        if (tipoCliente.equalsIgnoreCase("Estudiante")) {
            descuento = 0.10;
        } else if (tipoCliente.equalsIgnoreCase("Tercera edad")) {
            descuento = 0.15;
        }

        precioFinal = precioBase - (precioBase * descuento);

        System.out.println("\n--- Resumen de la compra ---");
        System.out.println("Número de entrada: " + numeroEntrada);
        System.out.println("Ubicación: " + ubicacion);
        System.out.println("Tipo de cliente: " + tipoCliente);
        System.out.println("Descuento aplicado: " + (int) (descuento * 100) + "%");
        System.out.println("Precio final: $" + precioFinal);
        System.out.println("-----------------------------");

        while (true) {
            System.out.println("\n¿Desea confirmar la compra?");
            System.out.println("1. Sí");
            System.out.println("2. No (volver al menú)");
            System.out.print("\nOpción: ");

            String entrada = scanner.nextLine().trim();
            int confirmacion;
            try {
                confirmacion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese 1 o 2.");
                continue;
            }

            if (confirmacion == 1) {
                Entrada entradaObj = new Entrada(numeroEntrada, ubicacion, tipoCliente, precioFinal);
                entradasVendidas.add(entradaObj);
                totalEntradasVendidas++;
                totalIngresos += precioFinal;
                System.out.println("\nEntrada vendida con éxito, disfrute la función.");
                break;
            } else if (confirmacion == 2) {
                System.out.println("\nCompra cancelada. Volviendo al menú principal.");
                break;
            } else {
                System.out.println("\nOpción inválida. Intente nuevamente.");
            }
        }
    }

    int obtenerNumeroEntradaDisponible() {
        Set<Integer> numerosUsados = new HashSet<>();
        for (Entrada e : entradasVendidas) {
            numerosUsados.add(e.numero);
        }

        for (int i = 1; i <= capacidadSala; i++) {
            if (!numerosUsados.contains(i)) {
                return i;
            }
        }

        return -1;
    }

    void mostrarPromociones() {
        System.out.println("Promociones disponibles:");
        System.out.println("- 10% de descuento para estudiantes.");
        System.out.println("- 15% de descuento para tercera edad.");
        System.out.println("- Compra de 3 entradas o más: 5% adicional.");
    }

    void buscarEntrada() {
        System.out.println("Seleccione criterio de búsqueda:");
        System.out.println("1. Número de entrada");
        System.out.println("2. Ubicación");
        System.out.println("3. Tipo de cliente");
        System.out.print("Opción (1-3): ");

        String entrada = scanner.nextLine().trim();
        int criterio;
        try {
            criterio = Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Criterio inválido.");
            return;
        }

        String valor = "";
        switch (criterio) {
            case 1 -> {
                System.out.print("Ingrese número de entrada: ");
                valor = scanner.nextLine().trim();
            }
            case 2 -> {
                System.out.println("Seleccione ubicación:");
                System.out.println("1. VIP");
                System.out.println("2. Platea");
                System.out.println("3. General");
                System.out.print("Opción (1-3): ");

                String entradaUbicacion = scanner.nextLine().trim();
                int ubicacionOpcion;
                try {
                    ubicacionOpcion = Integer.parseInt(entradaUbicacion);
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida.");
                    return;
                }

                switch (ubicacionOpcion) {
                    case 1 -> valor = "VIP";
                    case 2 -> valor = "Platea";
                    case 3 -> valor = "General";
                    default -> {
                        System.out.println("Opción inválida.");
                        return;
                    }
                }
            }
            case 3 -> {
                System.out.println("Seleccione tipo de cliente:");
                System.out.println("1. Estudiante");
                System.out.println("2. Tercera edad");
                System.out.println("3. Ninguno");
                System.out.print("Opción (1-3): ");

                String tipoEntrada = scanner.nextLine().trim();
                int tipoOpcion;
                try {
                    tipoOpcion = Integer.parseInt(tipoEntrada);
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida.");
                    return;
                }

                switch (tipoOpcion) {
                    case 1 -> valor = "Estudiante";
                    case 2 -> valor = "Tercera edad";
                    case 3 -> valor = "Ninguno";
                    default -> {
                        System.out.println("Opción inválida.");
                        return;
                    }
                }
            }
            default -> {
                System.out.println("Criterio inválido.");
                return;
            }
        }

        boolean encontrado = false;
        for (Entrada e : entradasVendidas) {
            switch (criterio) {
                case 1 -> {
                    if (String.valueOf(e.numero).equals(valor)) {
                        e.mostrar();
                        encontrado = true;
                    }
                }
                case 2 -> {
                    if (e.ubicacion.equalsIgnoreCase(valor)) {
                        e.mostrar();
                        encontrado = true;
                    }
                }
                case 3 -> {
                    if (e.tipoCliente.equalsIgnoreCase(valor)) {
                        e.mostrar();
                        encontrado = true;
                    }
                }
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron entradas con ese criterio.");
        }
    }

    // Eliminar entrada
    void eliminarEntrada() {
        System.out.print("Ingrese número de entrada a eliminar (salir=0): ");
        String entrada = scanner.nextLine().trim();
        int numero;
        //condicion para volver al menu principal
        if (entrada.equals("0")) {
        	return;
		}
        //valida la entrada numérica
        try {
            numero = Integer.parseInt(entrada);
            
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Debe ingresar un número.");
            return;
        }
        
        //con iterator y while para remover elementos de la lista
        Iterator<Entrada> it = entradasVendidas.iterator();
        boolean eliminado = false;

        while (it.hasNext()) {
            Entrada e = it.next();
            if (e.numero == numero) {
                totalIngresos -= e.precioFinal;
                totalEntradasVendidas--;
                it.remove();
                eliminado = true;
                System.out.println("Entrada eliminada.");
                break;
            }
        }

        if (!eliminado) {
            System.out.println("Entrada no encontrada.");
        }
    }

    // Método main
    public static void main(String[] args) {
        Exp2_Daniel_Caballero_S5 sistema = new Exp2_Daniel_Caballero_S5();
        sistema.iniciarSistema();
    }
}

