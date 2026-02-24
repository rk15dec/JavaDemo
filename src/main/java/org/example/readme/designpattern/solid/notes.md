SOLID Design Principles
=====================================
SOLID is a set of 5 object-oriented design principles that help build maintainable, scalable, and loosely coupled systems.
S - Single-responsibility Principle
O - Open-closed Principle
L - Liskov Substitution Principle
I - Interface Segregation Principle
D - Dependency Inversion Principle


Single-Responsibility Principle
=======================================
A class should have only one reason to change, meaning it should have only one responsibility or job. 
This promotes separation of concerns and makes the code easier to maintain and understand.
Example: Logging and data processing should be handled by separate classes.


Open-closed Principle
=======================================
Software entities (classes, modules, functions, etc.) should be open for extension but closed for modification. 
This means you should be able to add new functionality without changing existing code, which helps prevent bugs and maintain stability.
Example: Using interfaces or abstract classes to allow new implementations without modifying existing code.

Liskov Substitution Principle
=======================================
Objects of a superclass should be replaceable with objects of a subclass without affecting the correctness of the program. 
This means that subclasses should be able to stand in for their parent classes without causing errors or unexpected behavior.
Example: If a class Bird has a method fly(), then a subclass Penguin should not override fly() to throw an exception, 
as penguins cannot fly. Instead, the design should accommodate this behavior appropriately.

class Bird {
    void fly() {
        // flying behavior
    }
}

class Penguin extends Bird {
    @Override
    void fly() {
        throw new UnsupportedOperationException("Penguins cannot fly");
    }
}



Interface Segregation Principle
=======================================
Clients should not be forced to depend on interfaces they do not use. 
This means that it's better to have multiple specific interfaces rather than a single general-purpose interface.
Example: Instead of having a single interface for all types of workers, you could have separate interfaces for different 
types of workers (e.g., IWorker, IManager) to avoid forcing classes to implement methods they don't need.

Dependency Inversion Principle
=======================================
High-level modules should not depend on low-level modules. Both should depend on abstractions (e.g., interfaces). 
Abstractions should not depend on details. Details should depend on abstractions. 
This promotes loose coupling and makes the code more flexible and easier to maintain.
Example: Instead of a high-level class directly instantiating a low-level class, it should depend on an interface, and 
the low-level class should implement that interface. This allows for easier testing and flexibility in changing 
implementations without affecting the high-level code.   