// WildcardImportDemo.java
import mypackage.*; // import all classes in mypackage

public class WildcardImportDemo {
    public static void main(String[] args) {
        MyClass obj = new MyClass(); // can directly use any class in mypackage
        obj.display();
    }
}
