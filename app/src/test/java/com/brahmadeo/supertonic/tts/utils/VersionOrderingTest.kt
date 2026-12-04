package com.brahmadeo.supertonic.tts.utils

import com.brahmadeo.supertonic.tts.model.VoiceOption
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Test

class VersionOrderingTest {

    @Test
    fun englishOffersEveryVersionNewestFirst() {
        assertEquals(listOf("v3", "v2", "v1"), AssetManager.getSupportedVersionsForLanguage("en"))
    }

    @Test
    fun languageWithTwoVersionsIsOrderedNewestFirst() {
        assertEquals(listOf("v3", "v2"), AssetManager.getSupportedVersionsForLanguage("fr"))
        assertEquals(listOf("v3", "v2"), AssetManager.getSupportedVersionsForLanguage("pt"))
        assertEquals(listOf("v3", "v2"), AssetManager.getSupportedVersionsForLanguage("es"))
        assertEquals(listOf("v3", "v2"), AssetManager.getSupportedVersionsForLanguage("ko"))
    }

    @Test
    fun v3OnlyLanguageListsJustOneVersion() {
        assertEquals(listOf("v3"), AssetManager.getSupportedVersionsForLanguage("de"))
        assertEquals(listOf("v3"), AssetManager.getSupportedVersionsForLanguage("ja"))
        assertEquals(listOf("v3"), AssetManager.getSupportedVersionsForLanguage("hi"))
    }

    @Test
    fun localeTagsAreNormalizedBeforeLookup() {
        assertEquals(listOf("v3", "v2", "v1"), AssetManager.getSupportedVersionsForLanguage("en-US"))
        assertEquals(listOf("v3", "v2", "v1"), AssetManager.getSupportedVersionsForLanguage("EN"))
        assertEquals(listOf("v3", "v2"), AssetManager.getSupportedVersionsForLanguage("pt_BR"))
    }

    @Test
    fun englishDefaultStaysV1SoBehaviourIsUnchanged() {
        assertEquals("v1", AssetManager.getModelVersionForLanguage("en"))
        assertEquals("v1", AssetManager.resolveModelVersion("default", "en"))
    }

    @Test
    fun voiceKeyRoundTrips() {
        val voice = VoiceOption("v3", "F3.json", "Jessica")
        assertEquals("v3|F3.json", voice.key)
        assertFalse(voice.isCustom)
        assertEquals("v3" to "F3.json", VoiceOption.parseKey(voice.key))
        assertEquals("v2" to "M2.json", VoiceOption.parseKey("v2|M2.json"))
        assertEquals("v2" to "custom_voice.json", VoiceOption.parseKey("v2|custom_voice.json"))
    }

    @Test
    fun malformedVoiceKeysAreRejected() {
        assertNull(VoiceOption.parseKey(null))
        assertNull(VoiceOption.parseKey(""))
        assertNull(VoiceOption.parseKey("F3.json"))
        assertNull(VoiceOption.parseKey("|F3.json"))
        assertNull(VoiceOption.parseKey("v3|"))
    }
}
