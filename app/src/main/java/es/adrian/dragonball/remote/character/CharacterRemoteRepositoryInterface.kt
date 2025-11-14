package es.adrian.dragonball.remote.character

import es.adrian.dragonball.data.model.Character

interface CharacterRemoteRepositoryInterface {

    //get a la pokeapi
    suspend fun readOne(id:Int): Character?

    suspend fun readAll(): List<Character>
}
