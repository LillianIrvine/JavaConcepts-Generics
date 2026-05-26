
public class BoundedGenerics <T extends Animal & Containment>{
    public void printInfo(T animal){
        animal.speak();
    }
}
