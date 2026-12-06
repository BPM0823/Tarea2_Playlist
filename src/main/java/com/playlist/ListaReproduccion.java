package com.playlist;

public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;
    private int tamaño;

    public ListaReproduccion() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
        this.tamaño = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamaño() {
        return tamaño;
    }

    public void insertarAlInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza = nuevo;
        }
        tamaño++;
        System.out.println("Canción agregada al inicio: " + cancion);
    }

    public void insertarAlFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        tamaño++;
        System.out.println("Canción agregada a la cola: " + cancion);
    }

    public void insertarDespuesDe(int idReferencia, Cancion cancion) {
        if (estaVacia()) {
            System.out.println("La lista está vacía. No se puede insertar después de una canción.");
            return;
        }
        Nodo cursor = cabeza;
        while (cursor != null) {
            if (cursor.getCancion().getId() == idReferencia) {
                Nodo nuevo = new Nodo(cancion);
                nuevo.setSiguiente(cursor.getSiguiente());
                cursor.setSiguiente(nuevo);
                if (cursor == cola) {
                    cola = nuevo;
                }
                tamaño++;
                System.out.println("Canción insertada después de id " + idReferencia + ": " + cancion);
                return;
            }
            cursor = cursor.getSiguiente();
        }
        System.out.println("No se encontró la canción con id " + idReferencia + ".");
    }

    public void insertarEnPosicion(int posicion, Cancion cancion) {
        if (posicion < 0 || posicion > tamaño) {
            System.out.println("Posición inválida. Debe estar entre 0 y " + tamaño + ".");
            return;
        }
        if (posicion == 0) {
            insertarAlInicio(cancion);
            return;
        }
        if (posicion == tamaño) {
            insertarAlFinal(cancion);
            return;
        }
        Nodo cursor = cabeza;
        for (int i = 0; i < posicion - 1; i++) {
            cursor = cursor.getSiguiente();
        }
        Nodo nuevo = new Nodo(cancion);
        nuevo.setSiguiente(cursor.getSiguiente());
        cursor.setSiguiente(nuevo);
        tamaño++;
        System.out.println("Canción insertada en posición " + posicion + ": " + cancion);
    }

    public void buscarPorTitulo(String titulo) {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo cursor = cabeza;
        int posicion = 0;
        boolean encontrado = false;
        while (cursor != null) {
            if (cursor.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Encontrada en posición " + posicion + ": " + cursor.getCancion());
                encontrado = true;
            }
            cursor = cursor.getSiguiente();
            posicion++;
        }
        if (!encontrado) {
            System.out.println("No se encontró ninguna canción con el título \"" + titulo + "\".");
        }
    }

    public void buscarPorArtista(String artista) {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo cursor = cabeza;
        int posicion = 0;
        boolean encontrado = false;
        while (cursor != null) {
            if (cursor.getCancion().getArtista().equalsIgnoreCase(artista)) {
                System.out.println("Encontrada en posición " + posicion + ": " + cursor.getCancion());
                encontrado = true;
            }
            cursor = cursor.getSiguiente();
            posicion++;
        }
        if (!encontrado) {
            System.out.println("No se encontró ninguna canción del artista \"" + artista + "\".");
        }
    }

    public void eliminarPorId(int id) {
        if (estaVacia()) {
            System.out.println("La lista está vacía. No hay nada que eliminar.");
            return;
        }
        if (cabeza.getCancion().getId() == id) {
            Cancion eliminada = cabeza.getCancion();
            if (cabeza == cola) {
                cabeza = null;
                cola = null;
                actual = null;
            } else {
                if (actual == cabeza) {
                    actual = cabeza.getSiguiente();
                }
                cabeza = cabeza.getSiguiente();
            }
            tamaño--;
            System.out.println("Eliminada: " + eliminada);
            return;
        }
        Nodo anterior = cabeza;
        Nodo cursor = cabeza.getSiguiente();
        while (cursor != null) {
            if (cursor.getCancion().getId() == id) {
                anterior.setSiguiente(cursor.getSiguiente());
                if (cursor == cola) {
                    cola = anterior;
                }
                if (actual == cursor) {
                    actual = cursor.getSiguiente() != null ? cursor.getSiguiente() : cabeza;
                }
                tamaño--;
                System.out.println("Eliminada: " + cursor.getCancion());
                return;
            }
            anterior = cursor;
            cursor = cursor.getSiguiente();
        }
        System.out.println("No se encontró la canción con id " + id + ".");
    }

    public void eliminarPorTitulo(String titulo) {
        if (estaVacia()) {
            System.out.println("La lista está vacía. No hay nada que eliminar.");
            return;
        }
        if (cabeza.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
            Cancion eliminada = cabeza.getCancion();
            if (cabeza == cola) {
                cabeza = null;
                cola = null;
                actual = null;
            } else {
                if (actual == cabeza) {
                    actual = cabeza.getSiguiente();
                }
                cabeza = cabeza.getSiguiente();
            }
            tamaño--;
            System.out.println("Eliminada: " + eliminada);
            return;
        }
        Nodo anterior = cabeza;
        Nodo cursor = cabeza.getSiguiente();
        while (cursor != null) {
            if (cursor.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
                anterior.setSiguiente(cursor.getSiguiente());
                if (cursor == cola) {
                    cola = anterior;
                }
                if (actual == cursor) {
                    actual = cursor.getSiguiente() != null ? cursor.getSiguiente() : cabeza;
                }
                tamaño--;
                System.out.println("Eliminada: " + cursor.getCancion());
                return;
            }
            anterior = cursor;
            cursor = cursor.getSiguiente();
        }
        System.out.println("No se encontró la canción con el título \"" + titulo + "\".");
    }

    public void avanzar() {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        if (actual == null) {
            actual = cabeza;
        } else if (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        } else {
            actual = cabeza;
            System.out.println("(Se reinició al inicio de la playlist)");
        }
        System.out.println("Reproduciendo: " + actual.getCancion());
    }

    public void mostrarActual() {
        if (estaVacia() || actual == null) {
            System.out.println("No hay canción en reproducción.");
            return;
        }
        System.out.println("Canción actual: " + actual.getCancion());
    }

    public int duracionTotal() {
        int total = 0;
        Nodo cursor = cabeza;
        while (cursor != null) {
            total += cursor.getCancion().getDuracionSegundos();
            cursor = cursor.getSiguiente();
        }
        return total;
    }

    public void mostrarDuracionTotal() {
        int total = duracionTotal();
        int min = total / 60;
        int seg = total % 60;
        System.out.println("Duración total de la playlist: " + min + ":" + String.format("%02d", seg)
                + " (" + total + " segundos) — " + tamaño + " canción(es)");
    }

    public void mostrarLista() {
        if (estaVacia()) {
            System.out.println("La playlist está vacía.");
            return;
        }
        System.out.println("--- Playlist (" + tamaño + " canciones) ---");
        Nodo cursor = cabeza;
        int pos = 0;
        while (cursor != null) {
            String marca = (cursor == actual) ? " ► " : "   ";
            System.out.println(marca + pos + ". " + cursor.getCancion());
            cursor = cursor.getSiguiente();
            pos++;
        }
        System.out.println("----------------------------");
    }
}
