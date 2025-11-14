package es.adrian.dragonball.data.repository.character

import es.adrian.dragonball.data.model.Character

interface CharactersRepository {
    suspend fun readOneCharacter(id: Int): Character?

    suspend fun readAllCharacters(): List<Character>
}