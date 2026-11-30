package exception

class Repository: BankAction {
    val account = Account()
    override fun withdraw() {
        TODO("Not yet implemented")
    }

    override fun deposit() {
        while (true){
            print("Deposit \n")
            println("Enter your account number: ")
            val accountNum = readln().trim()
            if(accountNum.length == 5 && accountNum.all { it.isDigit() }) {
                if (accountNum == account.accountNumber){
                    println("Enter your amount: ")
                    val amount = readlnOrNull()?.toDouble() ?: 0.0
                    if (amount >= 10.0){
                        account.balance += amount
                        println("Balance: ${account.balance} Successful")
                        break
                    }else{
                        println("Enter a valid amount greater than 10 ")
                    }
                }else{
                   println("Account not found")
                }
            }else{
               println("invalid account number")
            }
        }

    }

    override fun changePin() {
        println("Enter your previse pin")
        val prevPin = readlnOrNull()?.toIntOrNull() ?: 0
        val pin = prevPin.toString()
        if (pin.length != 4){
            return
        }
        if (pin.toInt() == account.pin.toInt()){
            println("Enter New Pin Four Digit Pin")
            val newPin = readlnOrNull()?.toIntOrNull() ?: 0
            if (newPin.toString().length != 4){
                return
            }else{
                println("Conform New Pin")
                val conformPin = readlnOrNull()?.toIntOrNull() ?: 0
                if (conformPin.toString().length != 4 && conformPin == newPin) {
                    account.pin = conformPin.toString()
                }
            }
        }

    }

    override fun checkBalance() {
        while (true){
            print("Enter your account number: \n")
            val accountNum = readln().trim()
            if (accountNum.length == 5 && accountNum.all { it.isDigit() }) {
                if (accountNum == account.accountNumber){
                    println(" ${account.fullName} Access Bank\n Enter your account pin: \n")
                    val pin = readlnOrNull()?: return
                    if (pin.length == 4 && pin.all { it.isDigit() } && pin.toInt() == account.pin.toInt()) {
                        println("Your account balance is ${account.balance}")
                        break
                    }else{
                        println("invalid pin")
                    }
                }else{
                    println("Account not found")
                }
            }else{
                println("Invalid account number")
            }
        }
    }

}