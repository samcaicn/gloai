package com.yunke.helper.task.data;
public class c0 {
    private static java.util.List a;

    public c0()
    {
        return;
    }

    public static com.yunke.common.net.entity.PopMsgEntity$msgs a()
    {
        com.yunke.common.net.entity.PopMsgEntity$msgs v0_0 = com.yunke.helper.task.data.c0.a;
        if ((v0_0 == null) || (v0_0.size() <= 0)) {
            return new com.yunke.common.net.entity.PopMsgEntity$msgs();
        } else {
            return ((com.yunke.common.net.entity.PopMsgEntity$msgs) com.yunke.helper.task.data.c0.a.get(0));
        }
    }

    public static java.util.List b()
    {
        return com.yunke.helper.task.data.c0.a;
    }

    public static void c(java.util.List p0)
    {
        com.yunke.helper.task.data.c0.a = p0;
        return;
    }
}
