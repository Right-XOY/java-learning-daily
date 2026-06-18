package tts.chapter05;

public class Species {
    /**
     * 种群名
     * @return 种群名
     */
    private String name;

    public String getName() {
        return name;
    }

    /**
     * 种群数量
     * @return 种群数量
     */
    private int population;

    public int getPopulation() {
        return population;
    }

    /**
     * 年增长率%
     * @return 年增长率%
     */
    private double growthRate;

    public double getGrowthRate() {
        return growthRate;
    }

    /**
     * 修改物种信息
     * @param newName 新的物种名称
     * @param newPopulation 新的种群数量
     * @param newGrowthRate 新的增长率
     */
    //更改器
    public void setSpecies(String newName, int newPopulation, double newGrowthRate) {
        if (newName == null || newName.isEmpty()) {
            name = "未命名";
        } else {
            name = newName;
        }
        if (newPopulation < 0) {
            throw new RuntimeException("错误：种群数量不能是负数");
        } else {
            population = newPopulation;
        }
        growthRate = newGrowthRate;
    }

    // 主要行为

    /**
     * 预测指定年后当前种群的数量
     * @param years 指定多少年（years非负）
     * @return 经过years后该种群的数量
     */
    public int predictPopulation(int years) {
        int result = 0;
        int count = years;
        double amount = population;
        while ((count > 0) && (amount > 0)) {
            amount = amount * (1 + growthRate / 100);
            count --;
        }
        if (amount > 0) {
            result = (int) amount;
        }

        return result;
    }

    /**
     * 判断当前种群是否灭绝
     * @return true 表示当前种群已灭绝
     */
    public boolean isExtinct() {
        return population == 0;
    }

    /**
     * 比较两个种群数量的大小
     * @param otherSpecies 待比较的另一个种群
     * @return true 表示当前种群数量大于otherSpecies的种群数量
     */
    public boolean isPopulationLargerThan(Species otherSpecies) {
        return population > otherSpecies.population;
    }

    // 其他便利方法

    /**
     * 从键盘读取种群信息
     */
    public void readInput() {
        name = IO.readln("请输入种群数名：");
        String populationStr = IO.readln("请输入种群数量：");
        population = Integer.parseInt(populationStr);
        while(population < 0) {
            IO.println("种群数量不能为负。");
            populationStr = IO.readln("请重新输入种群数量：");
            population = Integer.parseInt(populationStr);
        }
        String rateStr = IO.readln("请输入种群年增长率%：");
        growthRate = Double.parseDouble(rateStr);
    }

    /**
     * 如果种群增长率小于0，返回种群灭绝所需的年数
     * 如果增长率 >=0，返回-1（种群不会灭绝）
     * @return 灭绝年数 或 -1
     */
    public int getExtinctionYears() {
        int year = -1;
        if (growthRate >= 0) {
            return year;
        }
        if (population <= 0) {
            return 0;
        }
        double currentPopulation = population;
        while (currentPopulation >= 1) {
            currentPopulation = currentPopulation * (1 + growthRate / 100);
            year++;
        }
        return year;
    }

    /**
     * 判断两个物种名称是否相同
     * @param other 另一个物种对象
     * @return 名称相同返回true，否则false
     */
    public boolean equals(Species other) {
        if (other == null) {
            return false;
        }
        return this.name.equals(other.name);
    }

    public void writeOutput() {
        IO.println("种群名：" + name);
        IO.println("种群数量：" + population);
        IO.println("种群年增长率：" +  growthRate + "%");
    }
}