package com.example.olddragondatabase.ui.character_creation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.olddragondatabase.data.database.PersonagemViewModel
import com.example.olddragondatabase.data.database.Personagem as DbPersonagem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(
    pvm: PersonagemViewModel
) {
    val personagens by pvm.personagens.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Personagens Salvos") })
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (personagens.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Nenhum personagem salvo.",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = personagens,
                        key = { it.id }
                    ) { personagem ->
                        CharacterItemCard(
                            personagem = personagem,
                            onDelete = {
                                pvm.deletarPersonagem(personagem)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CharacterItemCard(
    personagem: DbPersonagem,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = personagem.nome,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${personagem.raca} ${personagem.classe}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Deletar Personagem",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Text("FOR: ${personagem.forca} | DES: ${personagem.destreza} | CON: ${personagem.constituicao}", fontSize = 12.sp)
            Text("INT: ${personagem.inteligencia} | SAB: ${personagem.sabedoria} | CAR: ${personagem.carisma}", fontSize = 12.sp)
        }
    }
}