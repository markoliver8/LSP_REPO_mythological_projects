package org.howard.edu.lsp.finalexam.question2;

/**
 * Represents a Word document.
 */
public class WordDocument implements Document {
    /**
     * Returns the generation message for this document type.
     *
     * @return generation message
     */
    @Override
    public String generate() {
        return "Generating Word document";
    }
}
