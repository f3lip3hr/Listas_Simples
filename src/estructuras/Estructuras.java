package estructuras;
import java.util.Scanner;

public class Estructuras {

    public static void main(String[] args) {
        Listas lista = new Listas();
        Scanner entrada = new Scanner(System.in);
        int opcion, valor;

        do {
            System.out.println("\n\n\t\tMenu de opciones");
            System.out.println("\t1. Crear lista (vaciarla)");
            System.out.println("\t2. Verificar si la lista esta vacia");
            System.out.println("\t3. Insertar nodo al inicio");
            System.out.println("\t4. Insertar nodo al final");
            System.out.println("\t5. Insertar nodo en la mitad");
            System.out.println("\t6. Eliminar nodo por valor");
            System.out.println("\t7. Mostrar lista");
            System.out.println("\t8. Salir");
            System.out.print("\n\t Opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1: // Crear lista (reiniciar)
                    lista = new Listas();
                    System.out.println("Lista creada correctamente (vacia).");
                    break;
                case 2:
                    if (lista.estaVacia()) {
                        System.out.println("La lista esta vacia.");
                    } else {
                        System.out.println("La lista NO está vacia.");
                    }
                    break;
                case 3:
                    System.out.print("Ingrese valor del nodo: ");
                    valor = entrada.nextInt();
                    lista.insertarInicio(valor);
                    break;
                case 4:
                    System.out.print("Ingrese valor del nodo: ");
                    valor = entrada.nextInt();
                    lista.insertarFinal(valor);
                    break;
                case 5:
                    System.out.print("Ingrese valor del nodo: ");
                    valor = entrada.nextInt();
                    lista.insertarMitad(valor);
                    break;
                case 6:
                    System.out.print("Ingrese valor del nodo a eliminar: ");
                    valor = entrada.nextInt();
                    lista.eliminar(valor);
                    break;
                case 7:
                    lista.mostrarLista();
                    break;
            }
        } while (opcion != 8);

        System.out.println("\n\n\t\tFin del programa");
    }
}