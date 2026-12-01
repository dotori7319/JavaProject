package Chapter1_p35;

public class TextBlock {
    public static void main(String[] args) {
        String json = """
        {
            "name": "Java",
                "version": 25
        }
        """;
        System.out.print(json);
        System.out.println("탭\t문자, \"따옴표\"");
    }

}
