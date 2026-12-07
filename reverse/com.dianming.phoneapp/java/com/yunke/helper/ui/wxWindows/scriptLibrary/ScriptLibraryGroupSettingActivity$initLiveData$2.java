package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class ScriptLibraryGroupSettingActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity a;

    ScriptLibraryGroupSettingActivity$initLiveData$2(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic boolean a(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        return com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$initLiveData$2.c(p0, p1);
    }

    private static final boolean c(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        return ((Boolean) p1.invoke(p2)).booleanValue();
    }

    public final void b(Integer p5)
    {
        if (p5 != null) {
            java.util.List v0_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
            com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v1 = 0;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_2 = 0;
            }
            v0_2.getData().removeIf(new com.yunke.helper.ui.wxWindows.scriptLibrary.c(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$initLiveData$2$1(p5)));
            com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v5_4 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
            if (v5_4 != null) {
                v1 = v5_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.notifyDataSetChanged();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.b(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
