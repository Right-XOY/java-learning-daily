package tts.chapter06;

public class RoomOccupancyTest {
    void main() {

        /**
         * 测试1：传入负值
         */
        IO.println("测试1：");
        RoomOccupancy a = new RoomOccupancy(-2);
        IO.println(a.getNumber());

        /**
         * 测试2：创建三个RoomOccupancy类对象
         */
        IO.println("测试2：");
        RoomOccupancy a1 = new RoomOccupancy();
        RoomOccupancy a2 = new RoomOccupancy(2);
        RoomOccupancy a3 = new RoomOccupancy(10);
        IO.println("所有房间总人数：" + RoomOccupancy.getTotal());

        /**
         * 测试3：对于形参为10的对象连加两次人数，输出房间人数和总人数
         */
        IO.println("测试3：");
        for (int i = 2; i >= 1; i--) {
            a3.addOneToRoom();
        }
        IO.println("该房间人数：" + a3.getNumber());
        IO.println("所有房间总人数：" + RoomOccupancy.getTotal());

        /**
         * 测试4：对于形参为2的对象连减两次人数
         */
        IO.println("测试4：");
        for (int i = 2; i >= 1; i--) {
            a2.removeOneFromRoom();
        }
        IO.println("该房间人数：" + a2.getNumber());
        IO.println("所有房间总人数：" + RoomOccupancy.getTotal());

        /**
         * 测试5：对于形参为2的对象再减一次人数
         */
        IO.println("测试5：");
        a2.removeOneFromRoom();
        IO.println("该房间人数：" + a2.getNumber());
    }
}
