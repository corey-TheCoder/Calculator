package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ExampleIf {
    public static void main(String[] args) {
        //ifs
        //Psuedo code first
        //ask someone how old they are (Scanner)
        //IF the person is over 50 : they are old
        // if the persin is btw 19 - 49 : you're not too old
        // if person is 18 or below : they are not an adult

        //what symbols do we use to compare numbers? >< == <= >=

        Scanner scanner =  new Scanner(System.in);

        System.out.println("How old are you? ");

        int age = scanner.nextInt();

        if(age > 50){
            System.out.println("You are old");
        }
        else if(age >= 19 && age <= 49){
            System.out.println("You're not that old");
        }
        else{
            System.out.println("You are not an adult yet.");
        }
    }
}
