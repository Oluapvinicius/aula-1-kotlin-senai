fun main() {

    fun calculo(a:Int){
        val decrecente = a downTo 0
        for (i in decrecente) {

            println("Ordem Decrecente: $i ")
        }
    }
    calculo(a = 50)
}