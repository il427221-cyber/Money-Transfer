fun main() {
    val amount = 10_000
    var commission = (amount * 0.0075).toInt()
    if (commission < 35) {
        commission = 35
    }
    println("$commission рублей")
}