package org.howard.edu.lsp.finalexam.question2;

/**
 * Singleton registry that tracks the application-wide document count.
 */
public final class DocumentRegistry {
    private static final DocumentRegistry INSTANCE = new DocumentRegistry();
    private int documentCount;

    /**
     * Private constructor prevents additional registry instances.
     */
    private DocumentRegistry() {
        documentCount = 0;
    }

    /**
     * Returns the single registry instance.
     *
     * @return application-wide registry
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Records one successfully generated document.
     */
    public synchronized void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the number of successfully generated documents.
     *
     * @return application-wide document count
     */
    public synchronized int getDocumentCount() {
        return documentCount;
    }
}
