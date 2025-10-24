package backend


class Halfling : Raca {
    override val movimento : Int = 6
    override val infravisao : Int = 0
    override val alinhamento = Alinhamento.Neutro

    override val mapaAtributos : Map<String, String> = mapOf(
        "Furtivos" to "Furtivos",
        "Destemidos" to "Destemidos",
        "Bons de Mira" to "Bons de Mira",
        "Pequenos" to "Pequenos",
        "Restrições" to "Restrições"
    )
}