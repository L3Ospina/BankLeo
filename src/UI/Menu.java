package UI;
import Services.Bank;
import model.Account;

import java.util.Scanner;

public class Menu {

    //contructor vacio
    public Menu(){}

    public void mostrarMenu(){
        int option;
        Scanner scanner =  new Scanner(System.in);
        System.out.println(
                "1. Crear cuenta\n" +
                "2. Depositar dinero\n" +
                "3. Retirar dinero\n" +
                "4. Transferir dinero\n" +
                "5. Mostrar cuentas\n" +
                "6. Salir\n"
        );
        option = Integer.parseInt(scanner.nextLine());
        ejecutarOpciones(option+1);
    }
    public boolean ejecutarOpciones(int option){

        switch (option){
            case 1:

            case 2:

            case 3:
            case 4:
            case 5:
            case 6:
            default:
                System.out.println("Opcion fuera de rango");
                return false;
        }
    }
}
