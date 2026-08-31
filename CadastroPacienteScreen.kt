package com.sorrisoconectado.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Tela STATEFUL: é aqui que os estados reativos vivem (mutableStateOf + remember).
 * Ela "eleva" (hoisting) o estado e repassa para os componentes stateless abaixo.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroPacienteScreen() {

    // --- Estados do formulário ---
    // rememberSaveable: sobrevive à rotação de tela / mudanças de configuração
    var nome by rememberSaveable { mutableStateOf("") }
    var telefone by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }

    // Estado de controle da UI (feedback visual)
    var cadastroConfirmado by remember { mutableStateOf(false) }
    var erroValidacao by remember { mutableStateOf(false) }

    // Validação simples: nome e telefone são obrigatórios
    val formularioValido = nome.isNotBlank() && telefone.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Sorriso Conectado") })
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            CabecalhoFormulario(
                titulo = "Cadastro de Paciente",
                subtitulo = "Preencha os dados abaixo para registrar um novo paciente"
            )

            CampoTexto(
                label = "Nome completo",
                valor = nome,
                onValorChange = {
                    nome = it
                    cadastroConfirmado = false
                },
                isError = erroValidacao && nome.isBlank(),
                supportingText = if (erroValidacao && nome.isBlank()) "Campo obrigatório" else null
            )

            CampoTexto(
                label = "Telefone",
                valor = telefone,
                onValorChange = {
                    telefone = it
                    cadastroConfirmado = false
                },
                isError = erroValidacao && telefone.isBlank(),
                supportingText = if (erroValidacao && telefone.isBlank()) "Campo obrigatório" else null
            )

            CampoTexto(
                label = "E-mail (opcional)",
                valor = email,
                onValorChange = {
                    email = it
                    cadastroConfirmado = false
                }
            )

            BotaoSalvar(habilitado = true) {
                if (formularioValido) {
                    erroValidacao = false
                    cadastroConfirmado = true
                } else {
                    erroValidacao = true
                    cadastroConfirmado = false
                }
            }

            if (cadastroConfirmado) {
                MensagemConfirmacao(nome = nome)
            }
        }
    }
}
