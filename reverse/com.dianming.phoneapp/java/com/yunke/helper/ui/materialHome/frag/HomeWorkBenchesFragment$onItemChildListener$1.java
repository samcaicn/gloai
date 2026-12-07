package com.yunke.helper.ui.materialHome.frag;
public final class HomeWorkBenchesFragment$onItemChildListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment a;

    HomeWorkBenchesFragment$onItemChildListener$1(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment v3_1 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.o(this.a);
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mWcAdapter");
            v3_1 = 0;
        }
        com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment v3_4 = ((com.yunke.helper.ui.ActivityIntentEntity) v3_1.getData().get(p5));
        if (v3_4 != null) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_4.c(), "智能应答")) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.s(this.a).I().getValue(), Boolean.FALSE))) {
                androidx.fragment.app.FragmentActivity v4_9 = com.yunke.helper.utils.FunctionConfigHelper.a.c(v3_4.e());
                if (v4_9 != null) {
                    com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment v3_7 = this.a;
                    android.content.Intent v5_5 = new android.content.Intent();
                    Class v0_1 = this.a;
                    v5_5.putExtra("functionItem", v4_9);
                    v5_5.setClass(v0_1.requireActivity(), com.yunke.helper.ui.function.FunctionActivity);
                    v3_7.startActivity(v5_5);
                    return;
                } else {
                    this.a.startActivity(new android.content.Intent(this.a.requireActivity(), v3_4.g()));
                    return;
                }
            } else {
                com.yunke.common.util.a.b(this.a.requireContext(), "该功能仅限SVIP会员使用");
                com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment v3_11 = this.a;
                androidx.fragment.app.FragmentActivity v4_14 = new android.content.Intent();
                android.content.Intent v5_8 = this.a;
                v4_14.putExtra("type", "2");
                v4_14.setClass(v5_8.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
                v3_11.startActivity(v4_14);
                return;
            }
        } else {
            return;
        }
    }
}
