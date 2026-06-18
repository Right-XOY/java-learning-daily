package tts.chapter05;

public class Score {
    private String name;
    private int score;

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            name = "匿名";
        } else {
            name = newName;
        }
    }

    public void setScore(int newScore) {
        if  (newScore < 0 || newScore > 100) {
            throw new RuntimeException("错误：成绩应该在[0,100]内");
        } else {
            score = newScore;
        }
    }

    public void writeOutput() {
       IO.println("姓名：" + name + "\n" + "成绩：" + score);
    }
}
