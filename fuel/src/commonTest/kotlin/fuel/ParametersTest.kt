package fuel

import kotlin.test.Test
import kotlin.test.assertEquals

class ParametersTest {
    @Test
    fun parametersGoBeforeFragment() {
        val url = "https://example.com/items#details?tab=1"
        assertEquals("https://example.com/items?q=a%23b#details?tab=1", url.fillURLWithParameters(listOf("q" to "a#b")))
    }

    @Test
    fun parametersExtendQueryBeforeFragment() {
        val url = "https://example.com/items?page=1#details"
        assertEquals("https://example.com/items?page=1&sort=id#details", url.fillURLWithParameters(listOf("sort" to "id")))
    }

    @Test
    fun parametersWithQuestionMarkOnURL() {
        val test = "http://example.com?".fillURLWithParameters(listOf("test" to "url"))
        assertEquals("http://example.com?&test=url", test)
    }

    @Test
    fun parametersWithQuestionMarkOnParameter() {
        val test = "http://example.com".fillURLWithParameters(listOf("?test" to "url"))
        assertEquals("http://example.com?%3Ftest=url", test)
    }

    @Test
    fun parametersWithEmptyParameter() {
        val test = "http://example.com".fillURLWithParameters(listOf())
        assertEquals("http://example.com?", test)
    }

    @Test
    fun parametersWithQuestionMarkAndEmptyParameter() {
        val test = "http://example.com?".fillURLWithParameters(listOf())
        assertEquals("http://example.com?", test)
    }
}
