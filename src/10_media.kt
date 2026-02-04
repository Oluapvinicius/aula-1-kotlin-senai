fun main() {
    fun calcMedia(a: Int, b: Int, c: Int){
        val nota1 = a
        val nota2 = b
        val nota3 = c

        val media = (nota1 + nota2 + nota3) / 3
        println("Sua media é $media")
    }
    calcMedia(a = 7, b = 6 , c = 5)
}