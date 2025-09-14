import UI.Menu;
import Services.Bank;

public class main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Menu menu = new Menu();

        System.out.println("Bienvenido al BancoLeo");
        menu.mostrarMenu(bank);
    }
}
