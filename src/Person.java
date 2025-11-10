// Person sınıfı: Temel (base) sınıf
// Bu sınıf diğer sınıflar (örneğin Student) tarafından miras alınabilir.

public class Person {

    // protected: alt sınıflar (örneğin Student) bu değişkenlere erişebilir
    protected String name;
    protected int age;

    // Parametreli yapıcı (constructor)
    // Nesne oluşturulurken isim ve yaş değerleri verilebilir
    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    // Boş yapıcı (constructor)
    // Eğer değerler sonradan set edilecekse bu kullanılır
    public Person() {
    }

    // Getter ve Setter metotları
    // Bu metotlar değişkenlere kontrollü erişim sağlar
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
