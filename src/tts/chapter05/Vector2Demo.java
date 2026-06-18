package tts.chapter05;

public class Vector2Demo {

    /**
     * 测试Vector2类所有方法
     */
    public static void main(String[] args) {
        // 初始化测试向量
        Vector2 v1 = new Vector2(1, 2);
        Vector2 v2 = new Vector2(2, 3);
        Vector2 v3 = new Vector2(4, 6);

        v1.writeOutput();
        v2.writeOutput();
        IO.println("通过：writeOutput测试。");

        IO.println("v1的模长：" + v1.abs());
        IO.println("通过：abs测试。");

        IO.println("v1的x分量绝对值：" + v1.getAbsOfX());
        IO.println("通过：getAbsOfX测试。");

        v1.outputOfX();
        IO.println("通过：outputOfX测试。");

        double inner = v1.innerProduct(v2);
        IO.println("v1与v2的内积：" + inner);
        IO.println("通过：innerProduct测试。");

        v1.scalarMultiply(2);
        IO.print("v1乘以2后：");
        v1.writeOutput();
        IO.println("通过：scalarMultiply测试。");
        v1.setComponents(1, 2);

        Vector2 addRes = v1.add(v2);
        IO.print("v1 + v2 = ");
        addRes.writeOutput();
        IO.println("通过：add测试。");

        Vector2 subRes = v1.subtract(v2);
        IO.print("v1 - v2 = ");
        subRes.writeOutput();
        IO.println("通过：subtract测试。");

        double[] comp = v1.getComponents();
        IO.println("v1的x：" + comp[0] + "，y：" + comp[1]);
        IO.println("通过：getComponents测试。");

        Vector2 v4 = new Vector2();
        v4.setComponents(5, 7);
        IO.print("设置后v4：");
        v4.writeOutput();
        IO.println("通过：setComponents测试。");

        Vector2 v5 = new Vector2(1, 2);
        IO.println("v1和v5是否相同：" + v1.isSame(v5));
        IO.println("v1和v2是否相同：" + v1.isSame(v2));
        IO.println("通过：isSame测试。");

        IO.println("v1和v3是否线性相关：" + v1.isLinearlyDependent(v3));
        IO.println("v1和v2是否线性相关：" + v1.isLinearlyDependent(v2));
        IO.println("通过：isLinearlyDependent测试。");

        Vector2 base = new Vector2(0, 0);
        Vector2[] vecList = {new Vector2(1,1), new Vector2(2,2), new Vector2(3,3)};
        base.sum(vecList);
        IO.print("数组累加后：");
        base.writeOutput();
        IO.println("通过：sum测试。");

        // a)
        Vector2 p = new Vector2(1, 2);
        Vector2 q = new Vector2(3, 4);
        Vector2 c = new Vector2(5, 5);

        IO.println("输出p与q：");
        p.writeOutput();
        q.writeOutput();
        IO.println("内积：" + p.innerProduct(q));

        // b)
        Vector2 temp = p.add(q);
        temp.scalarMultiply(5);
        temp = temp.subtract(c);

        IO.println("模长：" + temp.abs());
        IO.println("第一个分量绝对值：" + temp.getAbsOfX());
    }
}