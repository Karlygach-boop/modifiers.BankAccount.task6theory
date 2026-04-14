//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
BankAccount person1 = new BankAccount("Emily", 5000.0);
BankAccount person2 = new BankAccount("Tom", 2800.0);
person1.deposit(1000.0);
person2.withdraw(800.0);


System.out.println(BankAccount.accountCount);



}
