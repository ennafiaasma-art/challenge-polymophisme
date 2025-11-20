public class Chien extends Animal {
    public Chien() {


    }

    @Override
    public String toString() {
        return "Chien{" +

                ", getChien=" + getChien +
                '}';
    }

    @Override
    public void faireSon() {
        System.out.println("bark");
    }
}