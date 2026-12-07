package com.yunke.helper.ui.home;
final class MainActivity$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.MainActivity a;

    MainActivity$bindLiveData$3(com.yunke.helper.ui.home.MainActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p6)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("--- shareViewModel.working---");
        v1_2.append(p6);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
        int v0_1 = 0;
        if (!p6.booleanValue()) {
            android.widget.ImageView v6_3 = com.yunke.helper.ui.home.MainActivity.N(this.a);
            if (v6_3 != null) {
                v0_1 = v6_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.ivAi.setImageResource(2131231214);
            com.yunke.util.j.d("--forceStopWork--000");
            com.yunke.helper.ui.home.MainActivity.Q(this.a).d();
            return;
        } else {
            com.yunke.helper.ui.home.MainActivity v2_1 = this.a;
            android.widget.ImageView v3_0 = com.yunke.helper.ui.home.MainActivity.N(v2_1);
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_0 = 0;
            }
            android.widget.ImageView v3_1 = v3_0.ivAi;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "binding.ivAi");
            com.yunke.common.util.GlideUtils.a.j(v2_1, 2131231894, v3_1);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
