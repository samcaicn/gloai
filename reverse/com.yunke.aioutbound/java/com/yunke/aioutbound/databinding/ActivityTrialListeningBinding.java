package com.yunke.aioutbound.databinding;
public final class ActivityTrialListeningBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibStart;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvDownload;
    public final android.widget.TextView tvRegenerate;
    public final android.widget.TextView tvTime;
    public final com.yunke.aioutbound.view.VoiceButton vbRecord;

    private ActivityTrialListeningBinding(android.widget.FrameLayout p1, android.widget.ImageButton p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, com.yunke.aioutbound.view.VoiceButton p6)
    {
        this.rootView = p1;
        this.ibStart = p2;
        this.tvDownload = p3;
        this.tvRegenerate = p4;
        this.tvTime = p5;
        this.vbRecord = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityTrialListeningBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.ibStart;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.tvDownload;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvRegenerate;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvTime;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.vbRecord;
                        com.yunke.aioutbound.view.VoiceButton v8_1 = ((com.yunke.aioutbound.view.VoiceButton) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityTrialListeningBinding(((android.widget.FrameLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityTrialListeningBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityTrialListeningBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityTrialListeningBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityTrialListeningBinding v2_1 = p2.inflate(ap3.activity_trial_listening, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityTrialListeningBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
