package org.jsoup.lab;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentOutlineTest {
    @Test
    void returnsHeadingsInDocumentOrderWithNormalizedTextAndIndentation() {
        Document document = Jsoup.parse(
                "<h1> Kurs </h1>" +
                        "<p>Text som ska ignoreras</p>" +
                        "<h2> Vecka <em>43</em> </h2>" +
                        "<h3>Tisdag</h3>" +
                        "<h6>Sista</h6>"
        );

        assertEquals(
                "Kurs\n  Vecka 43\n    Tisdag\n          Sista",
                document.outline()
        );
    }

    @Test
    void returnsEmptyStringWhenThereAreNoHeadings() {
        Document document = Jsoup.parse("<p>Ingen rubrik</p>");

        assertEquals("", document.outline());
    }
}
