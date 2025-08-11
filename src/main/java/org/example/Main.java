package org.example;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner lea = new Scanner(System.in);
        String nom;
        float nht, sbh, sbto, bon, ded, snto;
        System.out.print("NOMBRE: ");
        nom = lea.nextLine();
        System.out.print("HORAS LABORADAS: ");
        nht = lea.nextFloat();
        System.out.print("VALOR DE LA HORA: $");
        sbh = lea.nextFloat();
        sbto = nht * sbh;
        if (nht <= 48)
        {
            bon = 20000;
        }
        else
        {
            if (nht <= 58)
            {
                bon = 50000;
            }
            else
            {
                bon = 100000;
            }
        }
        if (sbh <= 5000)
        {
            ded = 10000;
        }
        else
        {
            if (sbh <= 8000)
            {
                ded = 20000;
            }
            else
            {
                ded = 50000;
            }
        }
        snto = sbto + bon - ded;
        System.out.println("\n\n\n");
        System.out.println("%%%%%%%%%%%%%%%%%  LIQUIDACION %%%%%%%%%%%%%%%%%%%%%%%\n");
        System.out.println("NOMBRE EMPLEADO: " + nom);
        System.out.println("SALARIO BRUTO: ...........$" + sbto);
        System.out.println("BONIFICACIONES: ..........$" + bon);
        System.out.println("DEDUCCIONES: .............$" + ded);
        System.out.println("           SALARIO NETO: ......$"+ snto);



    }

}
