package com.yunke.helper.ui.databinding;
public final class DialogChooseRecordStyleOrStatusBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvTitle;
    public final com.contrarywind.view.WheelView wheelViewLeft;

    private DialogChooseRecordStyleOrStatusBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4, android.widget.TextView p5, com.contrarywind.view.WheelView p6)
    {
        this.rootView = p1;
        this.clClose = p2;
        this.slCancel = p3;
        this.slOk = p4;
        this.tvTitle = p5;
        this.wheelViewLeft = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogChooseRecordStyleOrStatusBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362294;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362294));
        if (v4_1 != null) {
            v0_0 = 2131364584;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364584));
            if (v5_0 != null) {
                v0_0 = 2131364624;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364624));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366050));
                    if (v7_1 != null) {
                        v0_0 = 2131366389;
                        com.contrarywind.view.WheelView v8_1 = ((com.contrarywind.view.WheelView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366389));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.DialogChooseRecordStyleOrStatusBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogChooseRecordStyleOrStatusBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogChooseRecordStyleOrStatusBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogChooseRecordStyleOrStatusBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogChooseRecordStyleOrStatusBinding v2_1 = p2.inflate(2131559095, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogChooseRecordStyleOrStatusBinding.bind(v2_1);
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
