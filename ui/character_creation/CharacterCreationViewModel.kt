package com.example.olddragondatabase.ui.character_creation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import backend.*
import com.example.olddragonfrontend.data.domain.DistribuicaoAtributos


enum class CreationStep {
    RACE,
    CLASS,
    ATTRIBUTE_METHOD,
    ATTRIBUTE_ASSIGNMENT,
    SUMMARY
}

class CharacterCreationViewModel : ViewModel() {

    var currentStep = mutableStateOf(CreationStep.RACE)
        private set


    var characterName = mutableStateOf("Aventureiro")
        private set
    var selectedRace = mutableStateOf<Raca?>(null)
        private set
    var selectedClass = mutableStateOf<Classe?>(null)
        private set
    var finalCharacter = mutableStateOf<Personagem?>(null)
        private set


    private val attributeRoller = AttributeRoller()
    var rolledAttributeValues = mutableStateOf<List<Int>>(emptyList())
        private set

    var assignedAttributes = mutableStateOf<Map<Atributo, Int>>(emptyMap())
        private set

    var currentAttributeIndexToAssign = mutableStateOf(0)
        private set




    fun onRaceSelected(raca: Raca) {
        selectedRace.value = raca
        currentStep.value = CreationStep.CLASS
    }

    fun onClassSelected(classe: Classe) {
        selectedClass.value = classe
        currentStep.value = CreationStep.ATTRIBUTE_METHOD
    }

    fun onDistributionMethodSelected(method: Distribuicao) {
        when (method) {
            Distribuicao.CLASSICO -> {
                val rolls = attributeRoller.rollClassic()
                // Atribui diretamente na ordem
                val finalAttributes = mapOf(
                    Atributo.FORCA to rolls[0],
                    Atributo.DESTREZA to rolls[1],
                    Atributo.CONSTITUICAO to rolls[2],
                    Atributo.INTELIGENCIA to rolls[3],
                    Atributo.SABEDORIA to rolls[4],
                    Atributo.CARISMA to rolls[5]
                )
                createCharacter(finalAttributes)
            }
            Distribuicao.AVENTUREIRO -> {
                rolledAttributeValues.value = attributeRoller.rollAdventurer()
                currentStep.value = CreationStep.ATTRIBUTE_ASSIGNMENT
            }
            Distribuicao.HEROICO -> {
                rolledAttributeValues.value = attributeRoller.rollHeroic()
                currentStep.value = CreationStep.ATTRIBUTE_ASSIGNMENT
            }
        }
    }

    fun onAttributeAssigned(atributo: Atributo, valor: Int) {

        val newAssignedAttributes = assignedAttributes.value.toMutableMap()
        newAssignedAttributes[atributo] = valor
        assignedAttributes.value = newAssignedAttributes


        val nextIndex = currentAttributeIndexToAssign.value + 1
        if (nextIndex < rolledAttributeValues.value.size) {
            currentAttributeIndexToAssign.value = nextIndex
        } else {

            createCharacter(assignedAttributes.value)
        }
    }

    private fun createCharacter(finalAttributesMap: Map<Atributo, Int>) {
        val dist = DistribuicaoAtributos(Distribuicao.CLASSICO) // A opção aqui não importa mais
        dist.atributos = finalAttributesMap

        finalCharacter.value = Personagem(
            nome = characterName.value,
            raca = selectedRace.value!!,
            classe = selectedClass.value!!,
            distribuicaoAtributos = dist
        )
        currentStep.value = CreationStep.SUMMARY
    }

    fun restart() {
        currentStep.value = CreationStep.RACE
        selectedRace.value = null
        selectedClass.value = null
        finalCharacter.value = null
        rolledAttributeValues.value = emptyList()
        assignedAttributes.value = emptyMap()
        currentAttributeIndexToAssign.value = 0
    }
}