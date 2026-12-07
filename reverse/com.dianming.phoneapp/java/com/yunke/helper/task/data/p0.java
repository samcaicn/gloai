package com.yunke.helper.task.data;
public class p0 {
    private static com.yunke.common.net.entity.TaskRewardEntity a;

    public p0()
    {
        return;
    }

    public static com.yunke.common.net.entity.TaskRewardEntity a()
    {
        return com.yunke.helper.task.data.p0.a;
    }

    public static void b()
    {
        if (com.yunke.helper.task.data.p0.a != null) {
            com.yunke.helper.task.data.p0.a = 0;
        }
        return;
    }

    public static void c(com.yunke.common.net.entity.TaskRewardEntity p0)
    {
        com.yunke.helper.task.data.p0.a = p0;
        return;
    }

    public static void d(int p1)
    {
        com.yunke.common.net.entity.TaskRewardEntity v0 = com.yunke.helper.task.data.p0.a;
        if (v0 != null) {
            v0.setDialog_moeny(Integer.valueOf(p1));
        }
        return;
    }
}
