Question 2 — Design Explanation and Requirements Evolution

Part C — Design Explanation and Justification

A. Pattern Identification

The document-creation portion uses a factory-based creation pattern (Simple Factory). DocumentFactory is responsible for creating the appropriate Document implementation. The Document interface defines the common generate() operation, and PDFDocument, WordDocument, and TextDocument provide their own implementations.

DocumentGenerator does not create concrete document classes directly. It asks DocumentFactory.createDocument(String type) for a Document and then calls generate() on that abstraction. The factory uses a map of document-type names to creator suppliers, keeping type selection and object creation out of DocumentGenerator.

The registry uses the Singleton Pattern. DocumentRegistry has a private constructor and one static instance. Its public getInstance() method returns that same instance each time. Other classes cannot call the private constructor to create another registry through the public API.

B. Design Justification

In the original design, DocumentGenerator.generate(String type) contained conditional logic for PDF, Word, and Text. It also created its own DocumentRegistry, so separate generators maintained separate counts.

The refactored design separates document creation from document use. DocumentFactory creates a concrete document, while DocumentGenerator works with the Document interface. The concrete classes provide the required messages: Generating PDF document, Generating Word document, and Generating Text document. The map in DocumentFactory allows another type to be registered with a supplier without adding another type-selection branch to DocumentGenerator.

The Singleton registry fixes the counting problem. Every DocumentGenerator obtains its registry through DocumentRegistry.getInstance(), so all generators refer to the same object. The generator calls recordDocument() only after the document has been created and its generate() method has returned successfully. Therefore, an unsupported type or generation failure does not increment the count. The synchronized registry methods also protect count access and updates when multiple threads use the registry.

C. How the Patterns Work Together





DocumentGenerator asks DocumentFactory to create a document for the requested type.



The factory returns an object that implements Document.



DocumentGenerator calls that object's generate() method without needing to know its concrete class.



After successful generation, DocumentGenerator calls recordDocument() on its shared registry.



Every other DocumentGenerator uses the same Singleton registry, so all generators report the application-wide count.

The factory controls which document object is created. The Singleton controls the shared registry instance. These patterns address separate responsibilities and work together through DocumentGenerator.

Part D — Requirements Evolution: HTML and CSV

I would add HTMLDocument and CSVDocument, both implementing Document and providing their own generate() messages. The Document interface and the existing PDF, Word, and Text classes would not need to change.

The current DocumentFactory already provides registerDocumentType(String type, Supplier<Document> creator). I would register the new types with suppliers such as HTMLDocument::new and CSVDocument::new. With the current setup, these registrations can be added to the factory constructor alongside the existing registrations. The createDocument method can continue looking up the requested type in the map, without another conditional branch.

DocumentGenerator does not need to change because it already asks the factory for a Document and uses the interface. DocumentRegistry also does not need to change. All generators will continue using DocumentRegistry.getInstance(), so HTML and CSV generations will increment the same application-wide count.