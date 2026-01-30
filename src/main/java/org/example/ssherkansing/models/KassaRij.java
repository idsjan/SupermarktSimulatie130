package org.example.ssherkansing.models;

import java.util.LinkedList;

public class KassaRij { //•Er zijn eigen datastructuren opgezet voor o.a. wachtrijen.

    Klant klant = new Klant();

    private LinkedList<Klant> deRij;
    public KassaRij() {
        deRij = new LinkedList<>();
    }
    public void sluitAan(Klant k) {
        this.deRij.add(k);
    }
    public Klant helpVolgende() {
        if (deRij.isEmpty()) return null;
        return deRij.removeFirst(); // FIFO (First In, First Out)
    }
    public int getLengte() {
        return deRij.size();
    }
}
