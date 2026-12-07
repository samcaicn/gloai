package com.yunke.helper.ui.wxWindows;
final class AwtCustomersInfoActivity$initLivedata$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity a;

    AwtCustomersInfoActivity$initLivedata$3(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p9)
    {
        com.yunke.util.LogUtils v9_1 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.P(this.a);
        if (v9_1 != null) {
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v0 = this.a;
            if (!v9_1.isEdit()) {
                String v1_0 = v9_1.getIndex();
                v9_1.setIndex(0);
                if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.M(v0))) {
                    String v5_2 = v9_1.getClueDetailUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "data.clueDetailUrl");
                    com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.U(v0, v5_2);
                    String v5_3 = v9_1.getCellPhone();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "data.cellPhone");
                    String v7_1 = v9_1.getClueDetailUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "data.clueDetailUrl");
                    v0.i0(v5_3, v7_1, 0);
                }
                java.util.List v4_1 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(v0);
                if (v4_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_1 = 0;
                }
                v4_1.getData().add(v1_0, v9_1);
            } else {
                java.util.List v4_4 = com.yunke.util.GsonUtils.a.d(v9_1);
                String v5_5 = new StringBuilder();
                v5_5.append("当前是编辑的，直接复原---");
                v5_5.append(v4_4);
                com.yunke.util.LogUtils.a.c(v5_5.toString());
                com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.X(v0, v9_1);
            }
            com.yunke.util.LogUtils v9_2 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(v0);
            if (v9_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v9_2 = 0;
            }
            v9_2.notifyDataSetChanged();
            com.yunke.util.LogUtils.a.c("-----cl_edit=---11111");
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.W(v0, 0);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
