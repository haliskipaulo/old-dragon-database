package backend

interface Raca {
    val infravisao : Int
    val movimento : Int
    val alinhamento : Alinhamento
    val mapaAtributos : Map<String, String>
}