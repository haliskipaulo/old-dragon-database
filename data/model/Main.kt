package backend

import com.example.olddragonfrontend.data.domain.DistribuicaoAtributos

fun main() {
    println("--- CRIAÇÃO DE PERSONAGEM ---")

    print("Digite o nome do seu personagem: ")
    val nome = readLine() ?: "Aventureiro Sem Nome"

    println("\nEscolha a Raça do seu personagem:")
    println("1 - Anão")
    println("2 - Elfo")
    println("3 - Halfling")
    println("4 - Humano")
    val raca: Raca = when (readLine()) {
        "1" -> Anao()
        "2" -> Elfo()
        "3" -> Halfling()
        "4" -> Humano()
        else -> {
            println("Opção inválida. Humano escolhido por padrão.")
            Humano()
        }
    }

    println("\nEscolha a Classe do seu personagem:")
    println("1 - Guerreiro")
    println("2 - Ladrão")
    println("3 - Mago")
    val classe: Classe = when (readLine()) {
        "1" -> Guerreiro()
        "2" -> Ladrao()
        "3" -> Mago()
        else -> {
            println("Opção inválida. Guerreiro escolhido por padrão.")
            Guerreiro()
        }
    }

    println("\nEscolha o método de geração de atributos:")
    println("1 - Clássico (3d6, alocado em ordem)")
    println("2 - Aventureiro (3d6, alocado pelo jogador)")
    println("3 - Heróico (4d6 descarta o menor, alocado pelo jogador)")
    val distribuicao: DistribuicaoAtributos = when (readLine()) {
        "1" -> DistribuicaoAtributos(Distribuicao.CLASSICO)
        "2" -> DistribuicaoAtributos(Distribuicao.AVENTUREIRO)
        "3" -> DistribuicaoAtributos(Distribuicao.HEROICO)
        else -> {
            println("Opção inválida. Clássico escolhido por padrão.")
            DistribuicaoAtributos(Distribuicao.CLASSICO)
        }
    }

    val personagem = Personagem(nome, raca, classe, distribuicao)

    personagem.mostrarFicha()
}