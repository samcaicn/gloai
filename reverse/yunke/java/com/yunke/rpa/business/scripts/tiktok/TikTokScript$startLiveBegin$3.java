package com.yunke.rpa.business.scripts.tiktok;
final class TikTokScript$startLiveBegin$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $errorMessage;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isFailed;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $useStringArray;

    public TikTokScript$startLiveBegin$3(kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$BooleanRef p3)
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
        kotlin.jvm.internal.Ref$ObjectRef v0_1;
        kotlin.jvm.internal.Ref$ObjectRef v0_0 = com.yunke.rpa.util.By.a;
        timber.log.Timber$a v1_7 = ((String[]) this.$useStringArray.element)[1];
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "get(...)");
        timber.log.Timber$a v1_1 = v0_0.j("TextView", v1_7, 5);
        if (v1_1 == null) {
            v0_1 = 0;
        } else {
            v0_0.v(1500);
            v0_0.d(v1_1.unwrap());
            timber.log.Timber$a v1_4 = new Object[0];
            timber.log.Timber.a.a("点击【LIVE】", v1_4);
            v0_1 = kotlin.l.a;
        }
        if (v0_1 == null) {
            kotlin.jvm.internal.Ref$ObjectRef v0_3 = this.$errorMessage;
            kotlin.jvm.internal.Ref$BooleanRef v6_1 = this.$isFailed;
            Object[] v3_1 = new Object[0];
            timber.log.Timber.a.a("【LIVE】未找到", v3_1);
            v0_3.element = "【LIVE】未找到";
            v6_1.element = 1;
        }
        return;
    }
}
