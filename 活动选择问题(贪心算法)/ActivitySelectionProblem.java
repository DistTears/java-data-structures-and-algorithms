import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-02-17
 * Time: 8:57
 */
/*
* 活动选择问题 - Leetcode435 无重叠区间本质就是活动选择问题
* =================================================================================
* 活动选择问题的简述：
* 要在一个会议室举办n个活动
* -每个活动有他们各自的起始和结束时间
* -找出时间上互不冲突的活动组合，能够最充分利用会议室(举办的活动次数最多)
============================================================================================
* 活动选择问题的贪心思想： - 优先选择最先结束的那个活动
* ---首先，定义一个集合用于收集最终符合要求要举办的活动(时间不冲突)
* ---然后，将给定的活动数组按照结束时间从小到大进行排列，并将第一个活动添加入上述定义的集合中，并记录第一个活动为prev，
* ---表示上一个活动，用来寻找下一个时间不冲突的活动
* ---接着，以活动数组的长度作为循环的条件，去判断当前活动的开始时间是否小于上一次活动的结束时间
* ---如果不小于，那么就说明时间不冲突，添加入集合当中，并更新上一次活动prev属性
* ---最后，返回收集的活动集合即可
* ===============================================================================================
* */
public class ActivitySelectionProblem {
    /*
     * 类的作用：表示活动
     * 类的属性：
     * 1.活动的编号
     * 2.活动的起始时间
     * 3.活动的结束时间
     * 类的方法：
     * 1.三个属性都具有的构造方法
     * */
    static class Activity {
        int index;//编号
        int start;//起始时间
        int finish;//结束时间

        public Activity(int index, int start, int finish) {
            this.index = index;
            this.start = start;
            this.finish = finish;
        }

        @Override
        public String toString() {
            return "Artivity" + "(" + index + ")";
        }

        public int getFinish() {
            return finish;
        }

        public void setFinish(int finish) {
            this.finish = finish;
        }
    }

    public static void main(String[] args) {
        Activity[] activities = new Activity[6];
        activities[0] = new Activity(1, 1, 4);
        activities[1] = new Activity(2, 3, 5);
        activities[2] = new Activity(3, 0, 6);
        activities[3] = new Activity(4, 5, 7);
        activities[4] = new Activity(5, 3, 8);
        activities[5] = new Activity(6, 5, 9);
        ArrayList<Activity> select = select(activities, activities.length);
        System.out.println(select);
    }

    /*
    * 方法作用：解决活动选择问题的贪心算法
    * 参数1：活动数组
    * 参数2：活动的个数
    * return：返回最后选取的活动组合
    * 方法实现：
    * ---首先，定义一个集合用于收集最终符合要求要举办的活动(时间不冲突)
      ---然后，将给定的活动数组按照结束时间从小到大进行排列，并将第一个活动添加入上述定义的集合中，并记录第一个活动为prev，
      ---表示上一个活动，用来寻找下一个时间不冲突的活动
      ---接着，以活动数组的长度作为循环的条件，去判断当前活动的开始时间是否小于上一次活动的结束时间
      ---如果不小于，那么就说明时间不冲突，添加入集合当中，并更新上一次活动prev属性
      ---最后，返回收集的活动集合即可
      * ========================================================================================
    * */
    private static ArrayList<Activity> select(Activity[] activities, int length) {
        ArrayList<Activity> list = new ArrayList<>();//收取活动的集合
        //1.以活动的结束进行排序
        Arrays.sort(activities, Comparator.comparingInt(Activity::getFinish));
        //2.将第一个活动记录并加入到集合当中
        Activity prev = activities[0];
        list.add(prev);
        //3.从第二个活动开始遍历剩下的所有活动
        for (int i = 1; i < length; i++) {
            //4.记录当前的活动
            Activity curr = activities[i];
            //5.如果当前活动起始时间大于上一次活动的结束时间
            if (curr.start > prev.finish) {
                //6.那么就将其添加入集合当中
                list.add(curr);
                //7.并更新其上一次选中的活动
                prev = curr;
            }
        }
        return list;
    }
}
