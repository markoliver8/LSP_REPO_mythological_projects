package org.howard.edu.lsp.finalexam.question2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests document generation and the shared registry.
 */
public class DocumentGeneratorTest {

    /** Verifies generating PDF produces the expected message. */
    @Test
    void testPDFGeneration() {
        DocumentGenerator generator = new DocumentGenerator();
        String result = generator.generate("PDF");
        assertEquals("Generating PDF document", result);
    }

    /** Verifies generating Word produces the expected message. */
    @Test
    void testWordGeneration() {
        DocumentGenerator generator = new DocumentGenerator();
        String result = generator.generate("WORD");
        assertEquals("Generating Word document", result);
    }

    /** Verifies generating Text produces the expected message. */
    @Test
    void testTextGeneration() {
        DocumentGenerator generator = new DocumentGenerator();
        String result = generator.generate("TEXT");
        assertEquals("Generating Text document", result);
    }

    /** Verifies repeated requests for the registry return the same object. */
    @Test
    void testSharedRegistryIdentity() {
        DocumentRegistry registry1 = DocumentRegistry.getInstance();
        DocumentRegistry registry2 = DocumentRegistry.getInstance();
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }

    /** Verifies three documents through different generators add exactly three. */
    @Test
    void testApplicationWideDocumentCount() {
        DocumentGenerator generator1 = new DocumentGenerator();
        DocumentGenerator generator2 = new DocumentGenerator();

        int initialCount = generator1.getDocumentCount();

        generator1.generate("PDF");
        generator2.generate("WORD");
        generator1.generate("TEXT");

        int finalCount = generator2.getDocumentCount();
        assertEquals(3, finalCount - initialCount);
        assertEquals(finalCount, generator1.getDocumentCount());
    }
}
