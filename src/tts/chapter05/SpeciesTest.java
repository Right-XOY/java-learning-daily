package tts.chapter05;

public class SpeciesTest {
    void main() {

        /**
         * 测试setSpecies方法
         */
        Species testSpecies = new Species();
        testSpecies.setSpecies("Zerg", 100, 50);
        boolean isSameName = testSpecies.getName().equals("Zerg");
        boolean isSamePopulation = testSpecies.getPopulation() == 100;
        boolean isSameGrowthRate = testSpecies.getGrowthRate() >= 49.99 && testSpecies.getGrowthRate() <= 50.01;
        if (isSameName && isSamePopulation && isSameGrowthRate) {
            IO.println("通过：setSpecies测试。");
        } else {
            IO.println("失败：setSpecies测试。");
        }

        /**
         * 测试predictPopulation方法
         * 测试用例1：增长50%，1年后应为150
         * 测试用例2：增长率0，数量保持不变
         * 测试用例3：初始数量为0，永远为0
         */
        Species p1 = new Species();
        p1.setSpecies("A", 100, 50);
        boolean t1 = p1.predictPopulation(1) == 150;

        Species p2 = new Species();
        p2.setSpecies("B", 100, 0);
        boolean t2 = p2.predictPopulation(5) == 100;

        Species p3 = new Species();
        p3.setSpecies("C", 0, 10);
        boolean t3 = p3.predictPopulation(3) == 0;

        if (t1 && t2 && t3) {
            System.out.println("通过：predictPopulation测试。");
        } else {
            System.out.println("失败：predictPopulation测试。");
        }

        /**
         * 测试getExtinctionYears方法
         * 测试用例1：增长率为正，不会灭绝，返回-1
         * 测试用例2：增长率为负，会灭绝，返回正数
         * 测试用例3：初始数量为0，已灭绝，返回0
         */
        Species sp1 = new Species();
        sp1.setSpecies("A", 100, 5);
        boolean test1 = sp1.getExtinctionYears() == -1;
        Species sp2 = new Species();
        sp2.setSpecies("B", 100, -50);
        boolean test2 = sp2.getExtinctionYears() > 0;
        Species sp3 = new Species();
        sp3.setSpecies("C", 0, -10);
        boolean test3 = sp3.getExtinctionYears() == 0;

        if (test1 && test2 && test3) {
            IO.println("通过：getExtinctionYears测试。");
        } else {
            IO.println("失败：getExtinctionYears测试。");
        }

        /**
         * 测试equals方法，判断两个种群名称是否相同
         * 测试用例：两个种群名称都是Zerg，预期返回true
         */
        Species sp4 = new Species();
        Species sp5 = new Species();
        sp4.setSpecies("Zerg", 100, 10);
        sp5.setSpecies("Zerg", 200, -5);
        boolean testEquals = sp4.equals(sp5);

        if (testEquals) {
            IO.println("通过：equals测试。");
        } else {
            IO.println("失败：equals测试。");
        }
    }
}