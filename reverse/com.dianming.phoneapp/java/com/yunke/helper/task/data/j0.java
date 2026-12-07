package com.yunke.helper.task.data;
public class j0 {
    private static int a;
    private static int b;

    public j0()
    {
        return;
    }

    public static int a()
    {
        if (com.yunke.helper.task.data.j0.b <= 0) {
            return 100;
        } else {
            return ((new java.util.Random().nextInt(((com.yunke.helper.task.data.j0.b - com.yunke.helper.task.data.j0.a) + 1)) + com.yunke.helper.task.data.j0.a) * 1000);
        }
    }

    public static void b(boolean p1, int p2, int p3)
    {
        if (p1 != 0) {
            if (p2 <= 0) {
                p2 = 1;
            }
            com.yunke.helper.task.data.j0.a = p2;
            com.yunke.helper.task.data.j0.b = p3;
            return;
        } else {
            com.yunke.helper.task.data.j0.a = 1;
            com.yunke.helper.task.data.j0.b = 10;
            return;
        }
    }
}
