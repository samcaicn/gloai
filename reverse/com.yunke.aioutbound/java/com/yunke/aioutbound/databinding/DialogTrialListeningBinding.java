package com.yunke.aioutbound.databinding;
public final class DialogTrialListeningBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageButton ibClose;
    public final android.widget.ImageButton ibStart;
    public final android.widget.ImageButton ibUpload;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvTime;
    public final android.widget.TextView tvTitle;
    public final com.yunke.aioutbound.view.VoiceButton vbRecord;

    private DialogTrialListeningBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.ImageButton p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.TextView p7, android.widget.TextView p8, com.yunke.aioutbound.view.VoiceButton p9)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.ibClose = p3;
        this.ibStart = p4;
        this.ibUpload = p5;
        this.rootView = p6;
        this.tvTime = p7;
        this.tvTitle = p8;
        this.vbRecord = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogTrialListeningBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.ibClose;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.ibStart;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.ibUpload;
                    android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTime;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvTitle;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v10_1 != null) {
                                v0_0 = jo3.vbRecord;
                                com.yunke.aioutbound.view.VoiceButton v11_1 = ((com.yunke.aioutbound.view.VoiceButton) ww4.a(v0_0, p12));
                                if (v11_1 != null) {
                                    return new com.yunke.aioutbound.databinding.DialogTrialListeningBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, ((androidx.constraintlayout.widget.ConstraintLayout) p12), v9_1, v10_1, v11_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogTrialListeningBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogTrialListeningBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogTrialListeningBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogTrialListeningBinding v2_1 = p2.inflate(ap3.dialog_trial_listening, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogTrialListeningBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
