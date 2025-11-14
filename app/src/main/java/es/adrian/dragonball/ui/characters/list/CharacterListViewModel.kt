package es.adrian.dragonball.ui.characters.list

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import es.adrian.dragonball.data.repository.character.CharactersRepository
import javax.inject.Inject

@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val repository: CharactersRepository
): ViewModel() {
}