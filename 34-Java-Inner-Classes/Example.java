// Example 1: Regular Inner Class
class OuterClass {
    int x = 10; // Outer class attribute

    class InnerClass {
        int y = 5; // Inner class attribute
    }
}

class Main1 {
    public static void main(String[] args) {
        OuterClass myOuter = new OuterClass(); // Create outer class object
        OuterClass.InnerClass myInner = myOuter.new InnerClass(); // Create inner class object
        System.out.println(myInner.y + myOuter.x); // Outputs 15 (5 + 10)
    }
}


// Example 2: Private Inner Class
class OuterClassPrivate {
    int x = 10;

    private class InnerClass {
        int y = 5;
    }

    public void accessInner() {
        InnerClass inner = new InnerClass();
        System.out.println(inner.y + x); // Can access private inner class from outer class
    }
}

class Main2 {
    public static void main(String[] args) {
        OuterClassPrivate outer = new OuterClassPrivate();
        outer.accessInner(); // Outputs 15
        // Outside access like "OuterClassPrivate.InnerClass myInner = ..." would fail
    }
}


// Example 3: Static Inner Class
class OuterClassStatic {
    int x = 10;

    static class InnerClass {
        int y = 5;
    }
}

class Main3 {
    public static void main(String[] args) {
        OuterClassStatic.InnerClass inner = new OuterClassStatic.InnerClass(); // No outer object needed
        System.out.println(inner.y); // Outputs 5
    }
}


// Example 4: Inner Class accessing Outer Class members
class OuterClassAccess {
    int x = 10;

    class InnerClass {
        public int getOuterX() {
            return x; // Can access outer class attribute
        }
    }
}

class Main4 {
    public static void main(String[] args) {
        OuterClassAccess outer = new OuterClassAccess();
        OuterClassAccess.InnerClass inner = outer.new InnerClass();
        System.out.println(inner.getOuterX()); // Outputs 10
    }
}

/*
Summary:
- Regular Inner Class: Requires outer class object to create.
- Private Inner Class: Encapsulates inner class, only accessible from outer class.
- Static Inner Class: Can be instantiated without an outer object; cannot access non-static outer members.
- Inner classes can access outer class members, making them useful for logically grouped functionality.
*/