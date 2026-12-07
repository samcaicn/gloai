package com.yunke.home.databinding;
public final class ActivityTrialListeningBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibStart;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvRegenerate;
    public final android.widget.TextView tvTime;
    public final com.yunke.home.view.VoiceRecordButton vbRecord;

    private ActivityTrialListeningBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, com.hjq.bar.TitleBar p3, android.widget.TextView p4, android.widget.TextView p5, com.yunke.home.view.VoiceRecordButton p6)
    {
        this.rootView = p1;
        this.ibStart = p2;
        this.titleBar = p3;
        this.tvRegenerate = p4;
        this.tvTime = p5;
        this.vbRecord = p6;
        return;
    }

    public static com.yunke.home.databinding.ActivityTrialListeningBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.ibStart;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.titleBar;
            com.hjq.bar.TitleBar v5_0 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tvRegenerate;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvTime;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.vbRecord;
                        com.yunke.home.view.VoiceRecordButton v8_1 = ((com.yunke.home.view.VoiceRecordButton) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.ActivityTrialListeningBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ActivityTrialListeningBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityTrialListeningBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityTrialListeningBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityTrialListeningBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_trial_listening, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityTrialListeningBinding.bind(v2_1);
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
