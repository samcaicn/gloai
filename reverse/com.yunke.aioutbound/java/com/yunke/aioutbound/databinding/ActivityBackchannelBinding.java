package com.yunke.aioutbound.databinding;
public final class ActivityBackchannelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout auditionGroup;
    public final androidx.recyclerview.widget.RecyclerView endRv;
    public final android.widget.Switch mSwitch;
    public final androidx.recyclerview.widget.RecyclerView midRv;
    public final android.widget.ProgressBar pbGenerating;
    private final android.widget.ScrollView rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout sourceCard;
    public final android.widget.TextView tvAuditionHint;
    public final android.widget.TextView tvEndGroup;
    public final android.widget.TextView tvMidGroup;
    public final android.widget.TextView tvRegenerate;
    public final android.widget.TextView tvSourceState;
    public final android.widget.TextView tvSourceTitle;
    public final android.widget.TextView tvSwitchDesc;
    public final android.widget.TextView tvSwitchTitle;

    private ActivityBackchannelBinding(android.widget.ScrollView p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.Switch p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.ProgressBar p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.auditionGroup = p2;
        this.endRv = p3;
        this.mSwitch = p4;
        this.midRv = p5;
        this.pbGenerating = p6;
        this.sourceCard = p7;
        this.tvAuditionHint = p8;
        this.tvEndGroup = p9;
        this.tvMidGroup = p10;
        this.tvRegenerate = p11;
        this.tvSourceState = p12;
        this.tvSourceTitle = p13;
        this.tvSwitchDesc = p14;
        this.tvSwitchTitle = p15;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityBackchannelBinding bind(android.view.View p19)
    {
        int v1_0 = jo3.auditionGroup;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p19));
        if (v5_1 != null) {
            v1_0 = jo3.endRv;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p19));
            if (v6_1 != null) {
                v1_0 = jo3.mSwitch;
                android.widget.Switch v7_1 = ((android.widget.Switch) ww4.a(v1_0, p19));
                if (v7_1 != null) {
                    v1_0 = jo3.midRv;
                    androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p19));
                    if (v8_1 != null) {
                        v1_0 = jo3.pbGenerating;
                        android.widget.ProgressBar v9_1 = ((android.widget.ProgressBar) ww4.a(v1_0, p19));
                        if (v9_1 != null) {
                            v1_0 = jo3.sourceCard;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p19));
                            if (v10_1 != null) {
                                v1_0 = jo3.tvAuditionHint;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvEndGroup;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvMidGroup;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvRegenerate;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvSourceState;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvSourceTitle;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tvSwitchDesc;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tvSwitchTitle;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.aioutbound.databinding.ActivityBackchannelBinding(((android.widget.ScrollView) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityBackchannelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityBackchannelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityBackchannelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityBackchannelBinding v2_1 = p2.inflate(ap3.activity_backchannel, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityBackchannelBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.ScrollView getRoot()
    {
        return this.rootView;
    }
}
