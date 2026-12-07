package com.yunke.helper.ui.materialHome.frag;
final class HomeWorkBenchesFragment$initliveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment a;

    HomeWorkBenchesFragment$initliveData$3(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.TaskStatsInfoEntity p7)
    {
        if ((!android.text.TextUtils.isEmpty(((CharSequence) com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.s(this.a).O().getValue()))) && (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.s(this.a).O().getValue(), "0"))) {
            com.yunke.view.YunkeNumberTextView v0_8 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
            int v1_1 = 0;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            com.yunke.view.YunkeNumberTextView v0_9 = v0_8.tvWorkCount;
            String v3_0 = p7.getCompanyCompleted();
            String v4_0 = p7.getCompanyTotal();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append(v3_0);
            v5_1.append("/");
            v5_1.append(v4_0);
            v0_9.setText(v5_1.toString());
            com.yunke.view.YunkeNumberTextView v0_12 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.tvLoginCount.setText(String.valueOf(p7.getCompanyTodayActivePeopleNum()));
            com.yunke.view.YunkeNumberTextView v0_15 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
            if (v0_15 != null) {
                v1_1 = v0_15;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            com.yunke.view.YunkeNumberTextView v0_17 = v1_1.tvPhoneCount;
            int v1_2 = p7.getCompanyAuthAllocated();
            String v7_1 = p7.getCompanyAuthTotal();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v1_2);
            v2_2.append("/");
            v2_2.append(v7_1);
            v0_17.setText(v2_2.toString());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskStatsInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
