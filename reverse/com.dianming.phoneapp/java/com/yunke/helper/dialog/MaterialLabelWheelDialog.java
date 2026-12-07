package com.yunke.helper.dialog;
public final class MaterialLabelWheelDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int y = 8;
    private com.yunke.helper.dialog.MaterialLabelWheelDialog$OnClickListener w;
    private java.util.List x;

    static MaterialLabelWheelDialog()
    {
        return;
    }

    public MaterialLabelWheelDialog(android.content.Context p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        super(p2);
        super.x = p3;
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.MaterialLabelWheelDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MaterialLabelWheelDialog.c0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.MaterialLabelWheelDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MaterialLabelWheelDialog.b0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.MaterialLabelWheelDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MaterialLabelWheelDialog.a0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.MaterialLabelWheelDialog p0, int p1)
    {
        com.yunke.helper.dialog.MaterialLabelWheelDialog.e0(p0, p1);
        return;
    }

    private static final void a0(com.yunke.helper.dialog.MaterialLabelWheelDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void b0(com.yunke.helper.dialog.MaterialLabelWheelDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void c0(com.yunke.helper.dialog.MaterialLabelWheelDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.MaterialLabelWheelDialog$OnClickListener v2_1 = p1.w;
        if (v2_1 != null) {
            v2_1.a(p1.Z(p1.x));
        }
        p1.t();
        return;
    }

    private static final void e0(com.yunke.helper.dialog.MaterialLabelWheelDialog p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity v1_7 = ((com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity) p4.x.get(p5)).b();
        boolean v2_0 = new StringBuilder();
        v2_0.append("--- mOptionsItems[it].name----");
        v2_0.append(v1_7);
        com.yunke.util.LogUtils.a.c(v2_0.toString());
        java.util.Iterator v0_2 = p4.x.iterator();
        while (v0_2.hasNext()) {
            com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity v1_3 = ((com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity) v0_2.next());
            v1_3.f(kotlin.jvm.internal.Intrinsics.areEqual(v1_3.a(), ((com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity) p4.x.get(p5)).a()));
        }
        return;
    }

    private final void setWheelView(com.contrarywind.view.WheelView p3)
    {
        if (!this.x.isEmpty()) {
            p3.setAdapter(new com.yunke.helper.dialog.adapter.b(this.x));
            p3.setDividerType(com.contrarywind.view.WheelView$c.b);
            p3.setTextSize(1099956224);
            p3.setTextColorCenter(this.getResources().getColor(2131099982));
            p3.setTextColorOut(this.getResources().getColor(2131099986));
            p3.setDividerColor(this.getResources().getColor(2131100000));
            p3.setOnItemSelectedListener(new com.yunke.helper.dialog.t1(this));
        }
        return;
    }

    protected void J()
    {
        super.J();
        ((com.lihang.ShadowLayout) this.findViewById(2131364584)).setOnClickListener(new com.yunke.helper.dialog.q1(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.dialog.r1(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364624)).setOnClickListener(new com.yunke.helper.dialog.s1(this));
        if (!this.x.isEmpty()) {
            ((com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity) this.x.get(0)).f(1);
        }
        com.contrarywind.view.WheelView v0_14 = ((com.contrarywind.view.WheelView) this.findViewById(2131366387));
        v0_14.setCyclic(0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "wheelView");
        this.setWheelView(v0_14);
        return;
    }

    public final com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity Z(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        int v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity v0_2 = ((com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity) v3_1.next());
            if (v0_2.c()) {
                return v0_2;
            }
        }
        return 0;
    }

    public final com.yunke.helper.dialog.MaterialLabelWheelDialog d0(com.yunke.helper.dialog.MaterialLabelWheelDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559119;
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
