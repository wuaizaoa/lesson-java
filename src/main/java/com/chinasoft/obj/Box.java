package com.chinasoft.obj;

import com.chinasoft.enumdef.Direction;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Box {
    private int x;
    private int y;
    private Object[][] map;
    private int contains = 2;
    MapData data;

    public Box(int x, int y, Object[][] map, MapData data) {
        this.x = x;
        this.y = y;
        this.map = map;
        this.data = data;
    }

    public Box(int x, int y, int type, MapData data) {
        this.x = x;
        this.y = y;
        this.contains = type;
        this.data = data;
    }

    public boolean match(int x, int y) {
        if (this.x == x && this.y == y) {
            return true;
        } else {
            return false;
        }

    }



    /**
     * 根据指定方向移动盒子
     * 此方法更新盒子的位置和状态，根据移动方向改变其坐标，并检查位置是否合法
     *
     * @param d 移动方向，可以是上、下、左、右
     */
    public void move(Direction d) {
        // 根据传入的方向参数，执行相应的移动逻辑
        switch (d) {
            case Right:
                // 将当前位置的状态保存到地图中，获取右侧位置的状态到contains，并向右移动
                map[y][x] = contains;
                if (map[y][x + 1] instanceof Integer) {
                    contains = (Integer) map[y][x + 1];
                }
                x++;
                break;
            case Left:
                map[y][x] = contains;
                if (map[y][x - 1] instanceof Integer) {
                    contains = (Integer) map[y][x - 1];
                }
                x--;
                break;
            case Down:
                map[y][x] = contains;
                if (map[y + 1][x] instanceof Integer) {
                    contains = (Integer) map[y + 1][x];
                }
                y++;
                break;
            case Up:
                map[y][x] = contains;
                if (map[y - 1][x] instanceof Integer) {
                    contains = (Integer) map[y - 1][x];
                }
                y--;
                break;
            default:
                // 当传入的方向参数无法识别时，输出错误信息
                System.out.println("unkown move in box");
                break;
        }
        // 移动后，根据新位置是否合法，更新地图状态
        if (isOk()) {
//            Box box9 = new Box(x, y, 4, data);
//            box9.setMap(this.map);
            this.contains=4;
            map[y][x] = this;
        } else {
//            Box box3 = new Box(x, y, 2, data);
//            box3.setMap(this.map);
            this.contains=2;
            map[y][x] = this;
        }
    }

    /**
     * 判断箱子是否包含金子
     * <p>
     * 此方法用于检查箱子中是否含有金子通过比较箱子中的物品代码来判断
     * 如果箱子中包含金子（物品代码为4），则方法返回true，表示箱子状态为"ok"
     * 否则，返回false
     *
     * @return boolean 如果箱子中包含金子，则返回true；否则返回false
     */
    public boolean isOk() {
        // 如果箱子里面 有金子， 返回  ok
        if (contains == 4) {
            return true;
        }
        return false;
    }

    public Object getNextCode(Direction dr) {
        int xx = x;
        // 初始化yy为当前对象的y坐标
        int yy = y;
        // 根据指定方向更新xx或yy的值
        switch (dr) {
            case Right:
                // 向右移动时，x坐标增加
                xx++;
                break;
            case Left:
                // 向左移动时，x坐标减少
                xx--;
                break;
            case Down:
                // 向下移动时，y坐标增加
                yy++;
                break;
            case Up:
                // 向上移动时，y坐标减少
                yy--;
                break;
        }
        // 调用data的getNextCode方法，传入当前对象和方向，返回计算得到的下一个代码值
        return data.getNextCode(this, dr);
    }

    public Box getNextBox(Direction dr) {
        int xx = x;
        int yy = y;
        switch (dr) {
            case Right:
                xx++;
                break;
            case Left:
                xx--;
                break;
            case Down:
                yy++;
                break;
            case Up:
                yy--;
                break;
        }
        System.out.println(" getNextBox 的" + data);
        return data.findBox(xx, yy);
    }


}
