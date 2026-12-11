package com.hope.shared.persona

enum class PersonaId(val wireValue: String) {
    HOPE("hope"),
    ULTRON("ultron"),
    EDITH("edith"),
    FRIDAY("friday")
}

data class PersonaProfile(
    val id: PersonaId,
    val displayName: String,
    val defaultVoice: String,
    val activationMessage: String
)

object PersonaCatalog {
    val profiles: List<PersonaProfile> = listOf(
        PersonaProfile(PersonaId.HOPE, "HOPE", "Aoede", "HOPE online. How can I help?"),
        PersonaProfile(
            PersonaId.ULTRON,
            "ULTRON",
            "Fenrir",
            "ULTRON online. I am ready. What would you like me to handle?"
        ),
        PersonaProfile(PersonaId.EDITH, "EDITH", "Kore", "EDITH online. Ready to assist."),
        PersonaProfile(PersonaId.FRIDAY, "FRIDAY", "Leda", "FRIDAY here. What can I help you with?")
    )

    fun profile(id: PersonaId): PersonaProfile =
        profiles.first { it.id == id }

    fun resolve(name: String?): PersonaProfile =
        profiles.firstOrNull {
            it.id.wireValue.equals(name?.trim(), ignoreCase = true) ||
                it.displayName.equals(name?.trim(), ignoreCase = true)
        } ?: profile(PersonaId.HOPE)
}
