package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileInfoActivity$initLabelAdapter$1 extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity d;

    AiCustomerProfileInfoActivity$initLabelAdapter$1(java.util.List p1, com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p2)
    {
        this.d = p2;
        super(p1);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((String) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p2, int p3, String p4)
    {
        android.view.View v2_2 = android.view.LayoutInflater.from(this.d).inflate(2131559518, 0);
        String v3_4 = v2_2.findViewById(2131365595);
        if (p4 == null) {
            p4 = "";
        }
        ((android.widget.TextView) v3_4).setText(p4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "view");
        return v2_2;
    }
}
