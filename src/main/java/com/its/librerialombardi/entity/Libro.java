package com.its.librerialombardi.entity;

public class Libro {
    private int id;
    private String titolo;
    private String autore;
    private int codice;

    public Libro() {
    }

    public Libro(int id, String titolo, String autore, int codice) {
        this.id = id;
        this.titolo = titolo;
        this.autore = autore;
        this.codice = codice;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public int getCodice() {
        return codice;
    }

    public void setCodice(int codice) {
        this.codice = codice;
    }
}