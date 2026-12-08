Question 2 — Design Explanation and Requirements Evolution

Part C — Design Explanation and Justification

A. Pattern Identification





Identify the document-creation pattern used.



Identify the Singleton pattern.



Explain how DocumentFactory creates document objects.



Explain how DocumentRegistry.getInstance() provides one shared registry.

B. Design Justification





Explain why document creation is separated from document generation.



Explain how polymorphism is used through the Document interface.



Explain how the Singleton prevents multiple registry instances.



Explain why the count is incremented only after successful generation.



Refer to your actual classes and methods.

C. How the Patterns Work Together

Explain how DocumentGenerator, DocumentFactory, the document implementations, and DocumentRegistry collaborate.

Part D — Requirements Evolution: HTML and CSV

Explain:





Which classes would be added for HTML and CSV.



How the new document types would be registered with DocumentFactory.



Whether DocumentGenerator needs to change.



Why DocumentRegistry can remain unchanged and shared.

