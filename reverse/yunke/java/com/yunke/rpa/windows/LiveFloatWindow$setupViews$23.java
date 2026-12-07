package com.yunke.rpa.windows;
final class LiveFloatWindow$setupViews$23 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic android.content.Context $context;

    public LiveFloatWindow$setupViews$23(android.content.Context p1)
    {
        this.$context = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        android.content.Context v3_1 = this.$context;
        String v0_4 = com.yunke.api.live.LiveConfig.a.g();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("当前对齐基线 K=");
        v1_1.append(v0_4);
        v1_1.append("ms。左右微调停 1 秒自动并入基线，长按此处恢复默认");
        com.android.lib.base.utils.l.a.d(v3_1, v1_1.toString());
        return;
    }
}
