package com.yunke.helper.ui.databinding;
public final class ActivityMoneyLogBinding implements androidx.viewbinding.ViewBinding {
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;
    public final androidx.viewpager.widget.ViewPager vpMoneyLog;

    private ActivityMoneyLogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, net.lucode.hackware.magicindicator.MagicIndicator p2, com.yunke.view.TitlebarUI p3, androidx.viewpager.widget.ViewPager p4)
    {
        this.rootView = p1;
        this.magicIndicator = p2;
        this.titlebar = p3;
        this.vpMoneyLog = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityMoneyLogBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ActivityMoneyLogBinding v0_0 = 2131364063;
        String v1_2 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364063));
        if (v1_2 != null) {
            v0_0 = 2131364893;
            com.yunke.view.TitlebarUI v2_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364893));
            if (v2_1 != null) {
                v0_0 = 2131366367;
                androidx.viewpager.widget.ViewPager v3_1 = ((androidx.viewpager.widget.ViewPager) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366367));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ActivityMoneyLogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityMoneyLogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityMoneyLogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityMoneyLogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityMoneyLogBinding v2_1 = p2.inflate(2131558611, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityMoneyLogBinding.bind(v2_1);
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
