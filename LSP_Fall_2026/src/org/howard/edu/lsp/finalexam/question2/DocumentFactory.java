package org.howard.edu.lsp.finalexam.question2;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Creates documents using registered document-type suppliers.
 * New types can be added by registering another supplier.
 */
public class DocumentFactory {
    private final Map<String, Supplier<Document>> creators = new HashMap<>();

    /**
     * Creates a factory with the three required document types registered.
     */
    public DocumentFactory() {
        registerDocumentType("PDF", PDFDocument::new);
        registerDocumentType("WORD", WordDocument::new);
        registerDocumentType("TEXT", TextDocument::new);
    }

    /**
     * Registers a creator for a document type.
     *
     * @param type document type name
     * @param creator supplier that creates the document
     * @throws IllegalArgumentException if the type or creator is invalid
     */
    public void registerDocumentType(String type, Supplier<Document> creator) {
        if (type == null || creator == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Document type and creator are required");
        }
        creators.put(type.toUpperCase(Locale.ROOT), creator);
    }

    /**
     * Creates a document for the requested type.
     *
     * @param type document type name
     * @return newly created document
     * @throws IllegalArgumentException if the type is unsupported
     */
    public Document createDocument(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Unsupported document type");
        }
        Supplier<Document> creator = creators.get(type.toUpperCase(Locale.ROOT));
        if (creator == null) {
            throw new IllegalArgumentException("Unsupported document type");
        }
        return creator.get();
    }
}
