package no.hvl.dat100.oppgave4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


import java.io.FileNotFoundException;
import java.io.PrintWriter;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave3.*;

public class SkrivBlogg {

	public static boolean skriv(Blogg samling, String mappe, String filnavn) {
        String filsti = mappe + "/" + filnavn;

        try {
            FileWriter filewriter = new FileWriter(filsti);
            BufferedWriter writer = new BufferedWriter(filewriter);

            writer.write(samling.toString());

            writer.close();

            return true;

        } catch (IOException e) {
            System.out.println("Feil skriving til fil; " + e.getMessage());
            return false;
        }


	}
}
