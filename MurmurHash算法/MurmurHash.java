import com.google.common.hash.Hashing;

import java.nio.charset.StandardCharsets;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 陈磊
 * Date: 2024-01-21
 * Time: 15:15
 */
/*
 * MurmurHash哈希算法：
 * 概念：MurmurHash是一种非加密哈希算法。它通过对输入数据进行数学运算生成一个固定长度的输出值，称为哈希值。
 * ---MurmurHash具有快速计算，低碰撞率和良好的随机性等特点被广泛用于哈希表，布隆过滤器，哈希集合等数据结构中。
 * ======================================================================================================
 * 特点：
 * ---1.快速计算：相对于其他哈希函数具有更快的计算速度。
 * ---2.低碰撞率：碰撞率极低，处理一亿个数据最多只有两个冲突。
 * ---3.随机性强：能够很好的保持数据的随机性。
 * ========================================================================================================
 * 需要导包
 * */
public class MurmurHash {
    public static void main(String[] args) {
        System.out.println(Hashing.murmur3_32_fixed().hashString("abc", StandardCharsets.UTF_8).asInt());
    }
}
