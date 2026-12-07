package com.yunke.helper.autoTask;
final class AiMoreAppInfoActivity$g extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.autoTask.AiMoreAppInfoActivity$g a;

    static AiMoreAppInfoActivity$g()
    {
        com.yunke.helper.autoTask.AiMoreAppInfoActivity$g.a = new com.yunke.helper.autoTask.AiMoreAppInfoActivity$g();
        return;
    }

    AiMoreAppInfoActivity$g()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        String v0_2 = new StringBuilder();
        v0_2.append("-获取账号信息---");
        v0_2.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
        return;
    }
}
