fun main() {

  var saldo = 0.0
  var sair = false

  while (!sair) {
    println("\n 1 -> Depositar Valor \n 2 -> SACAR \n 3 -> Consultar \n 999 -> Sair ")
    var opcao = readLine()?.toInt()

    when (opcao) {
      1 -> {
        println("Digite o valor a ser depositado: ")
        var valor = readLine()!!.toDouble()

        saldo += valor

        println("Seu novo saldo é: R$ $saldo")
      }
      2 -> {
        println("Digite o valor a ser sacado: ")
        var valor = readLine()!!.toDouble()
        if (saldo >= valor) {
          saldo -= valor
          print("Seu novo saldo é: R$ $saldo")
        } else {
          println("Saldo Insuficiente, Tente novamente")
        }
      }
      3 -> {
        println("Seu saldo é : $saldo")
      }
      999 -> {
        println("Ate a proxima")
        sair = true
      }
      else -> {
        println("opcao invalida tente novamente")
      }
    }
  }
}
