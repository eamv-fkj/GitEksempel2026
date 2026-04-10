package entities;

public class Studerende {
  private String name;
  private int age;

  public Studerende(String name, int age) {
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
