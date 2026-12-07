package com.yunke.helper.ui.materialHome.frag;
final class HomeTaskFragment$initliveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$initliveData$1(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(Boolean p6)
    {
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v6_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a);
        String v0_0 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_2 = v0_0.calendarView.getCurYear();
        int v3_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        int v3_3 = v3_1.calendarView.getCurMonth();
        com.yunke.helper.ui.databinding.FragmentHomeTaskBinding v4_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
        if (v4_1 != null) {
            v1_0 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_2 = v1_0.calendarView.getCurDay();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_2);
        v2_1.append("-");
        v2_1.append(v3_3);
        v2_1.append("-");
        v2_1.append(v1_2);
        v6_1.k(1, v2_1.toString());
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((Boolean) p1));
        return;
    }
}
