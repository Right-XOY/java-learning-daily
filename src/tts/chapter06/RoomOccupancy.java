package tts.chapter06;

public class RoomOccupancy {
    private int numberInRoom;

    /**
     * 静态字段，表示房间总人数
     */
    public static int totalNumber = 0;

    /**
     * 缺省构造器
     */
    public RoomOccupancy() {
        this.numberInRoom = 0;
    }

    /**
     * 带有一个形参的构造器
     * @param initialNumber
     */
    public RoomOccupancy(int initialNumber) {
        if (initialNumber >= 0) {
            this.numberInRoom = initialNumber;
            totalNumber += initialNumber;
        } else {
            IO.println("人数不能为负数");
        }
    }

    /**
     * 房间递增一个人
     */
    public void addOneToRoom() {
        this.numberInRoom ++;
        totalNumber++;
    }

    /**
     * 房间移除一个人
     */
    public void removeOneFromRoom() {
        if (numberInRoom > 0) {
            this.numberInRoom--;
            totalNumber--;
        }
    }

    /**
     * 访问器，返回当前房间内的总人数
     * @return 当前房间人数
     */
    public int getNumber() {
        return numberInRoom;
    }

    /**
     * 访问器，返回所有房间内的总人数
     * @return 总人数
     */
    public static int getTotal() {
        return totalNumber;
    }
}