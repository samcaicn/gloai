package com.yunke.rpa.business.scripts.douyin;
final class DyScript$startLiveBegin$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $errorMessage;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isFailed;

    public DyScript$startLiveBegin$3(kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$BooleanRef p2)
    {
        this.$errorMessage = p1;
        this.$isFailed = p2;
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
        int v0_1;
        com.yunke.rpa.business.scripts.douyin.m.m();
        int v0_0 = com.yunke.rpa.util.By.a;
        timber.log.Timber$b v1_5 = v0_0.j("ImageView", "拍摄，按钮", 5);
        if (v1_5 == null) {
            v0_1 = 0;
        } else {
            v0_0.v(1500);
            v0_0.d(v1_5.unwrap());
            timber.log.Timber$b v1_1 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击拍摄", v1_1);
            v0_1 = kotlin.l.a;
        }
        if (v0_1 == 0) {
            int v0_4 = this.$errorMessage;
            kotlin.jvm.internal.Ref$BooleanRef v6_1 = this.$isFailed;
            Object[] v2_0 = new Object[0];
            timber.log.Timber.a.v("DY").a("【拍摄，按钮】未找到", v2_0);
            v0_4.element = "【拍摄，按钮】未找到";
            v6_1.element = 1;
        }
        return;
    }
}
