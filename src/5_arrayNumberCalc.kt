fun main() {
    fun calArray (){
        val array = arrayOf(1, 2, 3, 4)

        val somar = array.sum()
        println("Resultado $somar")
    }
    calArray()

    fun calArray2 (a: Int, b: Int, c: Int, d: Int, e: Int) {
        val array = arrayOf(a, b, c, d, e)

        val somar = array.sum()
        println("Resultado $somar")
    }
    calArray2(1, 2, 3, 4, 5)
}