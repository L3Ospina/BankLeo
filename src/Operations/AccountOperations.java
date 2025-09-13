package Operations;
import model.Account;

public interface AccountOperations {
    public boolean deposit(double amount);//Depositar dinero
    public boolean withDraw(double amount);//Retiro de dinero
    public boolean transferTo(Account target, double amount); //Transferir dinero
}
