fun main() {

//    fun findMaiorNumberArray(nums: IntArray): Int {
//        var maiorNumber = nums[0]
//
//        for (i in nums.indices) {
//            if (nums[i] > maiorNumber) {
//                maiorNumber = nums[i]
//            }
//        }
//        return maiorNumber
//    }
//
//    val resultado = findMaiorNumberArray(intArrayOf(1, 2, 3, 4, 5))
//    println(resultado)


    val numeros = listOf(2, 42 ,3 ,2 ,45)

    var maiorNumero = 0

//    maiorNumero = numeros.max()
//    println("A maior numero é: $maiorNumero")
    for (numero in numeros) {
        if (numero > maiorNumero ) {
            maiorNumero = numero
        }
    }

    println(maiorNumero)


}
