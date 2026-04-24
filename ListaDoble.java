package listaDoblementeEnlazada;

public class ListaDoble {
    private NodoDoble cabeza; // Primera canción
    private NodoDoble cola; // Última canción
    private NodoDoble actual; // Canción en reproducción
    private int tamanio;

    // Agregar canción al final
    public void agregarCancion(String cancion) {
        NodoDoble nuevo = new NodoDoble(cancion);
        if (cola == null) {
            cabeza = cola = actual = nuevo;
        } else {
            nuevo.anterior = cola; // El nuevo apunta atrás al actual último
            cola.siguiente = nuevo; // El actual último apunta al nuevo
            cola = nuevo; // El nuevo es el último
        }
        tamanio++;
    }

    // Reproducir siguiente – O(1)
    public String siguiente() {
        if (actual == null || actual.siguiente == null) {
            System.out.println("Ya estás en la última canción.");
            return null;
        }
        actual = actual.siguiente;
        return actual.cancion;
    }

    // Reproducir anterior – O(1)
    public String anterior() {
        if (actual == null || actual.anterior == null) {
            System.out.println("Ya estás en la primera canción.");
            return null;
        }
        actual = actual.anterior;
        return actual.cancion;
    }

    // Eliminar canción actual

    public void eleminarActual() {
        if (actual == null)
            return;
        NodoDoble ant = actual.anterior;
        NodoDoble sig = actual.siguiente;
        if (ant != null)
            ant.siguiente = sig;
        else
            cabeza = sig; // Era la primera
        if (sig != null)
            sig.anterior = ant;
        else
            cola = ant; // Era la última
        actual = (sig != null) ? sig : ant; // Moverse a la siguiente o anterior
        tamanio--;

    }

    
    // Mostrar lista completa adelante
    public void mostrarAdelante() {
        NodoDoble temp = cabeza;
        System.out.print("Lista -> ");
        while (temp != null) {
            String marca = (temp == actual) ? "*" : "";
            System.out.print(marca + temp.cancion + marca + " <-> ");
            temp = temp.siguiente;
        }
        System.out.println("null");
    }

    // Mostrar lista completa atrás
    public void mostrarAtras() {
        NodoDoble temp = cola;
        System.out.print("Inversa -> ");
        while (temp != null) {
            System.out.print(temp.cancion + " <-> ");
            temp = temp.anterior;
        }
        System.out.println("null");
    }

    // Implementa 'insertarAntesDe(String referencia, String nueva)' que inserte un nodo antes del que contiene 'referencia'.

    public void insertarAntesDe(String referencia, String nueva) {
        NodoDoble temp = cabeza;
        while (temp != null && !temp.cancion.equals(referencia)) {
            temp = temp.siguiente;
        }
        if (temp == null) {
            System.out.println("Canción de referencia no encontrada.");
            return;
        }
        NodoDoble nuevo = new NodoDoble(nueva);
        nuevo.siguiente = temp;
        nuevo.anterior = temp.anterior;
        if (temp.anterior != null) {
            temp.anterior.siguiente = nuevo;
        } else {
            cabeza = nuevo; // Nuevo es la nueva cabeza
        }
        temp.anterior = nuevo;
        tamanio++;
    }

    // Crea 'moverAlInicio()' que tome la canción actual y la mueva al inicio de la lista.

    public void moverAlInicio() {
        if (actual == null || actual == cabeza)
            return; // Ya está al inicio o no hay canción
        NodoDoble ant = actual.anterior;
        NodoDoble sig = actual.siguiente;
        // Desconectar actual
        if (ant != null)
            ant.siguiente = sig;
        if (sig != null)
            sig.anterior = ant;
        else
            cola = ant; // Si era la última, actualizar cola
        // Mover al inicio
        actual.anterior = null;
        actual.siguiente = cabeza;
        if (cabeza != null)
            cabeza.anterior = actual;
        cabeza = actual; // Actual es la nueva cabeza
    }

    // Implementa 'modoAleatorio()' que retorne una canción en una posición aleatoria.

    public String modoAleatorio() {
        if (tamanio == 0) {
            System.out.println("La lista está vacía.");
            return null;
        }
        int indice = (int) (Math.random() * tamanio);
        NodoDoble temp = cabeza;
        for (int i = 0; i < indice; i++) {
            temp = temp.siguiente;
        }
        actual = temp; // Cambiar la canción actual a la aleatoria
        return actual.cancion;
    }

    //  Agrega 'invertirLista()' que invierta el orden de todas las canciones.

    public void invertirLista() {
        NodoDoble temp = null;
        NodoDoble current = cabeza;
        while (current != null) {
            temp = current.anterior; // Guardar el anterior
            current.anterior = current.siguiente; // Invertir el enlace
            current.siguiente = temp; // Invertir el enlace
            current = current.anterior; // Mover al siguiente (que es el anterior original)
        }
        if (temp != null) {
            cabeza = temp.anterior; // El nuevo cabeza es el último nodo procesado
        }
    }

    

}
