package UI;

import Services.Bank;
import model.Account;

import java.util.Optional;
import java.util.Scanner;


public class Menu{

    //contructor vacio por defecto, no es necesario, pero lo pongo
    public Menu(){}

    public void mostrarMenu(Bank bank){
        int option;
        Scanner scanner =  new Scanner(System.in);

         do{
                 System.out.println(
                         //3 comillas, bloque de texto
                         """ 
                                 1. Crear cuenta
                                 2. Depositar dinero
                                 3. Retirar dinero
                                 4. Transferir dinero
                                 5. Mostrar cuentas
                                 6. Salir
                                 """
                 );
                 //validar
                 option = leerOpcionSeguro(scanner, "Digite una opcion: ");

                 ejecutarOpciones(option, scanner, bank);

        }while (option != 6);
    }


    public void ejecutarOpciones(int option, Scanner scanner, Bank bank){
        double monto;
        String fromId,toId;
        Optional<Account> fromOpt;


        switch (option){

            case 1://todo ok
                System.out.println("Ingrese el nombre del beneficiario: ");
                bank.createAccount(scanner.nextLine());
                break;

            case 2://todo ok
                monto = verificarDouble(scanner, "Ingrese la cantidad a depositar: ");
                System.out.println("Ingrese ID de la cuenta: ");
                fromId = scanner.nextLine();

                //Aun falta verificar qu esea un double valido

                fromOpt = bank.findAccount(fromId);
                if (fromOpt.isEmpty()){
                    System.out.println("Error: La cuenta no existe.");
                    break;
                }

                fromOpt.get().deposit(monto);
                break;

            case 3://todo ok
                monto = verificarDouble(scanner, "Ingrese la cantidad a retirar: ");
                System.out.println("Ingrese ID de la cuenta: ");
                fromId = scanner.nextLine();

                //Aun falta verificar qu esea un double valido

                fromOpt = bank.findAccount(fromId);
                if (fromOpt.isEmpty()){
                    System.out.println("Error: La cuenta no existe.");
                    break;
                }

                fromOpt.get().withDraw(monto);
                break;

            case 4://todo ok
                monto = verificarDouble(scanner, "Ingrese la cantidad a enviar: ");

                System.out.println("ingrese ID de la cuenta de origen: ");
                fromId = scanner.nextLine();

                System.out.println("ingrese ID de la cuenta destino: ");
                toId = scanner.nextLine();

                bank.transfer(fromId, toId, monto);
                break;

            case 5://Cambiar formato out
                //System.out.println("Cuentas existente: ");
                //System.out.println(bank.listAccounts());
                bank.mostrarCuentas();
                break;

            case 6://Todo ok
                System.out.println("Ten un buen dia");
                break;

            default://todo ok
                System.out.println("Opcion fuera de rango");
                break;
        }
    }

    // <editor-fold Verificaciones>
    private int leerOpcionSeguro(Scanner scanner, String mensaje){
        boolean flag = false;
        int op = 0;

        while (!flag){
            System.out.println(mensaje);
            String input = scanner.nextLine();

            try {
                op = Integer.parseInt(input);
                flag = true;
            }catch (Exception e){
                System.out.println("Error: ingrese un entero valido.");
            }
        }
        return op;
    }

    private double verificarDouble(Scanner scanner, String mensaje){
        boolean flag = false;
        double monto = 0;

        while (!flag){
            System.out.println(mensaje);
            String input = scanner.nextLine();

            try {
                monto = Double.parseDouble(input);
                flag = true;
            }catch (Exception e){
                System.out.println("Error: ingrese un monto valido.");
            }
        }
        return monto;
    }
    // </editor-fold>


}
