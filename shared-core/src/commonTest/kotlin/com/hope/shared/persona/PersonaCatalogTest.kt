package com.hope.shared.persona

import kotlin.test.Test
import kotlin.test.assertEquals

class PersonaCatalogTest {
    @Test
    fun resolvesAllSharedPersonasWithoutChangingTheirDefaults() {
        assertEquals(4, PersonaCatalog.profiles.size)
        assertEquals("Aoede", PersonaCatalog.resolve("HOPE").defaultVoice)
        assertEquals(PersonaId.ULTRON, PersonaCatalog.resolve("ultron").id)
        assertEquals(PersonaId.EDITH, PersonaCatalog.resolve("EDITH").id)
        assertEquals(PersonaId.FRIDAY, PersonaCatalog.resolve("friday").id)
        assertEquals(PersonaId.HOPE, PersonaCatalog.resolve("unknown").id)
    }
}
