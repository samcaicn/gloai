package com.yunke.helper.ui;
public final class WindowWwContactLabels$initData$2 extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.helper.ui.WindowWwContactLabels d;

    WindowWwContactLabels$initData$2(com.yunke.helper.ui.WindowWwContactLabels p1, java.util.ArrayList p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public static synthetic void k(com.yunke.helper.ui.WindowWwContactLabels p0, int p1, com.yunke.common.net.entity.WwCustomerTagEntity p2, com.yunke.helper.ui.WindowWwContactLabels$initData$2 p3, android.view.View p4)
    {
        com.yunke.helper.ui.WindowWwContactLabels$initData$2.m(p0, p1, p2, p3, p4);
        return;
    }

    private static final void m(com.yunke.helper.ui.WindowWwContactLabels p0, int p1, com.yunke.common.net.entity.WwCustomerTagEntity p2, com.yunke.helper.ui.WindowWwContactLabels$initData$2 p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$1");
        java.util.ArrayList v4_2 = com.yunke.helper.ui.WindowWwContactLabels.f(p0);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
        v4_2.remove(p1);
        com.yunke.helper.ui.WwCustomerLabelContainer v0_1 = com.yunke.helper.ui.WindowWwContactLabels.e(p0);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
        v0_1.setChecked(p2.getId());
        p3.e();
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.l(p1, p2, ((com.yunke.common.net.entity.WwCustomerTagEntity) p3));
    }

    public android.view.View l(com.zhy.view.flowlayout.FlowLayout p4, int p5, com.yunke.common.net.entity.WwCustomerTagEntity p6)
    {
        android.view.View v4_3 = android.view.LayoutInflater.from(this.d.getContext()).inflate(2131559502, 0);
        if (p6 != null) {
            ((android.widget.TextView) v4_3.findViewById(2131365595)).setText(p6.getTag());
            ((android.widget.ImageView) v4_3.findViewById(2131363472)).setOnClickListener(new com.yunke.helper.ui.ra(this.d, p5, p6, this));
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "rl");
        return v4_3;
    }
}
