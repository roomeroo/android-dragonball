package es.adrian.dragonball.ui.navigation

import es.adrian.dragonball.data.model.Character
import es.adrian.dragonball.data.model.Planet
import kotlinx.serialization.Serializable

@Serializable
sealed class Routes(
    val routes: String
){
    object Characters: Routes("characters")

    object Planets: Routes("planets")

    data class Detail(
        val character_id: Int?,
        val planet_id: Int?
    ): Routes("detail")
}
