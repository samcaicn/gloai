package com.yunke.rpa.business.scripts.douyin;
final class DyScript$startLiveBegin$5 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isFailed;

    public DyScript$startLiveBegin$5(kotlin.jvm.internal.Ref$BooleanRef p1)
    {
        this.$isFailed = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        int v0_3;
        int v0_0 = com.yunke.rpa.util.By.a;
        Object[] v1_4 = v0_0.j("Button", "开直播", 5);
        if (v1_4 == null) {
            v0_3 = 0;
        } else {
            v0_0.v(1500);
            v0_0.d(v1_4.unwrap());
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击开直播", v1_2);
            v0_3 = kotlin.l.a;
        }
        if (v0_3 == 0) {
            kotlin.jvm.internal.Ref$BooleanRef v6_1 = this.$isFailed;
            Object[] v1_3 = new Object[0];
            timber.log.Timber.a.v("DY").a("【开直播】未找到", v1_3);
            v6_1.element = 1;
        }
        return;
    }
}
