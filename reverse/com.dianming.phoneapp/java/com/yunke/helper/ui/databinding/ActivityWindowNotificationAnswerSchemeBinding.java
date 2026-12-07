package com.yunke.helper.ui.databinding;
public final class ActivityWindowNotificationAnswerSchemeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTab;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvTabLeft;
    public final android.widget.TextView tvTabRight;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private ActivityWindowNotificationAnswerSchemeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.view.TitlebarUI p3, android.widget.TextView p4, android.widget.TextView p5, androidx.viewpager2.widget.ViewPager2 p6)
    {
        this.rootView = p1;
        this.clTab = p2;
        this.titleBar = p3;
        this.tvTabLeft = p4;
        this.tvTabRight = p5;
        this.vp = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362661;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362661));
        if (v4_1 != null) {
            v0_0 = 2131364887;
            com.yunke.view.TitlebarUI v5_0 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364887));
            if (v5_0 != null) {
                v0_0 = 2131365961;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365961));
                if (v6_1 != null) {
                    v0_0 = 2131365962;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365962));
                    if (v7_1 != null) {
                        v0_0 = 2131366362;
                        androidx.viewpager2.widget.ViewPager2 v8_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366362));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding v2_1 = p2.inflate(2131558709, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding.bind(v2_1);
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
