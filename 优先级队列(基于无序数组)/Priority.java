/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2023-11-02
 * Time: 11:11
 */
/*
 * 这是一个带有优先级的接口，让优先级中的元素类型去继承该接口就可以让优先级队列
 * 中的每一个元素都具有一个优先级
 * */
public interface Priority {
    int priority();//优先级
}
