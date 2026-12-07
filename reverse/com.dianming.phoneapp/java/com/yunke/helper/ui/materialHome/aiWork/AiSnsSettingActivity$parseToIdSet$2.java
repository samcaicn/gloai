package com.yunke.helper.ui.materialHome.aiWork;
final class AiSnsSettingActivity$parseToIdSet$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$parseToIdSet$2 a;

    static AiSnsSettingActivity$parseToIdSet$2()
    {
        com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$parseToIdSet$2.a = new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$parseToIdSet$2();
        return;
    }

    AiSnsSettingActivity$parseToIdSet$2()
    {
        super(1);
        return;
    }

    public final Boolean a(String p2)
    {
        Boolean v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        if (p2.length() <= 0) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return Boolean.valueOf(v2_2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((String) p1));
    }
}
