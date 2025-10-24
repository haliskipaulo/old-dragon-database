package backend

import com.example.olddragonfrontend.data.domain.DistribuicaoAtributos

class Personagem(
    val nome: String,
    val raca: Raca,
    val classe: Classe,
    val distribuicaoAtributos: DistribuicaoAtributos
) {
    fun mostrarFicha() {
        println("\n--- FICHA DO PERSONAGEM ---")
        println("Nome: $nome")
        println("Raça: ${raca.javaClass.simpleName} | Classe: ${classe.javaClass.simpleName}")
        println("Alinhamento: ${raca.alinhamento}")
        println("---------------------------")

        println("Atributos:")
        distribuicaoAtributos.atributos.forEach { (atributo, valor) ->
            println("- ${atributo.name}: $valor")
        }
        println("---------------------------")

        println("Proficiências da Classe:")
        println("- Armas: ${classe.armas}")
        println("- Armaduras: ${classe.armaduras}")
        println("- Itens Mágicos: ${classe.itensMagicos}")
        println("---------------------------")

        println("Habilidades Raciais:")
        raca.mapaAtributos.forEach { (nomeHabilidade, _) ->
            println("- $nomeHabilidade")
        }
        println("---------------------------")
        println("Movimento: ${raca.movimento}m | Infravisão: ${raca.infravisao}m")
        println("--- FIM DA FICHA ---")
    }
}