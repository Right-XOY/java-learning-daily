package tts.chapter05;

public class PersonDemo {
    void main() {
        Person p = new Person();
        p.setPerson(19, "tts");
        p.writeOutput();

        if (p.isAdult()) {
            IO.println("是成年人！");
        } else {
            IO.println("是未成年人！");
        }
    }
}