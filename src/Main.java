 public class Main {
        public static void main(String[] args) {

            // create bank acc with rm1000
            BankAccountWithLock account = new BankAccountWithLock(1000);

            // deposite money thread
            Thread depositThread = new Thread(() -> {
                account.deposit(500);   // add RM500
                account.getBalance();   // check balance
            }, "Deposit-Thread");

            // withdraw money thread
            Thread withdrawThread = new Thread(() -> {
                account.withdraw(300);  // withdraw RM300
                account.getBalance();   // check balance
            }, "Withdraw-Thread");

            // start both threads
            depositThread.start();
            withdrawThread.start();
        }
    }


