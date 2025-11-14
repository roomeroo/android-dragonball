package es.adrian.dragonball.remote.character

import es.adrian.dragonball.data.model.Character
import kotlinx.coroutines.delay

class CharacterRemoteRepository: CharacterRemoteRepositoryInterface {
    override suspend fun readOne(id: Int): Character {
        delay(3000L)
        return goku
    }

    override suspend fun readAll(): List<Character> {
        delay(3000L)
        return listOf(goku,goku,goku)
    }


    val goku = Character(
        id = 1,
        name = "goku",
        ki = "123",
        description = "asdasdasd",
        image = "imagen"
    )
}