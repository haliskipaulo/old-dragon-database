package backend

class Anao : Raca {
    override val movimento : Int = 6
    override val infravisao : Int = 18
    override val alinhamento = Alinhamento.Ordem

    override val mapaAtributos : Map<String, String> = mapOf(
        "Mineradores" to "Mineradores",
        "Vigoroso" to "Vigoroso",
        "Armas Grandes" to "Armas Grandes",
        "Inimigos" to "Inimigos"
    )
}