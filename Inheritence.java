
public class Inheritence {
    public static void main(String[] args) {

        Grandkid gg = new Grandkid();
        gg.greet();
        gg.wish();
        gg.namaste();

        child c = new child();
        c.greet();
        c.wish();

    }
}

// single and mulitlevel inheritance

class parent {
    public void greet() {
        System.out.println("hello");
    }

}

class child extends parent {
    public void wish() {
        System.out.println("welcome");

    }
}

class Grandkid extends child {
    public void namaste() {
        System.out.println("namaste");
    }

}

// hierarchical

class parent1 {
    public void greet() {
        System.out.println("hello");
    }

}

class child1 extends parent1 {
    public void wish() {
        System.out.println("welcome");

    }
}

class Grandkid1 extends parent1 {
    public void namaste() {
        System.out.println("namaste");
    }

}

// multiple inheritance

class parent2 {
    public void greet() {
        System.out.println("hello");
    }

}

class child2 {
    public void wish() {
        System.out.println("welcome");

    }
}

// class Grandkid2 extends parent12,child2{
// public void namaste(){
// System.out.println("namaste");
// }

// }
