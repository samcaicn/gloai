package com.yunke.home.databinding;
public final class LayoutLiveGreenSelectBackgroundBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout btnNext;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvBackgroundImage;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvLocalBackgroundVideo;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvRemoteBackgroundVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private LayoutLiveGreenSelectBackgroundBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.home.view.ChooseMaterialEnterView p3, com.yunke.home.view.ChooseMaterialEnterView p4, com.yunke.home.view.ChooseMaterialEnterView p5)
    {
        this.rootView = p1;
        this.btnNext = p2;
        this.cmvBackgroundImage = p3;
        this.cmvLocalBackgroundVideo = p4;
        this.cmvRemoteBackgroundVideo = p5;
        return;
    }

    public static com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.btnNext;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cmvBackgroundImage;
            com.yunke.home.view.ChooseMaterialEnterView v5_0 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.cmvLocalBackgroundVideo;
                com.yunke.home.view.ChooseMaterialEnterView v6_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.cmvRemoteBackgroundVideo;
                    com.yunke.home.view.ChooseMaterialEnterView v7_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_live_green_select_background, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutLiveGreenSelectBackgroundBinding.bind(v2_1);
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
