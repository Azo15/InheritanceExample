// Main sınıfı: Programın çalıştığı yer
// Burada Student nesneleri oluşturulup test edilir.

public class Main {
    public static void main(String[] args) {

        // Boş yapıcı ile nesne oluşturup set metodlarıyla değer atama
        Student s1 = new Student();
        s1.setName("Azo İsmail");
        s1.setAge(21);
        s1.setGrade("İngilizce");

        System.out.println(s1.getData());
        System.out.println("-------------------");

        // Parametreli yapıcı ile doğrudan değer atama
        Student s2 = new Student("Azo", 21, "IT");
        System.out.println(s2.getData());
    }
}
