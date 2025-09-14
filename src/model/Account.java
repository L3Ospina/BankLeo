package model; //Paquete(Carpeta)

import Operations.AccountOperations;

public class Account implements AccountOperations {

    private String id;
    private String ownerName;
    private double balance = 500d; //todas la cuentas inician con 500


    //contructor
    public Account(String id, String ownerName){
        this.id = id;
        this.ownerName = ownerName;
    }

    //Depositar dinero
    public boolean deposit(double amount){
        if (amount <= 0) {
            System.out.println("El monto debe ser mayor que 0");
            return false;
        }
        this.balance += amount;

        System.out.println("Deposito completado con exito\n" +
                "Nuevo saldo : " + balance);
        return true;
    }

    //Retirar dinero
    public boolean withDraw(double amount){
        if (amount <= 0) {
            System.out.println("El monto debe ser mayor que 0");
            return false;
        }

        if(this.balance < amount) {
            System.out.println("Fondos insuficientes");
            return false;
        }

        this.balance -= amount;

        System.out.println("Retiro completado con exito\n" +
                "Nuevo saldo : " + balance);
        return true;
    }

    //Enviar dinero a...
    public boolean transferTo(Account target, double amount){
        if(amount <= 0) {
            System.out.println("El monto debe ser mayor que 0");
            return false;
        }

        if(withDraw(amount)){
            target.deposit(amount);
            System.out.println("Transferencia exitosa");
            return true;
        }

        System.out.println("Error en la tranferncia");
        return false;
    }




    @Override
    public String toString() {
        return "Account: " +
                "id= '" + id + '\'' +
                ", ownerName= '" + ownerName + '\'' +
                ", balance= " + balance +
                '}';
    }


    //Geters
    public String getId() {
        return id;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public double getBalance() {
        return balance;
    }
}
