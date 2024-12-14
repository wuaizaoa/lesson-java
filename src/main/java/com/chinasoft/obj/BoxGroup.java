package com.chinasoft.obj;

import com.chinasoft.enumdef.Direction;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class BoxGroup {
    List<Box> boxes = new ArrayList<>();   // 箱子组里面所有的箱子
    int count;
    Direction direction;
    MapData data;

    public BoxGroup(MapData data) {
        this.data = data;
    }

    // 分析发现有多少箱子可以进行箱子组，对 BoxGroup 里面的成员进行赋值
    public void init(Man man, Direction dr) {
        this.clear();
        this.direction = dr;
        Box box1 = man.getNextBox(dr);
        boxes.add(box1);
        Box b = box1;
        while((b = b.getNextBox(direction)) != null) {
            boxes.add(b);
        }
        /*for (int i = 0; i < 20; i++){
            for (int j = 0; j < 20; j++){
                if (data.getMap()[j][i] instanceof Box) {
                    Box b = (Box) data.getMap()[j][i];
                    boxes.add(b);
                }
            }
        }*/
        count = boxes.size();
        System.out.println(this);
    }

    // 对箱子组对象的成员属性进行清零
    private void clear() {
        this.boxes.clear();
        count = 0;
//        direction = Direction.Down;
    }

    //  移到箱子组
    public void move(Direction dr) {
        for(int i = boxes.size() - 1; i >= 0; i--) {
            Box box = boxes.get(i);
            box.move(dr);
        }
    }

    // 判断箱子组是否可以移动
    public boolean canMove(Direction dr) {
//        int lastIndex = this.boxes.size() - 1;
//        Box last = this.boxes.get(lastIndex);
        Object obj = getNextCode(dr);
        if (obj instanceof Integer && ((int) obj == 2 || (int)obj == 4)) {
            return true;
        } else {
            return false;
        }
    }
    /**
     * 根据指定方向获取下一个代码
     * 此方法用于根据当前记录的最后一个盒子和给定的方向，获取下一个相应的代码
     * 主要用于处理代码序列中的下一个元素检索，根据方向参数来决定具体逻辑
     *
     * @param dr 方向参数，表示获取下一个代码的方向
     * @return 返回根据指定方向获取的下一个代码
     */
    public Object getNextCode(Direction dr) {
        // 获取当前记录的最后一个盒子
        Box lastBox = boxes.get(count - 1);
        // 调用最后一个盒子的getNextCode方法，传入方向参数，获取相应的代码
        Object obj = lastBox.getNextCode(dr);
        // 返回获取到的代码
        return obj;
    }

}
