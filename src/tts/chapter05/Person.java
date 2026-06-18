package tts.chapter05;

public class Person {
    private String name;
    private int age;

    /**
     * 输出个人信息（姓名和年龄）
     */
    public void writeOutput() {
        IO.println("姓名：" + name + "\n" + "年龄：" + age);
    }

    /**
     * 获取年龄
     * @return 年龄
     */
    public int getAge() {
        return age;
    }

    /**
     * 获取姓名
     * @return 姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置人的姓名和年龄
     * @param newAge 新的年龄
     * @param newName 新的姓名
     */
    public void setPerson(int newAge, String newName) {
        age = newAge;
        name = newName;
    }

    /**
     * 判断是否为成年人（年龄大于18）
     * @return 成年人返回true，否则false
     */
    public boolean isAdult() {
        if (age > 18) {
            return true;
        } else {
            return false;
        }
    }
}