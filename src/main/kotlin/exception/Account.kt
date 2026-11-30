package exception

data class Account(
    val fullName: String = "inheritance Micheal",
    private val bankName: String = "Access Bank",
    val accountNumber: String = "97123",
    var balance: Double = 12_000.0,
    var pin: String = "1234",
    val isLocked: Boolean = false,
)
