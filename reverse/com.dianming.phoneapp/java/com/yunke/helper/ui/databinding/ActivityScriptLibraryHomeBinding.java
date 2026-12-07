package com.yunke.helper.ui.databinding;
public final class ActivityScriptLibraryHomeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMore;
    public final androidx.constraintlayout.widget.ConstraintLayout clSearch;
    public final android.widget.EditText editSearch;
    public final android.widget.ImageView ivMore;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.lihang.ShadowLayout slSearch;
    public final com.hjq.bar.TitleBar titleBar;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private ActivityScriptLibraryHomeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.ImageView p5, net.lucode.hackware.magicindicator.MagicIndicator p6, androidx.recyclerview.widget.RecyclerView p7, com.lihang.ShadowLayout p8, com.hjq.bar.TitleBar p9, androidx.viewpager2.widget.ViewPager2 p10)
    {
        this.rootView = p1;
        this.clMore = p2;
        this.clSearch = p3;
        this.editSearch = p4;
        this.ivMore = p5;
        this.magicIndicator = p6;
        this.rv = p7;
        this.slSearch = p8;
        this.titleBar = p9;
        this.vp = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362500;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362500));
        if (v4_1 != null) {
            v0_0 = 2131362604;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362604));
            if (v5_0 != null) {
                v0_0 = 2131362987;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362987));
                if (v6_1 != null) {
                    v0_0 = 2131363642;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363642));
                    if (v7_1 != null) {
                        v0_0 = 2131364063;
                        net.lucode.hackware.magicindicator.MagicIndicator v8_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364063));
                        if (v8_1 != null) {
                            v0_0 = 2131364389;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364389));
                            if (v9_1 != null) {
                                v0_0 = 2131364640;
                                com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364640));
                                if (v10_1 != null) {
                                    v0_0 = 2131364887;
                                    com.hjq.bar.TitleBar v11_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364887));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366362;
                                        androidx.viewpager2.widget.ViewPager2 v12_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366362));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding v2_1 = p2.inflate(2131558654, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding.bind(v2_1);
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
