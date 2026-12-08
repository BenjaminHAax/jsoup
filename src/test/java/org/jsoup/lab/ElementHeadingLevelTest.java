package org.jsoup.lab;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ElementHeadingLevelTest {

    @Test
    void returnsLevelForHeadingsAndZeroForOtherElements() {
        Element document = Jsoup.parse(
                "<h1>one</h1><h2>two</h2><h3>three</h3>" +
                        "<h4>four</h4><h5>five</h5><h6>six</h6>" +
                        "<H2>uppercase</H2><h7>seven</h7><header>header</header><p>text</p>"
        );

        assertEquals(1, document.selectFirst("h1").headingLevel());
        assertEquals(2, document.selectFirst("h2").headingLevel());
        assertEquals(3, document.selectFirst("h3").headingLevel());
        assertEquals(4, document.selectFirst("h4").headingLevel());
        assertEquals(5, document.selectFirst("h5").headingLevel());
        assertEquals(6, document.selectFirst("h6").headingLevel());

        // HTML-taggar är skiftlägesokänsliga; H2 behandlas som h2.
        assertEquals(2, document.getElementsByTag("h2").get(1).headingLevel());

        assertEquals(0, document.selectFirst("h7").headingLevel());
        assertEquals(0, document.selectFirst("header").headingLevel());
        assertEquals(0, document.selectFirst("p").headingLevel());
    }
}
