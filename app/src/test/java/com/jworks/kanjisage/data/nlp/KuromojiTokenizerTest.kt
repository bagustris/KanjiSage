package com.jworks.kanjisage.data.nlp

import org.junit.Assert.assertEquals
import org.junit.Test

class KuromojiTokenizerTest {

    @Test
    fun `katakanaToHiragana converts the whole katakana letter range`() {
        assertEquals("がっこう", KuromojiTokenizer.katakanaToHiragana("ガッコウ"))
        assertEquals("ぁゔゕゖ", KuromojiTokenizer.katakanaToHiragana("ァヴヵヶ"))
    }

    @Test
    fun `katakanaToHiragana keeps the long vowel mark and middle dot`() {
        assertEquals("こーひー", KuromojiTokenizer.katakanaToHiragana("コーヒー"))
        assertEquals("ぺーじ", KuromojiTokenizer.katakanaToHiragana("ページ"))
        assertEquals("・", KuromojiTokenizer.katakanaToHiragana("・"))
    }
}
