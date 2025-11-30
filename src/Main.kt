fun menu (){
    loop@ while (true){
        println("\n\nwrite 1 for create account" +
                "\nwrite 2 for deposit" +
                "\nwrite 3 for search" +
                "\nwrite 5 for exit")
        val action: Int = readln().toInt()
        when (action){
            1 -> createAccount()
            2 -> ManagerBankingAccount.searchAccount().deposit()
            3 -> ManagerBankingAccount.showAccount()
            5 -> break@loop
            else -> println("invalid action")
        }

    }
}

class BankingAccount(
    val personNameHolder: String,
){
    object ManagerNumberAccount{
        var numberAccountBase = 1000

        fun generateNumberAccount(): Int{
            return numberAccountBase++
        }
    }

    val numberAccount = ManagerNumberAccount.generateNumberAccount()

    var balanceAccount = 0.0
        //Serve para só o próprio objeto modificar seu saldo
        private set

    fun deposit(){
        println("inside the value of the deposit")
        var depositValue = readln().toDouble()
        loop@ while (true){

            if(depositValue > 0) {
                balanceAccount += depositValue
                break@loop

            }else {
                println("invalid deposit amount \ninside the value of the deposit")
                depositValue = readln().toDouble()
            }

        }

        return println("deposited made")

    }
}

object ManagerBankingAccount{
    var accounts = mutableListOf<BankingAccount>()


    fun searchAccount(): BankingAccount {
        println("write the number of the account desired")
        val accountDesired: Int = readln().toInt()

        val accountSought = accounts.find{account -> account.numberAccount == accountDesired}

        return accountSought!!

    }

    fun showAccount(){
        val account = searchAccount()

        println("\nThis is your account:" +
                "\nHolder: ${account.personNameHolder}" +
                "\nNumber of the account: ${account.numberAccount}" +
                "\nBalance of the your account: ${account.balanceAccount}")

    }
}

fun createAccount(){
    println("Write your full name")
    val account: BankingAccount = BankingAccount(  personNameHolder = readln().toString().uppercase())
    println("\nThis is your account:" +
            "\nHolder: ${account.personNameHolder}" +
            "\nNumber of the account: ${account.numberAccount}" +
            "\nBalance of the your account: ${account.balanceAccount}")

    println("Create the account? \nR: (y/n)")
    loop@ while (true){
        when(readln().uppercase()){
            "Y" -> {
                ManagerBankingAccount.accounts.add(account)
                break@loop
            }
            "N" -> break@loop
            else -> println("invalid option")
        }
    }
    println("Returning to the menu...")
}

fun main(){
    menu()
}
