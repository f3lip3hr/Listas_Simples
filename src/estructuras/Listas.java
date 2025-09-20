package estructuras;
public class Listas {
    Nodo cabeza;

    // Crear la lista (inicia vacía)
    public Listas() {
        cabeza = null;
    }

    // Verificar si la lista está vacía
    public boolean estaVacia() {
        return cabeza == null;
    }

    // Insertar nodo al inicio
    public void insertarInicio(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    // Insertar nodo al final
    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            cabeza = nuevo;
        } else {
            Nodo p = cabeza;
            while (p.siguiente != null) {
                p = p.siguiente;
            }
            p.siguiente = nuevo;
        }
    }

    // Insertar nodo en la mitad
    public void insertarMitad(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            return;
        }

        int longitud = contarNodos();
        int mitad = longitud / 2;

        Nodo p = cabeza;
        for (int i = 1; i < mitad; i++) {
            p = p.siguiente;
        }

        nuevo.siguiente = p.siguiente;
        p.siguiente = nuevo;
    }

    // Contar cantidad de nodos
    public int contarNodos() {
        int contador = 0;
        Nodo p = cabeza;
        while (p != null) {
            contador++;
            p = p.siguiente;
        }
        return contador;
    }

    // Eliminar nodo por valor
    public void eliminar(int dato) {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        if (cabeza.contenido == dato) { // Eliminar primer nodo
            cabeza = cabeza.siguiente;
            System.out.println("Nodo " + dato + " eliminado.");
            return;
        }

        Nodo p = cabeza;
        while (p.siguiente != null && p.siguiente.contenido != dato) {
            p = p.siguiente;
        }

        if (p.siguiente != null) { // Encontrado
            p.siguiente = p.siguiente.siguiente;
            System.out.println("Nodo " + dato + " eliminado.");
        } else {
            System.out.println("El valor " + dato + " no esta en la lista.");
        }
    }

    // Mostrar lista
    public void mostrarLista() {
        if (estaVacia()) {
            System.out.println("La lista está vacia.");
            return;
        }

        Nodo p = cabeza;
        while (p != null) {
            System.out.print(p.contenido + " -> ");
            p = p.siguiente;
        }
        System.out.println("null");
    }
}