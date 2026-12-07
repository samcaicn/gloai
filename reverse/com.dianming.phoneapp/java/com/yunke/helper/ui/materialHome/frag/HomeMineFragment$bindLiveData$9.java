package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$9 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$9(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p5)
    {
        String v0_0 = 0;
        if (!com.yunke.helper.u0.a(0)) {
            boolean v2_4 = new StringBuilder();
            v2_4.append("---switchEnterpriseState--");
            v2_4.append(p5);
            com.yunke.util.LogUtils.a.c(v2_4.toString());
            android.widget.TextView v1_1 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            android.widget.TextView v1_4 = v1_1.tvSwitch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
            if (!p5.booleanValue()) {
                v0_0 = 8;
            }
            v1_4.setVisibility(v0_0);
            if (!p5.booleanValue()) {
                this.a.X("切换企业");
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
