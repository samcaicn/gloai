package com.yunke.helper.ui.materialHome.frag;
public final class HomeTaskFragment$onViewCreated$1 implements com.haibin.calendarview.CalendarView$l {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$onViewCreated$1(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        return;
    }

    public void g(com.haibin.calendarview.c p7, boolean p8)
    {
        int v3_0;
        com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
        v0.c("---onCalendarSelect---");
        String v1_1 = this.a;
        String v2_1 = 0;
        if (p7 == null) {
            v3_0 = 0;
        } else {
            v3_0 = Integer.valueOf(p7.C());
        }
        int v4_0;
        if (p7 == null) {
            v4_0 = 0;
        } else {
            v4_0 = Integer.valueOf(p7.t());
        }
        if (p7 != null) {
            v2_1 = Integer.valueOf(p7.j());
        }
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append(v3_0);
        v5_1.append("-");
        v5_1.append(v4_0);
        v5_1.append("-");
        v5_1.append(v2_1);
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.v(v1_1, v5_1.toString());
        String v1_3 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a);
        String v2_4 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.q(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
        v1_3.k(1, v2_4);
        String v7_1 = com.yunke.util.GsonUtils.a.d(p7);
        String v1_6 = new StringBuilder();
        v1_6.append("GsonUtils.toJson(calendar): ");
        v1_6.append(v7_1);
        v0.c(v1_6.toString());
        String v7_4 = new StringBuilder();
        v7_4.append("isClick: ");
        v7_4.append(p8);
        v0.c(v7_4.toString());
        return;
    }

    public void i(com.haibin.calendarview.c p1)
    {
        return;
    }
}
