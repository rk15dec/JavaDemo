package org.example.designpattern.immutable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 Immutable class representing an Employee
 Key features of immutability:
 1. Final class: Prevents subclassing which could alter behavior.
 2. Private final fields: Ensures fields cannot be modified after construction.
 3. No setters: Prevents modification of fields after object creation.
 4. Defensive copying: For mutable fields (like List), we create a copy in the constructor and return an unmodifiable view in the getter.
 This design ensures that once an Employee object is created, its state cannot be changed, making it thread-safe and easier to reason about.
 Example usage:
     Employee emp = new Employee(1, "Alice", Arrays.asList("Java", "Python"));
     System.out.println(emp.getName()); // Alice
     emp.getSkills().add("C++"); // This will throw an UnsupportedOperationException
     emp.getSkills().set(0, "JavaScript"); // This will also throw an UnsupportedOperationException
     emp.getSkills().remove(0); // This will also throw an UnsupportedOperationException
     emp.getSkills().clear(); // This will also throw an UnsupportedOperationException
     emp.getSkills().addAll(Arrays.asList("C#", "Go")); // This will also throw an UnsupportedOperationException
 We can access the skills list, but we cannot modify it, ensuring the immutability of the Employee object.
 Note: If the skills list is large, the defensive copying in the constructor can be expensive. In such cases, consider using an immutable collection or a different design approach.
*/


public final class Employee {
    private final int id;
    private final String name;
    private final List<String> skills;

    public Employee(int id, String name, List<String> skills) {
        this.id = id;
        this.name = name;

        // Defensive copy
        this.skills = new ArrayList<>(skills);
        //this.skills = List.copyOf(skills); -- Even Better (Java 10+ Cleaner Version)

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getSkills() {
        // Return unmodifiable copy
        return Collections.unmodifiableList(skills);
    }
}

