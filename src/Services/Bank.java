package Services;

import model.Account;
import java.util.*; //importamos todo lo de java ulil

public class Bank {

    //Atributos
    private Map<String, Account> accounts = new HashMap<>();

    //Funcion para crear una cuenta con ID unico
    public Account createAccount(String ownerName){
        /*
             Usando UUID (Universally Unique Identifier)

             Un UUID es un identificador de 128 bits diseñado para ser único a nivel mundial, lo que significa que la probabilidad de que dos sistemas generen el mismo UUID es extremadamente baja.

             se combierte a String, y aque la funcion devienle Longs o int
        */
        String id = UUID.randomUUID().toString();//genera un numero random
        Account aconunt = new Account(id, ownerName);//creamos una cuenta pasamos el id, nombre y balance inicia en 0

        accounts.put(id, aconunt); //agregamos la cuenta con llave y valor al map
        System.out.println("Creacion de cuenta exitosa " + aconunt.getId());
        return aconunt;
    }

    //Busca una cuenta por su ID.
    public Optional<Account> findAccount(String id) {
        return Optional.ofNullable(accounts.get(id));
        //Retorna o la cuenta con sus datos o un contenedro vacio, optional.empty()
    }

    public boolean transfer(String fromId, String toId, double amount) {

        //confirmamos existencias o bloque vacio con optional
        Optional<Account> fromOpt = findAccount(fromId);
        Optional<Account> toOpt = findAccount(toId);

        //tomamos desiciones si no existe una de las dos
        if (fromOpt.isEmpty() || toOpt.isEmpty()) {
            System.out.println("Error: una de las cuentas no existe.");
            return false;
        }

        //si el if no detiene la op, creamos cuentas con base en ID de los optional, origen y destino
        Account from = fromOpt.get();
        Account to = toOpt.get();

        //de la cuenta origen ejecutamos la transferencia a...
        return from.transferTo(to, amount);
    }

    public List<Account> listAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public double totalMoney() {
        double total = 0.0;
        for (Account account : accounts.values()) {
            total += account.getBalance();
        }
        return total;
    }

    public void mostrarCuentas(){
        for (Account account : accounts.values()){
            System.out.println(account.toString());
        }

    }

}
