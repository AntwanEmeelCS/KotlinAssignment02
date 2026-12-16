class BankAccount(var balance: Double) {
    constructor(): this(0.0)
    val accountID: String;
    init {
        nextID++;
        accountID = "ACC-" + nextID.toString();

        if (balance < 0.0) {
            println("WARNING: Cannot set Balance to $balance to BankAccount $accountID. Fallback to zero balance as default.");
            balance=0.0;
        }
        else
        {
            println("SUCCESS: BankAccount $accountID is successfully created with balance $balance.");
        }
    }

    companion object
    {
        var nextID: Int=100;
    }

    fun deposit(amount: Double) {
        if (amount <= 0) {
            println("ERROR: Cannot deposit negative or zero amount $amount");
        }
        else
        {
            val currentBalance = balance;
            balance += amount;
            println("SUCCESS: Deposit of amount $amount succeeded. Balance Changed From $currentBalance to $balance");
        }
    }

    fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("ERROR: Cannot withdraw negative or zero amount $amount");
        }
        else if (amount > balance) {
            println("ERROR: Cannot withdraw $amount from an account contains $balance");
        }
        else
        {
            val currentBalance = balance;
            balance -= amount;
            println("SUCCESS: Withdraw an amount $amount succeeded. Balance Changed From $currentBalance to $balance");
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true; //same reference check
        if(other !is BankAccount)
        {
            return false; //type check
        }
        else
        {
            //equality happens if both objects had the same accountID
            return accountID == other.accountID;
        }
    }
}

fun main()
{
    val acc1: BankAccount = BankAccount(1000.0);
    acc1.deposit(500.0);//success deposit
    acc1.withdraw(400.0);//success withdraw
    acc1.deposit(-500.0);//failed deposit with negative amount
    acc1.withdraw(1400.0);//failed withdraw with amount exceeds balance
    println("--------------------");
    val acc2: BankAccount = BankAccount(-1000.0);
    println("Equality Check: ${acc1.equals(acc2)}");
}