package org.howard.edu.lsp.finalexam.question2;

/**
 * Represents a Text document.
 */
public class TextDocument implements Document {
    /**
     * Returns the generation message for this document type.
     *
     * @return generation message
     */
    @Override
    public String generate() {
        return "Generating Text document";
    }
}
