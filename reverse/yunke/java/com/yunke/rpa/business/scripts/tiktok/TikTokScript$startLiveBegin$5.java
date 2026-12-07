package com.yunke.rpa.business.scripts.tiktok;
final class TikTokScript$startLiveBegin$5 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $errorMessage;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isFailed;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $useStringArray;

    public TikTokScript$startLiveBegin$5(kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$BooleanRef p3)
    {
        this.$useStringArray = p1;
        this.$errorMessage = p2;
        this.$isFailed = p3;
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
        int v0_0 = com.yunke.rpa.util.By.a;
        Object[] v2_3 = ((String[]) this.$useStringArray.element)[2];
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "get(...)");
        timber.log.Timber$a v1_2 = com.yunke.rpa.util.By.l(v0_0, "TextView", v2_3, 0, 4, 0);
        if (v1_2 == null) {
            v0_1 = 0;
        } else {
            v0_0.v(3000);
            if (!v1_2.clickable()) {
                v0_0.d(v1_2.unwrap());
            } else {
                v1_2.click();
            }
            v0_0.d(v1_2.unwrap());
            timber.log.Timber$a v1_6 = new Object[0];
            timber.log.Timber.a.a("点击【Go LIVE】", v1_6);
            v0_1 = kotlin.l.a;
        }
        if (v0_1 == 0) {
            int v0_3 = this.$errorMessage;
            kotlin.jvm.internal.Ref$BooleanRef v6_1 = this.$isFailed;
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.a("【Go LIVE】未找到", v2_1);
            v0_3.element = "【Go LIVE】未找到";
            v6_1.element = 1;
        }
        return;
    }
}
