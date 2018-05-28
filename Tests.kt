object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        check(minimumRooms(listOf(0 to 10,10 to 20,15 to 15)) == 1)
        check(minimumRooms(listOf(0 to 30,5 to 10,15 to 20)) == 2)
        check(minimumRooms(emptyList()) == 0)
        println("Tests passed")
    }
}
