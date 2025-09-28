package TP10
fun main() {
    val riad = Thread {
        for (i in 1..10) {
            println(i)
            Thread.sleep(1000) // délai de 1 seconde
        }
    }
    riad.start()
}