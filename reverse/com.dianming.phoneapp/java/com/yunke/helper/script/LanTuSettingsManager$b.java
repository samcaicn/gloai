package com.yunke.helper.script;
final class LanTuSettingsManager$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic retrofit2.Call a;

    LanTuSettingsManager$b(retrofit2.Call p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Throwable) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(Throwable p2)
    {
        this.a.cancel();
        com.yunke.util.j.a("LanTuSettingsManager", "协程被取消，同时取消网络请求");
        return;
    }
}
