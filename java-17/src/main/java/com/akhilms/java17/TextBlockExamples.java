package com.akhilms.java17;

/**
 * Java 17 - Text Blocks (JEP 378, finalised from Java 15)
 * Key feature: Multi-line string literals without escape hell.
 * Perfect for JSON, SQL, HTML, XML in code.
 */
public class TextBlockExamples {

    public static void main(String[] args) {

        // Old way
        String oldJson = "{\n" +
                "    \"name\": \"Akhil\",\n" +
                "    \"role\": \"developer\",\n" +
                "    \"skills\": [\"Java\", \"Spring\", \"Kafka\"]\n" +
                "}";

        // Text block — much cleaner
        String json = """
                {
                    "name": "Akhil",
                    "role": "developer",
                    "skills": ["Java", "Spring", "Kafka"]
                }
                """;

        System.out.println("JSON text block:");
        System.out.println(json);

        // SQL query
        String sql = """
                SELECT u.id, u.name, u.email
                FROM users u
                INNER JOIN orders o ON u.id = o.user_id
                WHERE o.status = 'ACTIVE'
                ORDER BY u.name ASC
                LIMIT 100
                """;
        System.out.println("SQL:");
        System.out.println(sql);

        // HTML
        String html = """
                <html>
                    <body>
                        <h1>Hello, Java 17!</h1>
                        <p>Text blocks make HTML readable.</p>
                    </body>
                </html>
                """;
        System.out.println("HTML:");
        System.out.println(html);

        // String methods added for text blocks
        String indented = "Hello".indent(4);
        System.out.println("Indented: |" + indented.stripTrailing() + "|");

        // formatted() — like String.format but on the instance
        String template = """
                User: %s
                Role: %s
                """.formatted("Akhil", "Developer");
        System.out.println(template);

        // Trailing whitespace and alignment
        // The closing """ position controls indentation stripping
        String noExtraIndent = """
                line 1
                line 2
                line 3
                """;
        System.out.println("Lines: " + noExtraIndent.lines().count());
    }
}
