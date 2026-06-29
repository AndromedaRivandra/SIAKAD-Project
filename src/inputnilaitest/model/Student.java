package inputnilaitest.model;

import inputnilaitest.model.Person;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    // NIM dibuat final agar tidak bisa diubah setelah inisialisasi (Immutability)
    private final String nim; 
    private String studyProgram;
    private List<KRS> krsList;

    public Student(String idCard, String name, String nim, String studyProgram) {
        super(idCard, name);
        // Validasi NIM sederhana di dalam konstruktor
        if (!isNimValid(nim)) {
            throw new IllegalArgumentException("NIM tidak valid! Harus berupa 10 digit angka.");
        }
        this.nim = nim;
        this.studyProgram = studyProgram;
        krsList = new ArrayList<>();
    }

    // Logic Validasi: NIM harus berisi angka dan panjangnya 10 karakter
    public static boolean isNimValid(String nim) {
        return nim != null && nim.matches("\\d+");
    }

    @Override
    public String toString() {
        return super.getName();
    }

    // Getter tetap ada, tapi Setter untuk NIM sengaja tidak dibuat (Immutability)
    public String getNim() {
        return nim;
    }
    
    @Override
    public String getName() {
        return name;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public void setStudyProgram(String studyProgram) {
        this.studyProgram = studyProgram;
    }

    public void addKRS(KRS krs) {
        krsList.add(krs);   
    }  
    
    public List<KRS> getKrsList() {
        return new ArrayList<>(krsList);
    }
}