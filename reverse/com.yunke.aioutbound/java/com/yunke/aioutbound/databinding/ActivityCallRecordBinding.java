package com.yunke.aioutbound.databinding;
public final class ActivityCallRecordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibFastForward;
    public final android.widget.ImageButton ibOnSpeakerphone;
    public final android.widget.ImageButton ibPlay;
    public final android.widget.ImageButton ibReturnNow;
    public final android.widget.ImageView ivWeixin;
    public final android.widget.ImageView ivWorker;
    public final android.widget.SeekBar progressBarCustom;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvStartTime;
    public final android.widget.TextView tvSummary;
    public final android.widget.TextView tvUsage;

    private ActivityCallRecordBinding(android.widget.LinearLayout p1, android.widget.ImageButton p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.ImageButton p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.SeekBar p8, androidx.recyclerview.widget.RecyclerView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.ibFastForward = p2;
        this.ibOnSpeakerphone = p3;
        this.ibPlay = p4;
        this.ibReturnNow = p5;
        this.ivWeixin = p6;
        this.ivWorker = p7;
        this.progressBarCustom = p8;
        this.recyclerView = p9;
        this.tvEndTime = p10;
        this.tvStartTime = p11;
        this.tvSummary = p12;
        this.tvUsage = p13;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCallRecordBinding bind(android.view.View p17)
    {
        int v1_0 = jo3.ibFastForward;
        android.widget.ImageButton v5_1 = ((android.widget.ImageButton) ww4.a(v1_0, p17));
        if (v5_1 != null) {
            v1_0 = jo3.ibOnSpeakerphone;
            android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v1_0, p17));
            if (v6_1 != null) {
                v1_0 = jo3.ibPlay;
                android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v1_0, p17));
                if (v7_1 != null) {
                    v1_0 = jo3.ibReturnNow;
                    android.widget.ImageButton v8_1 = ((android.widget.ImageButton) ww4.a(v1_0, p17));
                    if (v8_1 != null) {
                        v1_0 = jo3.iv_weixin;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) ww4.a(v1_0, p17));
                        if (v9_1 != null) {
                            v1_0 = jo3.ivWorker;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) ww4.a(v1_0, p17));
                            if (v10_1 != null) {
                                v1_0 = jo3.progressBarCustom;
                                android.widget.SeekBar v11_1 = ((android.widget.SeekBar) ww4.a(v1_0, p17));
                                if (v11_1 != null) {
                                    v1_0 = jo3.recyclerView;
                                    androidx.recyclerview.widget.RecyclerView v12_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p17));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvEndTime;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvStartTime;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvSummary;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvUsage;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.aioutbound.databinding.ActivityCallRecordBinding(((android.widget.LinearLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        mv4.b("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCallRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCallRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCallRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCallRecordBinding v2_1 = p2.inflate(ap3.activity_call_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCallRecordBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
