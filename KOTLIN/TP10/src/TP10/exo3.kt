package TP10
class AfficheLettres : Runnable {
    override fun run() {
        for (c in 'A'..'Z') {
            println(c)
            try {
                Thread.sleep(500)
            } catch (e: InterruptedException) {
                println("interrompu stop")
                return
            }
        }
    }
}
fun main() {
    val riad = Thread(AfficheLettres())
    riad.start()
}