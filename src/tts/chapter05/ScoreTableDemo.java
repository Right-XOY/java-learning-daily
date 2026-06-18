package tts.chapter05;

public class ScoreTableDemo {
    void main() {
        ScoreTable scoreTable = new ScoreTable();
        scoreTable.readInput();
        scoreTable.writeOutput();

        // 调用插入排序
        scoreTable.insertionSort();

        // 第二次输出
        IO.println("排序后成绩单：");
        scoreTable.writeOutput();

        IO.println("班级平均分：" + scoreTable.getAverage());
        IO.println("班级成绩方差：" + scoreTable.getVariance());
        IO.println("班级成绩偏度：" + scoreTable.getSkewness());

        // 判断是否从小到大排序
        if(scoreTable.isAscendingSorted()){
            IO.println("成绩单已按成绩升序排列！");
        } else {
            IO.println("成绩单未按成绩升序排列！");
        }
    }
}