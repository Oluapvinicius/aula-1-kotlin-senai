fun main(){
//    fun mandaSalve(nome: String, saudacao: String){
//        println("Salve $nome! $saudacao")
//    }
//    mandaSalve(nome = "Paulo", saudacao= "Vlw!!!")
//    mandaSalve(nome = "Tudo bem?", saudacao= "Como voce esta?")

    val calculo: (a:Int, b: Int) -> Double = {a, b -> (a + b).toDouble()}

    val result = calculo(3,4)

    println(result)



}