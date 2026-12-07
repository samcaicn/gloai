package com.yunke.helper.ui.databinding;
public final class DialogChooseTimeEnployBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvCenter;
    public final android.widget.TextView tvTitle;
    public final com.contrarywind.view.WheelView wheelViewLeft;
    public final com.contrarywind.view.WheelView wheelViewRight;

    private DialogChooseTimeEnployBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4, android.widget.TextView p5, android.widget.TextView p6, com.contrarywind.view.WheelView p7, com.contrarywind.view.WheelView p8)
    {
        this.rootView = p1;
        this.clClose = p2;
        this.slCancel = p3;
        this.slOk = p4;
        this.tvCenter = p5;
        this.tvTitle = p6;
        this.wheelViewLeft = p7;
        this.wheelViewRight = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogChooseTimeEnployBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362294;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362294));
        if (v4_1 != null) {
            v0_0 = 2131364584;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364584));
            if (v5_0 != null) {
                v0_0 = 2131364624;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364624));
                if (v6_1 != null) {
                    v0_0 = 2131365118;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365118));
                    if (v7_1 != null) {
                        v0_0 = 2131366050;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                        if (v8_1 != null) {
                            v0_0 = 2131366389;
                            com.contrarywind.view.WheelView v9_1 = ((com.contrarywind.view.WheelView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366389));
                            if (v9_1 != null) {
                                v0_0 = 2131366391;
                                com.contrarywind.view.WheelView v10_1 = ((com.contrarywind.view.WheelView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366391));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.DialogChooseTimeEnployBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogChooseTimeEnployBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogChooseTimeEnployBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogChooseTimeEnployBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogChooseTimeEnployBinding v2_1 = p2.inflate(2131559097, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogChooseTimeEnployBinding.bind(v2_1);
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
