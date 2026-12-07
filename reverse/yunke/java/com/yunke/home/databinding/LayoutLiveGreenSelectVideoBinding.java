package com.yunke.home.databinding;
public final class LayoutLiveGreenSelectVideoBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnExitFullScreen;
    public final android.widget.TextView btnNext;
    public final android.widget.TextView btnPre;
    public final android.widget.TextView btnToggleMatting;
    public final androidx.appcompat.widget.LinearLayoutCompat clLayerToolbar;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvLocalGreenVideo;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvRemoteGreenVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.view.View top;

    private LayoutLiveGreenSelectVideoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, androidx.appcompat.widget.LinearLayoutCompat p6, com.yunke.home.view.ChooseMaterialEnterView p7, com.yunke.home.view.ChooseMaterialEnterView p8, android.view.View p9)
    {
        this.rootView = p1;
        this.btnExitFullScreen = p2;
        this.btnNext = p3;
        this.btnPre = p4;
        this.btnToggleMatting = p5;
        this.clLayerToolbar = p6;
        this.cmvLocalGreenVideo = p7;
        this.cmvRemoteGreenVideo = p8;
        this.top = p9;
        return;
    }

    public static com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.home.R$id.btnExitFullScreen;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.btnNext;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.btnPre;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.btnToggleMatting;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.clLayerToolbar;
                        androidx.appcompat.widget.LinearLayoutCompat v8_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.cmvLocalGreenVideo;
                            com.yunke.home.view.ChooseMaterialEnterView v9_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.cmvRemoteGreenVideo;
                                com.yunke.home.view.ChooseMaterialEnterView v10_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.top;
                                    android.view.View v11 = androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0);
                                    if (v11 != null) {
                                        return new com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_live_green_select_video, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutLiveGreenSelectVideoBinding.bind(v2_1);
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
