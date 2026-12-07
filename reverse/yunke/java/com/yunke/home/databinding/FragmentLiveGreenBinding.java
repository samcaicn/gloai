package com.yunke.home.databinding;
public final class FragmentLiveGreenBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatTextView btnBack;
    public final android.view.View displayBackgroundView;
    public final com.lansosdk.box.LSOLayerDisplayView displayView;
    public final androidx.appcompat.widget.AppCompatImageView ivBackground;
    public final com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding layoutSelectBackground;
    public final com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding layoutSelectVideo;
    public final com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding layoutStartLive;
    public final androidx.appcompat.widget.LinearLayoutCompat llDragTips;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.home.view.YKLayerTouchView touchView;

    private FragmentLiveGreenBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatTextView p2, android.view.View p3, com.lansosdk.box.LSOLayerDisplayView p4, androidx.appcompat.widget.AppCompatImageView p5, com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding p6, com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding p7, com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding p8, androidx.appcompat.widget.LinearLayoutCompat p9, com.yunke.home.view.YKLayerTouchView p10)
    {
        this.rootView = p1;
        this.btnBack = p2;
        this.displayBackgroundView = p3;
        this.displayView = p4;
        this.ivBackground = p5;
        this.layoutSelectBackground = p6;
        this.layoutSelectVideo = p7;
        this.layoutStartLive = p8;
        this.llDragTips = p9;
        this.touchView = p10;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveGreenBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.btnBack;
        androidx.appcompat.widget.AppCompatTextView v4_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.displayBackgroundView;
            android.view.View v5 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
            if (v5 != null) {
                v0_0 = com.yunke.home.R$id.displayView;
                com.lansosdk.box.LSOLayerDisplayView v6_1 = ((com.lansosdk.box.LSOLayerDisplayView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.ivBackground;
                    androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.layoutSelectBackground;
                        android.view.View v1_3 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                        if (v1_3 != null) {
                            com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding v8 = com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding.bind(v1_3);
                            v0_0 = com.yunke.home.R$id.layoutSelectVideo;
                            android.view.View v1_4 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                            if (v1_4 != null) {
                                com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding v9 = com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding.bind(v1_4);
                                v0_0 = com.yunke.home.R$id.layoutStartLive;
                                android.view.View v1_5 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                                if (v1_5 != null) {
                                    com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding v10 = com.yunke.home.databinding.LayoutLiveGreenStartLiveBinding.bind(v1_5);
                                    v0_0 = com.yunke.home.R$id.llDragTips;
                                    androidx.appcompat.widget.LinearLayoutCompat v11_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.touchView;
                                        com.yunke.home.view.YKLayerTouchView v12_1 = ((com.yunke.home.view.YKLayerTouchView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.home.databinding.FragmentLiveGreenBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5, v6_1, v7_1, v8, v9, v10, v11_1, v12_1);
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

    public static com.yunke.home.databinding.FragmentLiveGreenBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveGreenBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveGreenBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveGreenBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_green, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveGreenBinding.bind(v2_1);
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
