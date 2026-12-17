public class problem05{
    class Account{
        public int accountnumber ;
        public double balance ;

        public Account(int accountnumber, double balance) {
            this.accountnumber = accountnumber;
            this.balance = balance;
        }

        public void deposit(double number){
            if(number> 0){
                balance += number ;
                IO.println("deposited amount " + number);
            }
        }
        public void deposit( double number , String description){
            if(number> 0){
                balance += number ;
                IO.println("deposited amount " + number);
                IO.println("description: " + description);
            }

        }
        public void displayBalance(){
            IO.println("Current balance " + balance);
        }

    }
    void main() {
        Account account = new Account(123,12000);
        account.deposit(1200);
        account.deposit(1300,"pocket money");
        account.displayBalance(); 
    }
}