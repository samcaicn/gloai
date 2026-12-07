package com.yunke.lib_common.manage;
public final class DelayManage {
    public static final com.yunke.lib_common.manage.DelayManage INSTANCE;

    static DelayManage()
    {
        com.yunke.lib_common.manage.DelayManage.INSTANCE = new com.yunke.lib_common.manage.DelayManage();
        return;
    }

    private DelayManage()
    {
        return;
    }

    public final kotlinx.coroutines.Job execute(kotlinx.coroutines.CoroutineScope p7, long p8, kotlin.jvm.functions.Function0 p10)
    {
        p10.getClass();
        this = 0;
        if (p7 != null) {
            this = kotlinx.coroutines.BuildersKt.launch$default(p7, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.lib_common.manage.DelayManage$execute$2(p8, p10, 0), 2, 0);
        }
        return this;
    }

    public final void execute(kotlin.jvm.functions.Function0 p7, long p8)
    {
        p7.getClass();
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.lib_common.manage.DelayManage$execute$1(p8, p7, 0), 2, 0);
        return;
    }
}
