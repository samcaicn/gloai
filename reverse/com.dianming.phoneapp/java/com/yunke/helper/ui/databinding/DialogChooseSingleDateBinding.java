package com.yunke.helper.ui.databinding;
public final class DialogChooseSingleDateBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final android.widget.LinearLayout llDatePicker;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvTip;
    public final android.widget.TextView tvTitle;
    public final com.contrarywind.view.WheelView wheelViewDay;
    public final com.contrarywind.view.WheelView wheelViewMonth;
    public final com.contrarywind.view.WheelView wheelViewYear;

    private DialogChooseSingleDateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, com.lihang.ShadowLayout p4, com.lihang.ShadowLayout p5, android.widget.TextView p6, android.widget.TextView p7, com.contrarywind.view.WheelView p8, com.contrarywind.view.WheelView p9, com.contrarywind.view.WheelView p10)
    {
        this.rootView = p1;
        this.clClose = p2;
        this.llDatePicker = p3;
        this.slCancel = p4;
        this.slOk = p5;
        this.tvTip = p6;
        this.tvTitle = p7;
        this.wheelViewDay = p8;
        this.wheelViewMonth = p9;
        this.wheelViewYear = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogChooseSingleDateBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362294;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362294));
        if (v4_1 != null) {
            v0_0 = 2131363955;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363955));
            if (v5_0 != null) {
                v0_0 = 2131364584;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364584));
                if (v6_1 != null) {
                    v0_0 = 2131364624;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364624));
                    if (v7_1 != null) {
                        v0_0 = 2131366046;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366046));
                        if (v8_1 != null) {
                            v0_0 = 2131366050;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366050));
                            if (v9_1 != null) {
                                v0_0 = 2131366388;
                                com.contrarywind.view.WheelView v10_1 = ((com.contrarywind.view.WheelView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366388));
                                if (v10_1 != null) {
                                    v0_0 = 2131366390;
                                    com.contrarywind.view.WheelView v11_1 = ((com.contrarywind.view.WheelView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366390));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366392;
                                        com.contrarywind.view.WheelView v12_1 = ((com.contrarywind.view.WheelView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366392));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.DialogChooseSingleDateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogChooseSingleDateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogChooseSingleDateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogChooseSingleDateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogChooseSingleDateBinding v2_1 = p2.inflate(2131559096, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogChooseSingleDateBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
