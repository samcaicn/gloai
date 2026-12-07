package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class ChooseRecordStyleOrStatusDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int B = 8;
    private java.util.List A;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog$OnClickListener w;
    private String x;
    private String y;
    private java.util.List z;

    static ChooseRecordStyleOrStatusDialog()
    {
        return;
    }

    public ChooseRecordStyleOrStatusDialog(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "types");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "choose");
        super(p2);
        super.x = p3;
        super.y = p4;
        super.z = new java.util.ArrayList();
        super.A = new java.util.ArrayList();
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog.b0(p0, p1);
        return;
    }

    public static synthetic void W(com.contrarywind.view.WheelView p0, com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog p1, int p2)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog.e0(p0, p1, p2);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog.a0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog.c0(p0, p1);
        return;
    }

    private final void Z()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.x, "1")) {
            this.z.add("专业");
            this.z.add("高效");
            this.z.add("简练");
            this.z.add("详细");
            String v0_4 = this.z.size();
            String v1_4 = new StringBuilder();
            v1_4.append("-----");
            v1_4.append(v0_4);
            com.yunke.util.j.a("ChooseRecordStyleOrStatusDialog", v1_4.toString());
            return;
        } else {
            this.A.add("客服");
            this.A.add("销售");
            this.A.add("售后");
            this.A.add("产品");
            return;
        }
    }

    private static final void a0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void b0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void c0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog$OnClickListener v3_1 = p2.w;
        if (v3_1 != null) {
            v3_1.a(p2.x, p2.y);
        }
        p2.t();
        return;
    }

    private static final void e0(com.contrarywind.view.WheelView p1, com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$wheelView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.y = p1.getAdapter().getItem(p3).toString();
        return;
    }

    private final void setWheelView(com.contrarywind.view.WheelView p4)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.x, "1")) {
            p4.setAdapter(new com.yunke.helper.dialog.adapter.a(this.z));
        } else {
            p4.setAdapter(new com.yunke.helper.dialog.adapter.a(this.A));
        }
        p4.setDividerType(com.contrarywind.view.WheelView$c.b);
        p4.setTextSize(1099956224);
        p4.setTextColorCenter(this.getResources().getColor(2131099982));
        p4.setTextColorOut(this.getResources().getColor(2131099986));
        p4.setDividerColor(this.getResources().getColor(2131100000));
        p4.setLineSpacingMultiplier(1077936128);
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.x, "1")) || (android.text.TextUtils.isEmpty(this.y))) {
            if (!android.text.TextUtils.isEmpty(this.y)) {
                p4.setCurrentItem(this.z.indexOf(this.y));
            }
        } else {
            p4.setCurrentItem(this.A.indexOf(this.y));
        }
        p4.setOnItemSelectedListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.c1(p4, this));
        return;
    }

    protected void J()
    {
        String v1_6;
        super.J();
        this.Z();
        ((com.lihang.ShadowLayout) this.findViewById(2131364584)).setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.z0(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.a1(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364624)).setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.b1(this));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.x, "1")) {
            v1_6 = "沟通风格";
        } else {
            v1_6 = "沟通身份";
        }
        ((android.widget.TextView) this.findViewById(2131366050)).setText(v1_6);
        com.contrarywind.view.WheelView v0_11 = ((com.contrarywind.view.WheelView) this.findViewById(2131366389));
        v0_11.setCyclic(1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "wheelView");
        this.setWheelView(v0_11);
        return;
    }

    public final com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog d0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559095;
    }

    protected int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.h.A(this.getContext())) * 1061997773));
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}
