package com.yunke.helper.task.data;
public class b0 {
    private static int a;

    public b0()
    {
        return;
    }

    public static int a()
    {
        return com.yunke.helper.task.data.b0.a;
    }

    public static void b(int p1, int p2)
    {
        com.yunke.helper.task.data.b0.a = 0;
        if (p1 > null) {
            com.yunke.helper.task.data.b0.a = p1;
        }
        com.yunke.helper.task.TaskId.get().mExperienceCount = p2;
        return;
    }
}
