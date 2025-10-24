package backend


class Elfo : Raca {
    override val infravisao : Int = 18
    override val movimento : Int = 9
    override val alinhamento = Alinhamento.Neutro

    override val mapaAtributos : Map<String, String> = mapOf(
        "Percepção Natural" to "Percepção Natural",
        "Graciosos" to "Graciosos",
        "Arma Racial" to "Arma Racial",
        "Imunidades" to "Imunidades"
    )
}