package TP10
class Personne {
    lateinit var name: String
    val description: String by lazy { "Nom: $name" }
}

fun main() {
    val p = Personne()
    println("Avant initialisation de name")
    p.name = "Riad"
    println("Après initialisation de name")
    println(p.description)
}