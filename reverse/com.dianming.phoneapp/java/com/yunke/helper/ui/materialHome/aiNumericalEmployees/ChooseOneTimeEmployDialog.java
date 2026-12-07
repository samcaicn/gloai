package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class ChooseOneTimeEmployDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int z = 8;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog$OnClickListener w;
    private String x;
    private java.util.List y;

    static ChooseOneTimeEmployDialog()
    {
        return;
    }

    public ChooseOneTimeEmployDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "left");
        super(p2);
        super.x = p3;
        super.y = new java.util.ArrayList();
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog.b0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog.c0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog.d0(p0, p1);
        return;
    }

    public static synthetic void Y(com.contrarywind.view.WheelView p0, boolean p1, com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog.g0(p0, p1, p2, p3);
        return;
    }

    private final int Z(String p6, String p7)
    {
        if ((!android.text.TextUtils.isEmpty(p6)) && (!android.text.TextUtils.isEmpty(p7))) {
            try {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, "次日00:00")) {
                    int v2_2 = new kotlin.text.Regex("(\\d{2}):(\\d{2})");
                    int v6_1 = kotlin.text.Regex.find$default(v2_2, p6, 0, 2, 0);
                    int v7_1 = kotlin.text.Regex.find$default(v2_2, p7, 0, 2, 0);
                    if ((v6_1 != 0) && (v7_1 != 0)) {
                        int v2_6 = Integer.parseInt(((String) v6_1.getGroupValues().get(1)));
                        int v6_5 = Integer.parseInt(((String) v6_1.getGroupValues().get(2)));
                        int v3_5 = Integer.parseInt(((String) v7_1.getGroupValues().get(1)));
                        int v7_5 = Integer.parseInt(((String) v7_1.getGroupValues().get(2)));
                        if (v2_6 <= v3_5) {
                            if (v2_6 >= v3_5) {
                                if (v6_5 <= v7_5) {
                                    if (v6_5 < v7_5) {
                                        return -1;
                                    }
                                } else {
                                    return 1;
                                }
                            } else {
                                return -1;
                            }
                        } else {
                            return 1;
                        }
                    }
                } else {
                    p7 = "24:00";
                }
            } catch (Exception) {
            }
            return 0;
        } else {
            return 1;
        }
    }

    private final void a0()
    {
        int v1 = 0;
        int v2 = 0;
        while ((v1 != 24) || (v2 != 0)) {
            int v3_2 = String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v1), Integer.valueOf(v2)}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "format(this, *args)");
            this.y.add(v3_2);
            v2 += 15;
            if (v2 >= 60) {
                v1++;
                v2 = 0;
            }
        }
        return;
    }

    private static final void b0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void c0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void d0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog$OnClickListener v2_1 = p1.w;
        if (v2_1 != null) {
            v2_1.a(p1.x);
        }
        p1.t();
        return;
    }

    private final void f0(com.contrarywind.view.WheelView p3, boolean p4)
    {
        if (!this.y.isEmpty()) {
            if (p4) {
                p3.setAdapter(new com.yunke.helper.dialog.adapter.a(this.y));
            }
            p3.setDividerType(com.contrarywind.view.WheelView$c.b);
            p3.setTextSize(1099956224);
            p3.setTextColorCenter(this.getResources().getColor(2131099982));
            p3.setTextColorOut(this.getResources().getColor(2131099986));
            p3.setDividerColor(this.getResources().getColor(2131100000));
            p3.setLineSpacingMultiplier(1077936128);
            if ((p4) && (!android.text.TextUtils.isEmpty(this.x))) {
                p3.setCurrentItem(this.y.indexOf(this.x));
            }
            p3.setOnItemSelectedListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.y0(p3, p4, this));
        }
        return;
    }

    private static final void g0(com.contrarywind.view.WheelView p1, boolean p2, com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$wheelView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        String v1_3 = p1.getAdapter().getItem(p4).toString();
        if (p2) {
            p3.x = v1_3;
        }
        return;
    }

    protected void J()
    {
        super.J();
        this.a0();
        ((com.lihang.ShadowLayout) this.findViewById(2131364584)).setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.v0(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.w0(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364624)).setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.x0(this));
        com.contrarywind.view.WheelView v0_8 = ((com.contrarywind.view.WheelView) this.findViewById(2131366389));
        v0_8.setCyclic(1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "wheelView");
        this.f0(v0_8, 1);
        return;
    }

    public final com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog e0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559098;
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
