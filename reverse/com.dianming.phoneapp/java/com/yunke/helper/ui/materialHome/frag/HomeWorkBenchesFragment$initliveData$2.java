package com.yunke.helper.ui.materialHome.frag;
final class HomeWorkBenchesFragment$initliveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment a;

    HomeWorkBenchesFragment$initliveData$2(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.Map p10)
    {
        if ((p10 != null) && (!p10.isEmpty())) {
            int v1_5 = com.yunke.util.GsonUtils.a.d(p10);
            int v2_19 = new StringBuilder();
            v2_19.append("--itmap---");
            v2_19.append(v1_5);
            com.yunke.util.LogUtils.a.c(v2_19.toString());
            if (com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.m(this.a) == null) {
                com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.t(this.a, new java.util.ArrayList());
            }
            String v0_13 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.m(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
            String v0_14 = v0_13.iterator();
            int v1_1 = 0;
            int v2_11 = 0;
            while (v0_14.hasNext()) {
                com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v3_4 = p10.get(((String) v0_14.next()));
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4, "null cannot be cast to non-null type kotlin.Double");
                v2_11 += ((int) ((Double) v3_4).doubleValue());
            }
            String v0_16 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
            com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v3_1 = 0;
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_16 = 0;
            }
            v0_16.tvWorkCount1.setText(String.valueOf(v2_11));
            if (com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.p(this.a) == null) {
                com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.u(this.a, new java.util.ArrayList());
            }
            String v0_23 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.p(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_23);
            String v0_24 = v0_23.iterator();
            int v2_10 = 0;
            while (v0_24.hasNext()) {
                double v6_10 = p10.get(((String) v0_24.next()));
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_10, "null cannot be cast to non-null type kotlin.Double");
                v2_10 += ((int) ((Double) v6_10).doubleValue());
            }
            String v0_26 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
            if (v0_26 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_26 = 0;
            }
            v0_26.tvWorkCount2.setText(String.valueOf(v2_10));
            if (com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.r(this.a) == null) {
                com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.w(this.a, new java.util.ArrayList());
            }
            String v0_32 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.r(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_32);
            String v0_33 = v0_32.iterator();
            int v2_9 = 0;
            while (v0_33.hasNext()) {
                double v6_4 = p10.get(((String) v0_33.next()));
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4, "null cannot be cast to non-null type kotlin.Double");
                v2_9 += ((int) ((Double) v6_4).doubleValue());
            }
            String v0_35 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
            if (v0_35 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_35 = 0;
            }
            v0_35.tvWorkCount3.setText(String.valueOf(v2_9));
            if (com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.q(this.a) == null) {
                com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.v(this.a, new java.util.ArrayList());
            }
            String v0_5 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.q(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
            String v0_6 = v0_5.iterator();
            while (v0_6.hasNext()) {
                int v2_5 = ((String) v0_6.next());
                String v7_1 = new StringBuilder();
                v7_1.append("----s");
                v7_1.append(v2_5);
                com.yunke.util.LogUtils.a.c(v7_1.toString());
                int v2_6 = p10.get(v2_5);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_6, "null cannot be cast to non-null type kotlin.Double");
                v1_1 += ((int) ((Double) v2_6).doubleValue());
            }
            com.yunke.view.YunkeNumberTextView v10_2 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
            if (v10_2 != null) {
                v3_1 = v10_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3_1.tvWorkCount4.setText(String.valueOf(v1_1));
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.Map) p1));
        return kotlin.Unit.INSTANCE;
    }
}
