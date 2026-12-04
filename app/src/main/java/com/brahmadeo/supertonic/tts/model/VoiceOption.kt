package com.brahmadeo.supertonic.tts.model

/**
 * A selectable voice style.
 *
 * Voice definitions are plain JSON files that live at
 * "filesDir/<version>/voice_styles/<fileName>". The model version is *not* stored
 * inside the JSON - it is implied by the directory the file sits in - so it has to
 * be carried alongside the file name in the UI.
 *
 * @param version model version the file belongs to, one of "v1", "v2" or "v3".
 * @param fileName file name inside the version's voice_styles directory, e.g. "F3.json".
 * @param displayName localized friendly name shown to the user.
 * @param isCustom true for user supplied / bundled custom styles, false for the
 *   built-in M1..M5 and F1..F5 styles that ship with every model download.
 */
data class VoiceOption(
    val version: String,
    val fileName: String,
    val displayName: String,
    val isCustom: Boolean = false
) {
    /**
     * Version qualified identity. Two models can both have an "F3.json", so the bare
     * file name is ambiguous once voices from several versions are listed together.
     */
    val key: String get() = "$version|$fileName"

    companion object {
        /** Splits a [key] back into (version, fileName). Returns null when malformed. */
        fun parseKey(key: String?): Pair<String, String>? {
            if (key.isNullOrBlank()) return null
            val separator = key.indexOf('|')
            if (separator <= 0 || separator >= key.length - 1) return null
            return key.substring(0, separator) to key.substring(separator + 1)
        }
    }
}
