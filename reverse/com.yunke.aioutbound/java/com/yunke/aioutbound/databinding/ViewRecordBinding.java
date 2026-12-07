package com.yunke.aioutbound.databinding;
public final class ViewRecordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibCancel;
    public final android.widget.ImageButton ibConfirm;
    public final android.widget.ImageButton ibStart;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvErrorTips;
    public final android.widget.TextView tvTime;
    public final com.yunke.aioutbound.view.VoiceButton vbRecord;

    private ViewRecordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.TextView p5, android.widget.TextView p6, com.yunke.aioutbound.view.VoiceButton p7)
    {
        this.rootView = p1;
        this.ibCancel = p2;
        this.ibConfirm = p3;
        this.ibStart = p4;
        this.tvErrorTips = p5;
        this.tvTime = p6;
        this.vbRecord = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewRecordBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.ibCancel;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.ibConfirm;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.ibStart;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvErrorTips;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTime;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.vbRecord;
                            com.yunke.aioutbound.view.VoiceButton v9_1 = ((com.yunke.aioutbound.view.VoiceButton) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ViewRecordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewRecordBinding v2_1 = p2.inflate(ap3.view_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewRecordBinding.bind(v2_1);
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
