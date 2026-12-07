package com.yunke.rpa.business.scripts.tiktok;
final class TikTokScript$startLiveBegin$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $errorMessage;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isFailed;
    final synthetic String[] $tkStartScriptStringArray;
    final synthetic String[] $tkStartScriptStringArrayEn;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $useStringArray;

    public TikTokScript$startLiveBegin$1(String[] p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$ObjectRef p3, kotlin.jvm.internal.Ref$BooleanRef p4, String[] p5)
    {
        this.$tkStartScriptStringArray = p1;
        this.$useStringArray = p2;
        this.$errorMessage = p3;
        this.$isFailed = p4;
        this.$tkStartScriptStringArrayEn = p5;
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
        int v17;
        String v3_2;
        timber.log.Timber$a v1_0 = com.yunke.rpa.util.By.a;
        String v3_3 = v1_0.c("Button");
        int v4_2 = this.$tkStartScriptStringArray[0];
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "get(...)");
        String v3_1 = v3_3.i(v4_2).s(10000);
        if (v3_1 == null) {
            v17 = 4;
            v3_2 = 0;
        } else {
            v17 = 4;
            kotlin.jvm.internal.Ref$ObjectRef v13 = this.$useStringArray;
            String v8_0 = this.$errorMessage;
            int v5_0 = this.$isFailed;
            v13.element = this.$tkStartScriptStringArray;
            v1_0.v(1500);
            kotlin.jvm.internal.Ref$ObjectRef v7_4 = ((String[]) v13.element)[4];
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "get(...)");
            if (com.yunke.rpa.business.scripts.tiktok.b.g(v7_4)) {
                v1_0.v(1000);
                v3_1.click();
                kotlin.jvm.internal.Ref$ObjectRef v7_6 = new Object[0];
                timber.log.Timber.a.a("点击【Create】", v7_6);
                v3_2 = kotlin.l.a;
            } else {
                v8_0.element = "保存用户信息失败";
                v5_0.element = 1;
                return;
            }
        }
        if (v3_2 == null) {
            kotlin.l v16;
            int v5_4;
            String v3_5 = this.$tkStartScriptStringArrayEn;
            int v5_2 = this.$useStringArray;
            kotlin.jvm.internal.Ref$ObjectRef v7_7 = this.$errorMessage;
            kotlin.jvm.internal.Ref$BooleanRef v0_1 = this.$isFailed;
            Object[] v2_1 = v1_0.c("Button");
            String v8_1 = v3_5[0];
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "get(...)");
            Object[] v2_3 = v2_1.i(v8_1).s(10000);
            if (v2_3 == null) {
                v5_4 = 0;
                v16 = 0;
            } else {
                v5_2.element = v3_5;
                v1_0.v(1500);
                String v3_8 = ((String[]) v5_2.element)[v17];
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "get(...)");
                if (com.yunke.rpa.business.scripts.tiktok.b.g(v3_8)) {
                    v1_0.v(1000);
                    v2_3.click();
                    v5_4 = 0;
                    Object[] v2_4 = new Object[0];
                    timber.log.Timber.a.a("点击【Create】", v2_4);
                    v16 = kotlin.l.a;
                } else {
                    v7_7.element = "保存用户信息失败";
                    v0_1.element = 1;
                    return;
                }
            }
            if (v16 == null) {
                Object[] v2_5 = new Object[v5_4];
                timber.log.Timber.a.a("【Create】未找到", v2_5);
                v7_7.element = "【Create】未找到";
                v0_1.element = 1;
            }
        }
        return;
    }
}
