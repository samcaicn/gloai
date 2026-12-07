package com.yunke.helper.ui.materialHome.frag;
final class HomeTaskFragment$initliveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$initliveData$5(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        com.haibin.calendarview.CalendarView v7_4 = p7.iterator();
        while (v7_4.hasNext()) {
            String v1_1 = ((com.yunke.common.net.entity.TaskCalendarEntity) v7_4.next());
            com.haibin.calendarview.c v2_0 = this.a;
            int v3_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(v2_0).i();
            int v4_2 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).e();
            String v1_2 = v1_1.getDay();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "entity.day");
            String v1_5 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.r(v2_0, v3_1, v4_2, Integer.parseInt(v1_2)).toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "getSchemeCalendar(\n     …             ).toString()");
            com.haibin.calendarview.c v2_2 = this.a;
            v0_1.put(v1_5, com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.r(v2_2, com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(v2_2).i(), com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a).e(), 3));
        }
        com.haibin.calendarview.CalendarView v7_2 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        v7_2.calendarView.setSchemeDate(v0_1);
        return;
    }
}
