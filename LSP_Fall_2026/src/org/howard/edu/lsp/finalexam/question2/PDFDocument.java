package org.howard.edu.lsp.finalexam.question2;

/**
 * Represents a PDF document.
 */
public class PDFDocument implements Document {
    /**
     * Returns the generation message for this document type.
     *
     * @return generation message
     */
    @Override
    public String generate() {
        return "Generating PDF document";
    }
}
