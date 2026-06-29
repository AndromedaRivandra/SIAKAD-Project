package inputnilaitest.model;

import inputnilaitest.model.Person;

public class Lecturer extends Person {
    private String nidn;

    public Lecturer(String idCard, String name, String nidn) {
        super(idCard, name);
        this.nidn = nidn;
    }
    
    public String getNidn() {
        return nidn;
    }
    
    @Override
    public String toString() {
        return super.getName();
    }
}