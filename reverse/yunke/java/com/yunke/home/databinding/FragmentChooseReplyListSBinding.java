package com.yunke.home.databinding;
public final class FragmentChooseReplyListSBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivAddGroupArrow;
    public final android.widget.ImageView ivGif;
    public final net.lucode.hackware.magicindicator.MagicIndicator magicIndicator;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddGroupTips;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentChooseReplyListSBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, android.widget.ImageView p3, net.lucode.hackware.magicindicator.MagicIndicator p4, androidx.constraintlayout.widget.ConstraintLayout p5, com.hjq.bar.TitleBar p6, android.widget.TextView p7, androidx.viewpager2.widget.ViewPager2 p8)
    {
        this.rootView = p1;
        this.ivAddGroupArrow = p2;
        this.ivGif = p3;
        this.magicIndicator = p4;
        this.root = p5;
        this.titleBar = p6;
        this.tvAddGroupTips = p7;
        this.vp = p8;
        return;
    }

    public static com.yunke.home.databinding.FragmentChooseReplyListSBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.ivAddGroupArrow;
        androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_gif;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.magic_indicator;
                net.lucode.hackware.magicindicator.MagicIndicator v6_1 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.title_bar;
                    com.hjq.bar.TitleBar v8_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvAddGroupTips;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v9_1 != null) {
                            v0_0 = com.yunke.home.R$id.vp;
                            androidx.viewpager2.widget.ViewPager2 v10_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v10_1 != null) {
                                return new com.yunke.home.databinding.FragmentChooseReplyListSBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p11), v8_1, v9_1, v10_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentChooseReplyListSBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChooseReplyListSBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChooseReplyListSBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChooseReplyListSBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_reply_list_s, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChooseReplyListSBinding.bind(v2_1);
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
