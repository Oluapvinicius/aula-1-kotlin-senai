fun main() {
    fun tabuadaNum (a : Int){
        val tamanho = 1 .. 10


        println("tabuada numero $a")
        for (i in tamanho){
            val resutado = a * i
            println("$a + $i = $resutado")
        }
    }
    println(tabuadaNum(a = 3))
}