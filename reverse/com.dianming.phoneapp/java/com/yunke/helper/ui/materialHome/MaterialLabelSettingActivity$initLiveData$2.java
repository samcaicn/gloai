package com.yunke.helper.ui.materialHome;
final class MaterialLabelSettingActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity a;

    MaterialLabelSettingActivity$initLiveData$2(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic boolean a(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        return com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initLiveData$2.b(p0, p1);
    }

    private static final boolean b(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        return ((Boolean) p1.invoke(p2)).booleanValue();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        if (p5.length() > 0) {
            java.util.List v0_1 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
            com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter v1 = 0;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            v0_1.getData().removeIf(new com.yunke.helper.ui.materialHome.z(new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initLiveData$2$1(p5)));
            com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter v5_4 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
            if (v5_4 != null) {
                v1 = v5_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.notifyDataSetChanged();
        }
        return;
    }
}
