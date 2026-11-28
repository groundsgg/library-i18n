package gg.grounds.i18n

import java.util.Locale

/**
 * The languages a player can pick, in the order a picker lists them.
 *
 * One list for the platform, so the language picker and [BundleCheck] cannot drift apart: adding a
 * language here makes every plugin's bundle check fail until that plugin translates it.
 */
object SupportedLocales {
    @JvmField
    val ALL: List<Locale> = listOf(Locale.ENGLISH, Locale.GERMAN, Locale.FRENCH, Locale.of("es"))

    /** The language name in the reader's language, without a regional suffix. */
    @JvmStatic
    fun displayName(language: Locale, reader: Locale): String = language.getDisplayLanguage(reader)

    /** Native names keep the picker usable even when the reader selected the wrong language. */
    @JvmStatic
    fun commandChoices(): String =
        ALL.joinToString(", ") { "${displayName(it, it)} (/lang ${it.language})" }
}
