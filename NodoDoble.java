package listaDoblementeEnlazada;

public class NodoDoble {
    String cancion;
    NodoDoble anterior;  // Puntero hacia atrás
    NodoDoble siguiente; // Puntero hacia adelante

     public NodoDoble(String cancion) {
        this.cancion = cancion;
        this.anterior = null;
        this.siguiente = null;
    }
}
