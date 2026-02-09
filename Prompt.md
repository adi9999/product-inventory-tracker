# AI Collaboration Challenge - Bulk Operations Feature

## Feature Request
Add a product update feature that allows users to perform basic update actions (price updates, category changes, deletion) with appropriate confirmation responses and error handling.

## 1. AI Tool Selection

**Which AI tool would you choose and why?**

I would choose an IDE-integrated AI assistant rather than a standalone chat tool, because it can work directly with the real project context and existing code. Since I primarily use 
IntelliJ IDEA for Java and Spring Boot development, GitHub Copilot would be my first choice. It provides strong contextual code completion, understands Spring annotations and JPA patterns 
well, and helps speed up development while staying consistent with the current codebase. If a paid subscription is not available, I would use a free IntelliJ plugin such as Qodo Gen, which
still offers inline suggestions and allows me to collaborate with AI directly inside the IDE without breaking focus or workflow.

## 2. Comprehensive Prompt

**Write your complete prompt including context about the codebase architecture and any constraints:**

You are acting as a senior Java Spring Boot developer assisting on an existing project called Product Inventory Tracker.
Please carefully review the existing codebase before suggesting any changes. The project follows a simple Spring MVC-style architecture with the following structure:

src/main/java/
• ProductInventoryTrackerApplication – application entry point
• model/Product – JPA @Entity with no-args and all-args constructors
• dto/ProductDTO – contains id, name, price, category, available
• repository/ProductRepository – extends JpaRepository<Product, Long> and includes a native query method for category
• service/ProductService – concrete class containing business logic and manual entity ↔ DTO conversion

src/test/java/
• ProductInventoryTrackerApplicationTests

Key details:
• The service layer returns ProductDTO objects
• There is no controller layer yet
• No validation or global exception handling is currently implemented
• Mapping is done manually in the service (no MapStruct or ModelMapper)
• The database is H2 (in-memory) using Spring Data JPA

Feature Request:
Design a bulk operations feature that allows applying update or delete actions to multiple products in a single operation.

The feature should support:
• Bulk price updates
• Bulk category changes
• Bulk deletion of products

Each operation must:
• Provide clear confirmation responses (e.g., counts of updated/deleted/failed records)
• Include proper error handling for missing IDs, invalid values, or partial failures

Constraints:
• Do not introduce new dependencies unless absolutely required
• Preserve the existing structure and naming conventions
• Code should be clean, maintainable, scalable, and should not include hard‑coding.
• Add new classes only if they logically belong in the current architecture
• Be careful with category handling — the code currently mixes service-side filtering and a native query
• Do NOT implement any code yet — only propose how the feature should be designed and integrated

Your response should focus on:
• Where the bulk operations should live in the current architecture
• What methods and responsibilities belong in the service layer
• How confirmation and error handling should be structured
• How to handle batching and long-running tasks (e.g. background processing if needed)
• How the feature fits cleanly into the current design

## 3. Collaboration Approach

**How would you iterate and collaborate with the AI tool to implement this feature?**

I would treat the AI tool as a development partner rather than just a code generator. The collaboration would be iterative and based on continuous review and refinement.
First, I would provide the AI with the relevant project context and ask it to analyze the existing ProductService, ProductRepository, DTOs, and entities to understand 
current patterns and constraints. I would verify its understanding and correct any wrong assumptions before moving forward.

Next, I would ask the AI to propose a high-level design for the bulk operations feature — including which service methods are needed, what inputs they should accept, and
what kind of confirmation/result objects should be returned. At this stage, the focus would be on structure and responsibilities, not implementation details.

Then, I would iterate in small steps:
• Ask the AI to design one operation at a time (e.g. bulk price update first).
• Review each proposal for correctness, performance, and alignment with the existing coding style.
• Refine method signatures, error handling strategies, and DTO usage based on feedback and experience.

After each iteration, I would manually review the suggestions for:
• Consistency with the current architecture
• Clean code principles and best practices
• Proper use of Java Streams, Optionals, and Spring Data JPA patterns

I would also ensure the AI considers edge cases (e.g. missing IDs, empty or invalid input, partial failures) and that confirmation responses clearly communicate what happened during each bulk operation.
Finally, I would ask the AI to summarize the final design and flow of each bulk operation So I can implement it confidently and correctly within the existing project structure.
Throughout the process, the AI acts as a thinking partner. I remain responsible for all architectural decisions, validation, and final code quality.
