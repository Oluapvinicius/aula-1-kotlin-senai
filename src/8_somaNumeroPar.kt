fun main() {
    fun calArray2 (a: Int, b: Int, c: Int, d: Int, e: Int) {
        val array = arrayOf(a, b, c, d, e)
        var somarPares = 0

       for(numero in array) {
           if (numero % 2 == 0) {
               somarPares += numero
           }
       }
        println(somarPares)
    }
    calArray2(1, 2, 3, 4, 5)
}
