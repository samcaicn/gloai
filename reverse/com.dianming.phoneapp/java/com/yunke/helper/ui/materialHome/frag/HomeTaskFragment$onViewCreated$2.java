package com.yunke.helper.ui.materialHome.frag;
public final class HomeTaskFragment$onViewCreated$2 implements com.haibin.calendarview.CalendarView$o {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$onViewCreated$2(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p4, int p5)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("year:");
        v1_2.append(p4);
        v1_2.append("--month:");
        v1_2.append(p5);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v0_2 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v0_4 = v0_2.tvData;
        String v1_4 = new StringBuilder();
        v1_4.append(p4);
        v1_4.append("年");
        v1_4.append(p5);
        v1_4.append("月");
        v0_4.setText(v1_4.toString());
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).f(p4, p5);
        return;
    }
}
