package entities;

public class Person {
  private String name;
  private int age;

  public Person(String name, int age) {
    this.name = name;
    this.age = age;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("[entities.Person:\n");
    sb.append("  Name: " + name + "\n");
    sb.append("  Age:  " + age + "]");
    return sb.toString();
  }
}
