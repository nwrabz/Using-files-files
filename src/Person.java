public class Person {
    String name;
    int age;
    String sex;
    public  Person(String name, int age, String sex){
      this.age = age;
      this.name = name;
      this.sex = sex;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", age: " + age + ", sex: " + sex;
    }
}
