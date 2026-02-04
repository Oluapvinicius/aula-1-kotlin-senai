fun main() {

    fun faixaEtaria (a : Int){
        val idade = a

        if (idade in 0 .. 11){
            println("Voce tem $idade voce e uma Crianca")

        }else if (idade <= 17){
            println("Voce tem $idade voce e um Adolecente")
        }else if (idade <= 59){
            println("Voce tem $idade voce e um Adulto")
        }else if (idade >= 60){
            println("voce tem $idade voce e um idoso")
        }
    }
    faixaEtaria(a = 2)

}