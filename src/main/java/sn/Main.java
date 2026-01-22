package sn;

import java.util.Scanner;

import static sn.NombrePremier.estPremier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez un nombre entier : ");
        int nombre = scanner.nextInt();

        if (estPremier(nombre)) {
            System.out.println(nombre + " est un nombre premier !");
        } else {
            System.out.println(nombre + " n'est pas un nombre premier.");
        }

        scanner.close();
    }

    }
