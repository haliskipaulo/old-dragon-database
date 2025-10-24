package backend

import kotlin.random.Random

class AttributeRoller {

    // Rola 3d6
    fun rollClassic(): List<Int> {
        val sortedRolls = mutableListOf<Int>()
        for (i in 1..6) {
            val roll = List(3) { Random.nextInt(1, 7) }.sum()
            sortedRolls.add(roll)
        }

        sortedRolls.sortDescending()
        return sortedRolls
    }

    // Rola 3d6
    fun rollAdventurer(): List<Int> {
        return List(6) {
            List(3) { Random.nextInt(1, 7) }.sum()
        }
    }

    // Rola 4d6 e descarta o menor
    fun rollHeroic(): List<Int> {
        return List(6) {
            val rolls = List(4) { Random.nextInt(1, 7) }.sorted()
            rolls.drop(1).sum()
        }
    }
}