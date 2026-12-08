# Laboration: Med en AI-agent i jsoup

Namn: Benjamin Sandell

## Del 1: Undersök

Svara kort och ange för varje svar var i koden du kontrollerade det (`ClassName.java:rad`).

1. Vad händer när man anropar `Jsoup.parse(String)`? Vilka klasser är inblandade?


`Jsoup.parse(String)` tolkar strängen som HTML och returnerar ett `Document`-objekt. Den hämtar inte något från nätet; bas-URI:n sätts till `""`.

**Kodvägen**

- `src/main/java/org/jsoup/Jsoup.java:77–79`: anropar `Parser.parse(html, "")`.
- `src/main/java/org/jsoup/parser/Parser.java:280–282`: skapar en `HtmlTreeBuilder`, omsluter strängen i `StringReader` och startar parsningen.
- `src/main/java/org/jsoup/parser/TreeBuilder.java:81–85, 133–160`: initierar dokumentet och läser token tills indata tar slut.
- `CharacterReader` och `Tokeniser` läser tecken och skapar token; `HtmlTreeBuilder` använder reglerna i `HtmlTreeBuilderState` för att bygga DOM-trädet med noder som `Element` och `TextNode`.

Resultatet är alltså ett HTML-`Document` byggt från den givna strängen.

2. Vilka klasser ärver från `Node`? Vilka är abstrakta, och vad är `LeafNode` till för?

`Node` är abstrakt. Direkt från den ärver `Element` och abstrakta `LeafNode`. `LeafNode` har konkreta underklasser som `TextNode`, `Comment`, `DataNode`, `DocumentType`, `ProcessingInstruction` och `XmlDeclaration` (`CDataNode` ärver från `TextNode`). `Document` och `FormElement` ärver från `Element`.

`LeafNode` samlar gemensam funktionalitet för noder utan barn, bland annat kompakt innehållslagring och attributhantering. Se `src/main/java/org/jsoup/nodes/Node.java`, `LeafNode.java` och respektive nodklass.
3. Vad är `NodeVisitor`? Ge ett exempel på en klass i jsoup som implementerar det.

`NodeVisitor` är ett gränssnitt i `org.jsoup.select` för att besöka noder i ett DOM-träd. `head(node, depth)` anropas när en nod nås och `tail(node, depth)` efter att dess barn har behandlats.

Exempel: `FormattingVisitor` i `src/main/java/org/jsoup/examples/HtmlToPlainText.java` implementerar `NodeVisitor` för att formatera text och länkar. Traverseringen startas med `NodeTraversor`.

`**Klassdiagram**: Kunde agenten slutföra uppgiften? I vilket format skapade agenten diagrammet? Stämmer diagrammet överens med koden?

Ja, jag frågade efter UML då det är enklast att kolla i browsern jämfört med t.ex. astah och den gjorde det i plantuml. 

Det är många steg men ja det ser korrekt ut.

## Del 2 och 3: Bygg och granska

Besvara följande för varje uppgift (1-4) du/ni hunnit med:

1. **Allmänt resultat**: Kunde agenten slutföra uppgiften? Behövdes det upprepade promptningar?
2. **Korrekthet**: Är testfallen skrivna av agenten korrekta och tillräckliga?
3. **Stil**: Följer koden samma stil som det övriga projektet (Javadoc, namngivning, etc)?
4. **Inkapsling och SOLID**: Är det rätt klass som har fått ansvaret? Har agenten gjort något publikt som borde vara privat?
5. **Övrig förbättringspotential**: Finns det t.ex. upprepad kod, eller kod som är krångligare än den behöver vara?

Jag gjorde uppgift 1 och 2, jag anser att AIn lyckades med dem. Implementationerna var inte onödigt komplicerade och bra kommentarer. 
## Reflektion

1. Var var AI:n till mest nytta, och var gjorde den mest fel?
   
   Den lyckades med allt som behövdes denna gång, enda felet var väl att den började prata på finska i början

2. Hur visste du att koden var rätt? Vad betydde testerna för det?
   
   Jag frågade hur dess implementation skulle se ut innan den la till den och läste koden.

3. Vad skulle du behöva kunna för att arbeta så här på ett jobb, som du inte kunde före kursen?

      Var ovan med git branches innan kursen.
