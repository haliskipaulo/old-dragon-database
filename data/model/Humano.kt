package backend

class Humano : Raca {
    override val infravisao : Int = 0
    override val movimento : Int = 9
    override val alinhamento = Alinhamento.Qualquer

    override val mapaAtributos : Map<String, String> = mapOf(
        "Aprendizado" to "Aprendizado",
        "Adaptabilidade" to "Adaptabilidade"
    )
}