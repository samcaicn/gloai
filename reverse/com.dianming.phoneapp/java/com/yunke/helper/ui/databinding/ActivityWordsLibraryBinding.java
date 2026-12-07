package com.yunke.helper.ui.databinding;
public final class ActivityWordsLibraryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clSearch;
    public final net.lucode.hackware.magicindicator.MagicIndicator miMsgKeyword;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titbar;
    public final androidx.viewpager2.widget.ViewPager2 vpMsgKeyword;

    private ActivityWordsLibraryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, net.lucode.hackware.magicindicator.MagicIndicator p3, com.hjq.bar.TitleBar p4, androidx.viewpager2.widget.ViewPager2 p5)
    {
        this.rootView = p1;
        this.clSearch = p2;
        this.miMsgKeyword = p3;
        this.titbar = p4;
        this.vpMsgKeyword = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362604;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362604));
        if (v4_1 != null) {
            v0_0 = 2131364098;
            net.lucode.hackware.magicindicator.MagicIndicator v5_0 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364098));
            if (v5_0 != null) {
                v0_0 = 2131364880;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364880));
                if (v6_1 != null) {
                    v0_0 = 2131366369;
                    androidx.viewpager2.widget.ViewPager2 v7_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366369));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding v2_1 = p2.inflate(2131558714, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding.bind(v2_1);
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
