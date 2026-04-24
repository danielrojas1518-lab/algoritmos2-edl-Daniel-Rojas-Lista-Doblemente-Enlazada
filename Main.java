package listaDoblementeEnlazada;

public class Main {
    public static void main(String[] args) {
        // Simula un reproductor completo con al menos 7 canciones llaneras: navega adelante 3 veces, atrás 1 vez, elimina la actual, y muestra la lista en ambas direcciones.
        ListaDoble lista = new ListaDoble();
        lista.agregarCancion("La Gota Fría");
        lista.agregarCancion("El Cantor de Fonseca");
        lista.agregarCancion("La Cumbia Cienaguera");
        lista.agregarCancion("El Pescador");
        lista.agregarCancion("La Hamaca Grande");
        lista.agregarCancion("El Sanjuanero");
        lista.agregarCancion("La Vaca Vieja");
        System.out.println("Reproduciendo siguiente: " + lista.siguiente()); // El Cantor de Fonseca
        System.out.println("Reproduciendo siguiente: " + lista.siguiente()); // La Cumbia Cienaguera
        System.out.println("Reproduciendo siguiente: " + lista.siguiente()); // El Pescador
        System.out.println("Reproduciendo anterior: " + lista.anterior()); // La Cumbia Cienaguera
        lista.eleminarActual(); // Elimina La Cumbia Cienaguera 
        System.out.println("Reproduciendo siguiente: " + lista.siguiente()); // El Pescador
        System.out.println("Reproduciendo siguiente: " + lista.siguiente()); // La Ham
        System.out.println("Reproduciendo siguiente: " + lista.siguiente()); // El Sanjuanero
        System.out.println("Reproduciendo siguiente: " + lista.siguiente()); // La Vaca Vieja
        System.out.println("Reproduciendo siguiente: " + lista.siguiente()); // Ya estás
        System.out.println("Reproduciendo anterior: " + lista.anterior()); // El Sanjuanero
        System.out.println("Reproduciendo anterior: " + lista.anterior()); // La Hamaca Grande
        System.out.println("Reproduciendo anterior: " + lista.anterior()); // El Pescador
        System.out.println("Reproduciendo anterior: " + lista.anterior()); // La Gota Fría
        System.out.println("Reproduciendo anterior: " + lista.anterior()); // Ya estás
    }
}