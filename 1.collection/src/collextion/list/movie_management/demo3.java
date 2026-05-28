package collextion.list.movie_management;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class demo3 {
        public static void main(String[] args) {
            // ========== 1. 触发异常 ==========
            System.out.println("=== 1. 触发 ConcurrentModificationException ===");
            List<String> list1 = new ArrayList<>();
            list1.add("a");
            list1.add("b");
            list1.add("c");
            list1.add("b");
            list1.add("d");

            try {
                for (String s : list1) {
                    if ("b".equals(s)) {
                        list1.remove(s); // ❌ 遍历时调用集合的 remove
                    }
                }
            } catch (Exception e) {
                System.out.println("异常类型: " + e.getClass().getSimpleName());
                System.out.println("异常信息: " + e.getMessage());
            }

            // ========== 2. 方案一: 迭代器删除 ==========
            System.out.println("\n=== 2. 迭代器的 remove ===");
            List<String> list2 = new ArrayList<>();
            list2.add("a");
            list2.add("b");
            list2.add("c");
            list2.add("b");
            list2.add("d");

            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                String s = it.next();
                if ("b".equals(s)) {
                    it.remove(); // ✅ 迭代器自己的 remove
                }
            }
            System.out.println("删除后: " + list2); // [a, c, d]

            // ========== 3. 方案二: removeIf ==========
            System.out.println("\n=== 3. removeIf ===");
            List<String> list3 = new ArrayList<>();
            list3.add("a");
            list3.add("b");
            list3.add("c");
            list3.add("b");
            isD(list3);

            list3.removeIf("b"::equals); // ✅ 最简洁
            System.out.println("删除后: " + list3); // [a, c, d]

            // ========== 4. 方案三: 倒序遍历索引 ==========
            System.out.println("\n=== 4. 倒序遍历索引 ===");
            List<String> list4 = new ArrayList<>();
            list4.add("a");
            list4.add("b");
            list4.add("c");
            list4.add("b");
            list4.add("d");

            for (int i = list4.size() - 1; i >= 0; i--) {
                if ("b".equals(list4.get(i))) {
                    list4.remove(i); // ✅ 倒着删不影响前面元素的索引
                }
            }
            System.out.println("删除后: " + list4); // [a, c, d]
        }

    private static boolean isD(List<String> list3) {
        return list3.add("d");
    }
}


