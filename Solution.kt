import java.util.TreeMap

fun minimumRooms(meetings: List<Pair<Int,Int>>): Int {
    val changes = TreeMap<Int,Int>()
    for ((start,end) in meetings) {
        require(start <= end)
        if (start == end) continue
        changes[start] = changes.getOrDefault(start,0) + 1
        changes[end] = changes.getOrDefault(end,0) - 1
    }
    var occupied = 0
    var peak = 0
    for (change in changes.values) {
        occupied += change
        peak = maxOf(peak,occupied)
    }
    return peak
}

fun main() {
    println(minimumRooms(listOf(0 to 30,5 to 10,15 to 20)))
}
