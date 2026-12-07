package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class ScriptLibraryMatchActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity a;

    ScriptLibraryMatchActivity$initLiveData$3(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        if (p3.intValue() > 0) {
            if (p3.intValue() != 1) {
                if (p3.intValue() != 2) {
                    if (p3.intValue() == 3) {
                        com.yunke.common.util.a.b(this.a, "网络异常");
                    }
                } else {
                    com.yunke.common.util.a.b(this.a, "删除失败");
                    return;
                }
            } else {
                if (com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(this.a).b().getValue() != null) {
                    com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity v3_9 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
                    if (v3_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_9 = 0;
                    }
                    String v0_8 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(this.a).b().getValue();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                    v3_9.remove(v0_8);
                    return;
                }
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
