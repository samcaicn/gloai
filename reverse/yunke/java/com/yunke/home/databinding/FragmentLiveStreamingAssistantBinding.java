package com.yunke.home.databinding;
public final class FragmentLiveStreamingAssistantBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clDigital;
    public final androidx.constraintlayout.widget.ConstraintLayout clMaterial;
    private final androidx.core.widget.NestedScrollView rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMaterial;
    public final androidx.appcompat.widget.LinearLayoutCompat slDigitalVideo;
    public final android.widget.TextView tvDigitalPersonLabel;
    public final android.widget.TextView tvDigitalSubTitle;
    public final android.widget.TextView tvDigitalTitle;
    public final android.widget.TextView tvMaterialSubTitle;
    public final android.widget.TextView tvMaterialTitle;
    public final android.widget.TextView tvTitleText;
    public final android.widget.TextView tvTitleTextHint;

    private FragmentLiveStreamingAssistantBinding(androidx.core.widget.NestedScrollView p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, androidx.appcompat.widget.LinearLayoutCompat p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.clDigital = p2;
        this.clMaterial = p3;
        this.rvMaterial = p4;
        this.slDigitalVideo = p5;
        this.tvDigitalPersonLabel = p6;
        this.tvDigitalSubTitle = p7;
        this.tvDigitalTitle = p8;
        this.tvMaterialSubTitle = p9;
        this.tvMaterialTitle = p10;
        this.tvTitleText = p11;
        this.tvTitleTextHint = p12;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.home.R$id.clDigital;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.clMaterial;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.rvMaterial;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.slDigitalVideo;
                    androidx.appcompat.widget.LinearLayoutCompat v7_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvDigitalPersonLabel;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvDigitalSubTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvDigitalTitle;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvMaterialSubTitle;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tvMaterialTitle;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_title_text;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.home.R$id.tv_title_text_hint;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    return new com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding(((androidx.core.widget.NestedScrollView) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_streaming_assistant, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
