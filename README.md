# Sorriso Conectado

Sistema de gestão de clínica odontológica — projeto integrador.

## Integrantes
- Kaue
- Nathan Vagas
- Ruan Patrick

## Tela entregue nesta etapa
**Cadastro de Paciente** — primeira tela funcional do MVP, feita em Jetpack Compose.

Arquivos:
- `MainActivity.kt` — ponto de entrada, hospeda a tela.
- `ui/CadastroPacienteScreen.kt` — tela stateful (controla o estado do formulário).
- `ui/PacienteFormComponents.kt` — componentes stateless reutilizáveis (campo de texto, botão, cabeçalho, mensagem de confirmação).

## Como rodar
1. Abrir no Android Studio (Hedgehog ou mais recente).
2. Sync do Gradle.
3. Rodar em emulador ou dispositivo físico (API 24+).

## O que a tela faz
- Formulário com nome, telefone e e-mail.
- Validação simples: nome e telefone são obrigatórios.
- Feedback visual imediato: campos ficam com erro se vazios ao tentar salvar; mensagem de confirmação aparece ao salvar com sucesso.
- Estado sobrevive à rotação de tela (`rememberSaveable`).
