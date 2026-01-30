package org.example.ssherkansing.models;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class Magazijn {
    // Locatie van magazijn (bovenaan scherm)
    public static final double X = 380;
    public static final double Y = 440;
    public void pakUitMagazijn(Vakkenvuller v){
        v.setDraagtProducten(15);
        System.out.println("De vakkenvuller pakt een doos uit het magazijn."); //Vraagt aantal producten op die vakkenvuller draagt //Andere manier van gevulde product aanroepen
    }
}