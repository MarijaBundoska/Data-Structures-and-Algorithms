import java.util.Scanner;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "<" + name + ", " + age + ">";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;

        Person p = (Person) o;

        return name.equals(p.name) && age == p.age;
    }

    @Override
    public int hashCode() {
        return age * (int) name.charAt(0);
    }
}

class Project {
    int time;
    int rate;

    Project(int time, int rate) {
        this.time = time;
        this.rate = rate;
    }

    int totalSalary() {
        return time * rate;
    }

    @Override
    public String toString() {
        return "<" + time + ", " + rate + ">";
    }
}

public class Solution {
    public static void main(String[] args) {
        CBHT<Person, Project> table = new CBHT<>(10);

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            int age = scanner.nextInt();
            int time = scanner.nextInt();
            int rate = scanner.nextInt();

            Person person = new Person(name, age);
            Project project = new Project(time, rate);

            SLLNode<MapEntry<Person, Project>> node = table.search(person);

            if (node == null) {
                table.insert(person, project);
            } else {
                Project oldProject = node.element.value;

                if (project.totalSalary() > oldProject.totalSalary()) {
                    table.insert(person, project);
                }
            }
        }

      
        System.out.println(table);
    }
}
