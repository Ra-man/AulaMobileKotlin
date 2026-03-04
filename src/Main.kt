//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.time.LocalDate
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun validarPassoAPasso(senha: String): String {
    // 1. Comprimento Máximo
    if (senha.length > 25) {
        return "❌ A senha precisa ter menos de 25 caracteres."
    }

    // 2. Presença de Números
    if (!senha.any { it.isDigit() }) {
        return "❌ Quase lá... mas cadê os números?"
    }

    // 3. Letras Maiúsculas
    if (!senha.any { it.isUpperCase() }) {
        return "❌ Tente adicionar pelo menos uma letra maiúscula."
    }

    // 4. Caracteres Especiais
    val especiais = "!@#$%^&*()-_=+"
    if (!senha.any { it in especiais }) {
        return "❌ Para ser absoluta, ela precisa de um caractere especial (ex: @, #, $)."
    }

    // 5. Verificação de Sequências Óbvias (Opcional, mas recomendado)
    if (senha.contains("123") || senha.lowercase().contains("abc")) {
        return "❌ Evite sequências óbvias como '123' ou 'abc'."
    }

    // 6. Comprimento Mínimo
    if (senha.length < 20) {
        return "❌ A senha precisa ter mais de 20 caracteres."
    }

    // 7. Informe a cidade onde fica a SATC
    val termo = "Criciuma"
    val idx = senha.indexOf(termo)
    if (idx == -1) {
        return "❌ A senha precisa conter a cidade fundadora da SATC."
    }

    // 8. Informe o ano atual
    val anoAtual = LocalDate.now().year.toString()
    if (!senha.contains(anoAtual)) {
        return "❌ A senha precisa conter o ano atual: $anoAtual."
    }

    // 9. Informe o primeiro nome do personagem principal da Webnovel Lord of The mysteries
    val nome = "Klein"
    val idxx = senha.indexOf(nome)
    if (idxx == -1) {
        return "❌ A senha precisa conter o primeiro nome do personagem principal da Webnovel Lord of The mysteries."
    }


    return "✅ Senha válida! 🎉"
}

fun main() {
    println("--- Sistema de Criação de Senha Absoluta ---")

    while (true) {
        print("\nDigite sua senha: ")
        val input = readLine() ?: ""

        val resultado = validarPassoAPasso(input)
        println(resultado)

        if (resultado.startsWith("✅")) break
    }
}