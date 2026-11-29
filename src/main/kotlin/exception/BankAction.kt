package exception

interface BankAction {
    fun withdraw(): String
    fun deposit(): String
    fun changePin(): String
    fun  checkBalance(): String
}