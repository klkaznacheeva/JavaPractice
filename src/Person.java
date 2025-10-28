import java.util.List;

public class Person {

    @JsonField(name = "first_name")
    private String firstName;

    @JsonField(name = "age")
    private int age;

    @JsonField(name = "is_student")
    private boolean student;

    @JsonField(name = "tags")
    private List<String> tags;

    private String internalNote;

    public Person(String firstName, int age, boolean student, List<String> tags, String internalNote) {
        this.firstName = firstName;
        this.age = age;
        this.student = student;
        this.tags = tags;
        this.internalNote = internalNote;
    }
}
