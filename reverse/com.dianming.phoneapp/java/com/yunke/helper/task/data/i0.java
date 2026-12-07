package com.yunke.helper.task.data;
public class i0 {
    private static int a;
    private static int b;

    public i0()
    {
        return;
    }

    public static int a()
    {
        if (com.yunke.helper.task.data.i0.b <= 0) {
            return 100;
        } else {
            return ((new java.util.Random().nextInt(((com.yunke.helper.task.data.i0.b - com.yunke.helper.task.data.i0.a) + 1)) + com.yunke.helper.task.data.i0.a) * 1000);
        }
    }

    public static void b(int p0, int p1)
    {
        com.yunke.helper.task.data.i0.a = p0;
        com.yunke.helper.task.data.i0.b = p1;
        return;
    }
}
