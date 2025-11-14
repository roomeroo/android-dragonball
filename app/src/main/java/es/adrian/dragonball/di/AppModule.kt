package es.adrian.dragonball.di

import dagger.Binds
import dagger.Module
import es.adrian.dragonball.data.repository.character.CharactersRepository
import es.adrian.dragonball.remote.character.CharacterRemoteRepositoryInterface
import javax.inject.Singleton

@Module
abstract class AppModule{

    @Binds
    @Singleton
    abstract fun bindCharacterRepository( repository: CharactersRepository ): CharacterRemoteRepositoryInterface
}