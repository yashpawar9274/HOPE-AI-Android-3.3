package com.jarvis.assistant.network

import com.jarvis.assistant.ai.AssistantPersona
import org.json.JSONArray
import org.json.JSONObject

object PersonaToolDeclarations {
    fun addTo(declarations: JSONArray) {
        declarations.put(
            JSONObject().apply {
                put("name", "switch_persona")
                put(
                    "description",
                    "Changes the active HOPE assistant persona only after the user clearly and explicitly requests a switch or confirms a handoff. Do not call merely because another persona name was mentioned or used as an address. Preserve and continue any task from the same user request after switching."
                )
                put("parameters", JSONObject().apply {
                    put("type", "OBJECT")
                    put(
                        "properties",
                        JSONObject().put(
                            "target_persona",
                            JSONObject().apply {
                                put("type", "STRING")
                                put("enum", JSONArray().apply {
                                    AssistantPersona.entries.forEach { put(it.displayName) }
                                })
                                put("description", "The persona the user explicitly selected.")
                            }
                        )
                    )
                    put("required", JSONArray().put("target_persona"))
                })
            }
        )
    }
}
