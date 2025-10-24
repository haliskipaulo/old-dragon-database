package com.example.olddragonfrontend.data.domain

import backend.Atributo
import backend.Distribuicao
import kotlin.random.Random

class DistribuicaoAtributos (val option: Distribuicao) {
    lateinit var atributos : Map<Atributo, Int>
    val atributosSorteados = mutableListOf<Int>()

    fun classico() {
        for(i in 1..6) {
            val sorteio = List(3) { Random.Default.nextInt(1, 7) }
            val atributoSorteado = sorteio.sum()
            atributosSorteados.add(atributoSorteado)
        }
        atributosSorteados.sortDescending()

        atributos = mapOf(
            Atributo.FORCA to atributosSorteados[0],
            Atributo.DESTREZA to atributosSorteados[1],
            Atributo.CONSTITUICAO to atributosSorteados[2],
            Atributo.INTELIGENCIA to atributosSorteados[3],
            Atributo.SABEDORIA to atributosSorteados[4],
            Atributo.CARISMA to atributosSorteados[5]
        )
    }

    fun aventureiroHeroico(option: Distribuicao) {
        val atributosMap: MutableMap<Atributo, Int> = Atributo.entries.associateWith { 0 }.toMutableMap()
        val valoresSorteados = mutableListOf<Int>()

        for(i in 1..6) {
            val atributoSorteado = if(option == Distribuicao.AVENTUREIRO) {
                List(3) { Random.Default.nextInt(1,7)}.sum()
            } else { // HEROICO
                // Rola 4d6 e descarta o menor
                val rolagem = List(4) { Random.Default.nextInt(1, 7) }.sorted()
                rolagem.drop(1).sum()
            }
            valoresSorteados.add(atributoSorteado)
        }

        println("Valores de atributos sorteados: ${valoresSorteados.joinToString()}")

        for (atributoSorteado in valoresSorteados) {
            println("\nAlocando o valor: $atributoSorteado")
            println("Digite o número do atributo que deseja alocar este valor:")

            val atributosDisponiveis = Atributo.entries.filter { atributosMap[it] == 0 }
            atributosDisponiveis.forEachIndexed { index, atributo ->
                println("${index + 1} - ${atributo.name}")
            }

            while(true) {
                try {
                    val escolha = readLine()!!.toInt()
                    if (escolha > 0 && escolha <= atributosDisponiveis.size) {
                        val atributoEscolhido = atributosDisponiveis[escolha - 1]
                        atributosMap[atributoEscolhido] = atributoSorteado
                        break
                    } else {
                        println("Escolha inválida, tente novamente.")
                    }
                } catch (e: NumberFormatException) {
                    println("Entrada inválida. Por favor, digite um número.")
                }
            }
        }
        this.atributos = atributosMap
    }

    init {
        if(option == Distribuicao.CLASSICO) {
            classico()
        } else if(option == Distribuicao.AVENTUREIRO || option == Distribuicao.HEROICO) {
            aventureiroHeroico(option)
        }
    }
}