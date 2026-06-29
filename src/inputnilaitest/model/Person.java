package inputnilaitest.model;

public class Person {
    protected String idCard;
    protected String name;

    public Person(String idCard, String name) {
        this.idCard = idCard;
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
}
