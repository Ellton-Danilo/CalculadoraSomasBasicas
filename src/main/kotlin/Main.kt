fun main() {
    // Cria uma instância da classe Calculadora
    val calc = Calculadora()
    // Variável para armazenar a escolha do usuário no menu
    var escolha = 0

    // Estrutura de repetição que continua enquanto a escolha não for 5 (encerrar)
    while (escolha != 5) {
        // Chama o método que mostra o menu de opções
        calc.apresentacao()
        // Lê a opção do usuário e converte para inteiro
        escolha = readln().toInt()

        // Verifica se a escolha está entre 1 e 4 (operações válidas)
        if (escolha in 1..4) {
            println("Favor digite os números para que o cálculo seja efetuado:")
            // Lê os dois números que serão usados na operação
            val numA = readln().toInt()
            val numB = readln().toInt()

            // Executa a operação de acordo com a escolha do usuário
            when (escolha) {
                1 -> calc.adicao(numA, numB)        // Chama o método de adição
                2 -> calc.subtracao(numA, numB)     // Chama o método de subtração
                3 -> calc.multiplicacao(numA, numB) // Chama o método de multiplicação
                4 -> calc.divisao(numA, numB)       // Chama o método de divisão
            }

            // Mostra o resultado da operação
            calc.mostrarResultado()
        } else if (escolha == 5) {
            // Mensagem de encerramento caso o usuário escolha 5
            println("Calculadora encerrada. Até mais!")
        } else {
            // Mensagem caso o usuário digite uma opção inválida
            println("Opção inválida! Tente novamente.")
        }
    }
}

// Definição da classe Calculadora
class Calculadora {
    // Variável privada para armazenar o resultado final da operação
    private var resultadoFinal: Int = 0

    // Método que apresenta o menu de opções ao usuário
    fun apresentacao() {
        println("\nSeja bem-vindo à sua calculadora predileta! Digite a opção desejada:")
        println("1. Adição")
        println("2. Subtração")
        println("3. Multiplicação")
        println("4. Divisão")
        println("5. Encerrar calculadora")
    }

    // Método que mostra o resultado armazenado em resultadoFinal
    fun mostrarResultado() {
        println("O resultado é: $resultadoFinal")
    }

    // Método que realiza a adição de dois números
    fun adicao(a: Int, b: Int) {
        resultadoFinal = a + b
    }

    // Método que realiza a subtração de dois números
    fun subtracao(a: Int, b: Int) {
        resultadoFinal = a - b
    }

    // Método que realiza a multiplicação de dois números
    fun multiplicacao(a: Int, b: Int) {
        resultadoFinal = a * b
    }

    // Método que realiza a divisão de dois números
    fun divisao(a: Int, b: Int) {
        if (b != 0) {
            resultadoFinal = a / b
        } else {
            // Trata o erro de divisão por zero
            println("Erro: divisão por zero!")
            resultadoFinal = 0
        }
    }
}