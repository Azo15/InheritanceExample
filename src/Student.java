// Student sınıfı: Person sınıfından miras alan alt sınıf (subclass)
// Kalıtım sayesinde Person’daki name ve age alanlarını tekrar yazmadan kullanabilir.

public class Student extends Person {

    // Student’a özel ek özellik
    private String grade;

    // Boş yapıcı
    public Student() {
        super(); // Person() çağırır
    }

    // Sadece grade alanını alan yapıcı
    public Student(String grade) {
        super(); // Üst sınıfın boş yapıcısını çağırır
        this.grade = grade;
    }

    // Tüm alanları alan yapıcı
    public Student(String name, int age, String grade) {
        super(age, name); // Üst sınıfın parametreli yapıcısını çağırır
        this.grade = grade;
    }

    // Getter ve Setter
    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    // Öğrenci bilgilerini döndürür
    public String getData() {
        return "Ad: " + name + ", Yaş: " + age + ", Bölüm: " + grade;
    }
}
