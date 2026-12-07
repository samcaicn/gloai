package com.yunke.aioutbound.databinding;
public final class ActivityDoubaoRecordSoundBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCallRecord;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvListener;
    public final android.widget.TextView tvRecord;
    public final android.widget.TextView tvTips;
    public final android.widget.TextView tvUploadFile;

    private ActivityDoubaoRecordSoundBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.tvCallRecord = p2;
        this.tvContent = p3;
        this.tvListener = p4;
        this.tvRecord = p5;
        this.tvTips = p6;
        this.tvUploadFile = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.tvCallRecord;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.tvContent;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.tvListener;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvRecord;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTips;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvUploadFile;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding v2_1 = p2.inflate(ap3.activity_doubao_record_sound, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding.bind(v2_1);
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
