package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class ScriptLibraryGroupSettingActivity$initLiveData$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic Integer a;

    ScriptLibraryGroupSettingActivity$initLiveData$2$1(Integer p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(com.yunke.common.net.entity.ScriptGroupNameEntity p2)
    {
        Boolean v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        Boolean v2_3 = p2.getId();
        int v0_1 = this.a;
        if ((v0_1 == 0) || (v2_3 != v0_1.intValue())) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        return Boolean.valueOf(v2_1);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.net.entity.ScriptGroupNameEntity) p1));
    }
}
