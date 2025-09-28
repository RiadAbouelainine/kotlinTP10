package TP10
fun main() {
    val riad = Thread {
        try {
            for (i in 1..10) {
                println(i)
                Thread.sleep(1000) // pause 1 seconde
            }
        } catch (e: InterruptedException) {
            println("stop fix")
        }
    }
    riad.start()
    Thread.sleep(5000)
    riad.interrupt()
}