package com.yunke.helper.ui.wxWindows.scriptLibrary.fragment;
final class ScriptLibraryFragment$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment a;

    ScriptLibraryFragment$initLiveData$3(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p1)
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
                    if ((p3.intValue() == 3) && (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.r(this.a).v().getValue(), Boolean.FALSE))) {
                        com.yunke.common.util.a.b(this.a.requireContext(), "网络异常");
                    }
                } else {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.r(this.a).v().getValue(), Boolean.FALSE)) {
                        com.yunke.common.util.a.b(this.a.requireContext(), "删除失败");
                        return;
                    }
                }
            } else {
                if (com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.r(this.a).l().getValue() != null) {
                    android.content.Context v3_21 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.p(this.a);
                    if (v3_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v3_21 = 0;
                    }
                    String v0_11 = com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.r(this.a).l().getValue();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_11);
                    v3_21.remove(v0_11);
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
