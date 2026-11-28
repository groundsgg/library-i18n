package gg.grounds.i18n

import java.util.Locale
import kotlin.test.Test
import kotlin.test.assertEquals

class SupportedLocalesTest {
    @Test
    fun `language names are readable in the language of the reader`() {
        assertEquals("Deutsch", SupportedLocales.displayName(Locale.GERMAN, Locale.GERMAN))
        assertEquals("German", SupportedLocales.displayName(Locale.GERMAN, Locale.ENGLISH))
        assertEquals("English", SupportedLocales.displayName(Locale.ENGLISH, Locale.ENGLISH))
        assertEquals("français", SupportedLocales.displayName(Locale.FRENCH, Locale.FRENCH))
        assertEquals("español", SupportedLocales.displayName(Locale.of("es"), Locale.of("es")))
    }

    @Test
    fun `language selection remains recognizable after choosing the wrong language`() {
        assertEquals("Deutsch (/lang de)", SupportedLocales.commandChoices().split(", ")[1])
        assertEquals(
            "English (/lang en), Deutsch (/lang de), français (/lang fr), español (/lang es)",
            SupportedLocales.commandChoices(),
        )
    }

    @Test
    fun `regional locale names use their base language`() {
        assertEquals("Deutsch", SupportedLocales.displayName(Locale.GERMANY, Locale.GERMAN))
    }
}
