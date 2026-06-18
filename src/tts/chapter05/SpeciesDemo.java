package tts.chapter05;

public class SpeciesDemo {
    void main() {
//        Species species = new Species();
//        species.readInput();
//        species.writeOutput();

        Species s1 = new Species(), s2 = new Species();
        s1.readInput();
        s2.readInput();
        String nameOfLager = s1.getName();
        if (s2.isPopulationLargerThan(s1)) {
            nameOfLager = s2.getName();
        }
        IO.println(nameOfLager + "具有更多的种群数量。");
    }
}