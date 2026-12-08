package org.howard.edu.lsp.finalexam.question2;

/**
 * Generates documents and records successful generations in the shared registry.
 */
public class DocumentGenerator {
    private final DocumentFactory factory;
    private final DocumentRegistry registry;

    /**
     * Creates a generator using a default factory and the shared registry.
     */
    public DocumentGenerator() {
        this(new DocumentFactory());
    }

    /**
     * Creates a generator with the supplied factory and shared registry.
     *
     * @param factory factory used to create documents
     */
    public DocumentGenerator(DocumentFactory factory) {
        if (factory == null) {
            throw new IllegalArgumentException("Factory cannot be null");
        }
        this.factory = factory;
        this.registry = DocumentRegistry.getInstance();
    }

    /**
     * Generates a document and increments the shared count after success.
     *
     * @param type document type name
     * @return document-generation message
     */
    public String generate(String type) {
        Document document = factory.createDocument(type);
        String result = document.generate();
        registry.recordDocument();
        return result;
    }

    /**
     * Returns the application-wide document count.
     *
     * @return shared document count
     */
    public int getDocumentCount() {
        return registry.getDocumentCount();
    }
}
