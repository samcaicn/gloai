package com.yunke.helper.ui.home.viewmodel;
final class MineViewModel$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.viewmodel.MineViewModel a;

    MineViewModel$1(com.yunke.helper.ui.home.viewmodel.MineViewModel p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p4)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("-------- 我的 vm 是否是公司= ");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        this.a.l().setValue(Boolean.valueOf((p4.booleanValue() ^ 1)));
        this.a.l().removeSource(this.a.f());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
