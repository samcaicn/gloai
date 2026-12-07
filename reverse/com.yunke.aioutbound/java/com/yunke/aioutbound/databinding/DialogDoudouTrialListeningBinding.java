package com.yunke.aioutbound.databinding;
public final class DialogDoudouTrialListeningBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.EditText etName;
    public final android.widget.EditText etRemark;
    public final android.widget.ImageButton ibClose;
    public final android.widget.ImageButton ibStart;
    public final android.widget.ImageButton ibUpload;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvListener;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvTime;
    public final android.widget.TextView tvTitle;
    public final com.yunke.aioutbound.view.VoiceButton vbRecord;

    private DialogDoudouTrialListeningBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.EditText p3, android.widget.EditText p4, android.widget.ImageButton p5, android.widget.ImageButton p6, android.widget.ImageButton p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, com.yunke.aioutbound.view.VoiceButton p14)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.etName = p3;
        this.etRemark = p4;
        this.ibClose = p5;
        this.ibStart = p6;
        this.ibUpload = p7;
        this.rootView = p8;
        this.tvListener = p9;
        this.tvName = p10;
        this.tvRemark = p11;
        this.tvTime = p12;
        this.tvTitle = p13;
        this.vbRecord = p14;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding bind(android.view.View p18)
    {
        int v1_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p18));
        if (v5_1 != null) {
            v1_0 = jo3.etName;
            android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v1_0, p18));
            if (v6_1 != null) {
                v1_0 = jo3.etRemark;
                android.widget.EditText v7_1 = ((android.widget.EditText) ww4.a(v1_0, p18));
                if (v7_1 != null) {
                    v1_0 = jo3.ibClose;
                    android.widget.ImageButton v8_1 = ((android.widget.ImageButton) ww4.a(v1_0, p18));
                    if (v8_1 != null) {
                        v1_0 = jo3.ibStart;
                        android.widget.ImageButton v9_1 = ((android.widget.ImageButton) ww4.a(v1_0, p18));
                        if (v9_1 != null) {
                            v1_0 = jo3.ibUpload;
                            android.widget.ImageButton v10_1 = ((android.widget.ImageButton) ww4.a(v1_0, p18));
                            if (v10_1 != null) {
                                v1_0 = jo3.tvListener;
                                android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                if (v12_1 != null) {
                                    v1_0 = jo3.tvName;
                                    android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                    if (v13_1 != null) {
                                        v1_0 = jo3.tvRemark;
                                        android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                        if (v14_1 != null) {
                                            v1_0 = jo3.tvTime;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                            if (v15_1 != null) {
                                                v1_0 = jo3.tvTitle;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                if (v16_1 != null) {
                                                    v1_0 = jo3.vbRecord;
                                                    com.yunke.aioutbound.view.VoiceButton v17_1 = ((com.yunke.aioutbound.view.VoiceButton) ww4.a(v1_0, p18));
                                                    if (v17_1 != null) {
                                                        return new com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, ((androidx.constraintlayout.widget.ConstraintLayout) p18), v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        mv4.b("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding v2_1 = p2.inflate(ap3.dialog_doudou_trial_listening, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding.bind(v2_1);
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
