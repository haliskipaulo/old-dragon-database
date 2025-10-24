package com.example.olddragondatabase.ui.character_creation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import backend.*
import com.example.olddragondatabase.data.database.PersonagemViewModel
import com.example.olddragondatabase.data.database.Personagem as DbPersonagem
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterCreationScreen(vm: CharacterCreationViewModel = viewModel(), pvm: PersonagemViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Criação de Personagem") })
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            when (vm.currentStep.value) {
                CreationStep.RACE -> RaceSelectionStep(onRaceSelected = vm::onRaceSelected)
                CreationStep.CLASS -> ClassSelectionStep(onClassSelected = vm::onClassSelected)
                CreationStep.ATTRIBUTE_METHOD -> AttributeMethodStep(onMethodSelected = vm::onDistributionMethodSelected)
                CreationStep.ATTRIBUTE_ASSIGNMENT -> AttributeAssignmentStep(
                    valuesToAssign = vm.rolledAttributeValues.value,
                    currentIndex = vm.currentAttributeIndexToAssign.value,
                    assignedAttributes = vm.assignedAttributes.value,
                    onAttributeAssigned = vm::onAttributeAssigned
                )
                CreationStep.SUMMARY -> SummaryStep(
                    character = vm.finalCharacter.value,
                    onRestart = vm::restart,
                    onSave = { backendPersonagem : Personagem? ->
                        if (backendPersonagem == null) return@SummaryStep

                        val dbPersonagem = DbPersonagem(
                            id = 0,
                            nome = backendPersonagem.nome,
                            raca = backendPersonagem.raca.javaClass.simpleName,
                            classe = backendPersonagem.classe.javaClass.simpleName,
                            carisma = backendPersonagem.distribuicaoAtributos.atributos[Atributo.CARISMA] ?: 0,
                            constituicao = backendPersonagem.distribuicaoAtributos.atributos[Atributo.CONSTITUICAO] ?: 0,
                            destreza = backendPersonagem.distribuicaoAtributos.atributos[Atributo.DESTREZA] ?: 0,
                            forca = backendPersonagem.distribuicaoAtributos.atributos[Atributo.FORCA] ?: 0,
                            inteligencia = backendPersonagem.distribuicaoAtributos.atributos[Atributo.INTELIGENCIA] ?: 0,
                            sabedoria = backendPersonagem.distribuicaoAtributos.atributos[Atributo.SABEDORIA] ?: 0
                        )

                        pvm.inserirPersonagem(dbPersonagem)

                        vm.restart()
                    }
                )
            }
        }
    }
}

@Composable
fun SummaryStep(
    character: Personagem?,
    onRestart: () -> Unit,
    onSave: (Personagem?) -> Unit
) {
    if (character == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("FICHA DO PERSONAGEM", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(16.dp))
                Text("Nome: ${character.nome}", style = MaterialTheme.typography.titleLarge)
                Text("Raça: ${character.raca.javaClass.simpleName} | Classe: ${character.classe.javaClass.simpleName}")
                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Text("Atributos:", fontWeight = FontWeight.Bold)
                character.distribuicaoAtributos.atributos.forEach { (attr, value) ->
                    Text("- ${attr.name}: $value")
                }
                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Text("Proficiências:", fontWeight = FontWeight.Bold)
                Text("- Armas: ${character.classe.armas}")
                Text("- Armaduras: ${character.classe.armaduras}")
                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Text("Habilidades Raciais:", fontWeight = FontWeight.Bold)
                character.raca.mapaAtributos.keys.forEach { skill ->
                    Text("- $skill")
                }
            }
        }
        Spacer(Modifier.height(24.dp))

        // Adiciona o botão de Salvar
        Button(onClick = { onSave(character) }) {
            Text("Salvar Personagem")
        }

        Spacer(Modifier.height(8.dp))

        Button(onClick = onRestart, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)) {
            Text("Criar Novo Personagem")
        }
    }
}

@Composable
fun StepTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineMedium,
        modifier = Modifier.padding(16.dp),
        textAlign = TextAlign.Center
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectionCard(title: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(16.dp),
            fontSize = 18.sp
        )
    }
}

@Composable
fun RaceSelectionStep(onRaceSelected: (Raca) -> Unit) {
    val races = listOf(Humano(), Anao(), Elfo(), Halfling())
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        StepTitle("Escolha sua Raça")
        LazyColumn {
            items(races) { raca ->
                SelectionCard(title = raca.javaClass.simpleName) {
                    onRaceSelected(raca)
                }
            }
        }
    }
}

@Composable
fun ClassSelectionStep(onClassSelected: (Classe) -> Unit) {
    val classes = listOf(Guerreiro(), Mago(), Ladrao())
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        StepTitle("Escolha sua Classe")
        LazyColumn {
            items(classes) { classe ->
                SelectionCard(title = classe.javaClass.simpleName) {
                    onClassSelected(classe)
                }
            }
        }
    }
}

@Composable
fun AttributeMethodStep(onMethodSelected: (Distribuicao) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        StepTitle("Escolha o Método de Atributos")
        SelectionCard(title = "Clássico (3d6 em ordem)") { onMethodSelected(Distribuicao.CLASSICO) }
        SelectionCard(title = "Aventureiro (3d6 distribuído)") { onMethodSelected(Distribuicao.AVENTUREIRO) }
        SelectionCard(title = "Heróico (4d6-menor distribuído)") { onMethodSelected(Distribuicao.HEROICO) }
    }
}

@Composable
fun AttributeAssignmentStep(
    valuesToAssign: List<Int>,
    currentIndex: Int,
    assignedAttributes: Map<Atributo, Int>,
    onAttributeAssigned: (Atributo, Int) -> Unit
) {
    val currentValue = valuesToAssign.getOrNull(currentIndex) ?: return
    val availableAttributes = Atributo.entries.filter { !assignedAttributes.containsKey(it) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Valores Rolados: ${valuesToAssign.joinToString()}", fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        Text("Aloque o valor:", fontSize = 20.sp)
        Text("$currentValue", fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.height(16.dp))
        Text("Para o atributo:", fontSize = 20.sp)

        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(availableAttributes) { atributo ->
                Button(
                    onClick = { onAttributeAssigned(atributo, currentValue) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Text(atributo.name)
                }
            }
        }
    }
}

@Composable
fun SummaryStep(character: Personagem?, onRestart: () -> Unit) {
    if (character == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("FICHA DO PERSONAGEM", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(16.dp))
                Text("Nome: ${character.nome}", style = MaterialTheme.typography.titleLarge)
                Text("Raça: ${character.raca.javaClass.simpleName} | Classe: ${character.classe.javaClass.simpleName}")
                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Text("Atributos:", fontWeight = FontWeight.Bold)
                character.distribuicaoAtributos.atributos.forEach { (attr, value) ->
                    Text("- ${attr.name}: $value")
                }
                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Text("Proficiências:", fontWeight = FontWeight.Bold)
                Text("- Armas: ${character.classe.armas}")
                Text("- Armaduras: ${character.classe.armaduras}")
                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Text("Habilidades Raciais:", fontWeight = FontWeight.Bold)
                character.raca.mapaAtributos.keys.forEach { skill ->
                    Text("- $skill")
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(onClick = onRestart) {
            Text("Criar Novo Personagem")
        }
    }
}