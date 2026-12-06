package com.playlist;

public class Cancion {
    private int id;
    private String titulo;
    private String artista;
    private int duracionSegundos;

    public Cancion(int id, String titulo, String artista, int duracionSegundos) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.duracionSegundos = duracionSegundos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    public void setDuracionSegundos(int duracionSegundos) {
        this.duracionSegundos = duracionSegundos;
    }

    public String duracionFormateada() {
        int min = duracionSegundos / 60;
        int seg = duracionSegundos % 60;
        return String.format("%d:%02d", min, seg);
    }

    @Override
    public String toString() {
        return String.format("[%d] \"%s\" - %s (%s)",
                id, titulo, artista, duracionFormateada());
    }
}
