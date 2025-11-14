def esPar(n: Int): Int = if (n % 2 == 0) 1 else 0
val nums: List[Int] = List(1,2,3,4,5,6)

nums.map(esPar).sum
//HOLA ESTO SOLO SE VERA EN LA BRANCH IA