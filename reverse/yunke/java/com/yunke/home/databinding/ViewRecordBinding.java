package com.yunke.home.databinding;
public final class ViewRecordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibCancel;
    public final android.widget.ImageButton ibConfirm;
    public final android.widget.ImageButton ibStart;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvErrorTips;
    public final android.widget.TextView tvTime;
    public final com.yunke.home.view.VoiceRecordButton vbRecord;

    private ViewRecordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.TextView p5, android.widget.TextView p6, com.yunke.home.view.VoiceRecordButton p7)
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

    public static com.yunke.home.databinding.ViewRecordBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.ibCancel;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ibConfirm;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ibStart;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvErrorTips;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvTime;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.vbRecord;
                            com.yunke.home.view.VoiceRecordButton v9_1 = ((com.yunke.home.view.VoiceRecordButton) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ViewRecordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ViewRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ViewRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ViewRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ViewRecordBinding v2_1 = p2.inflate(com.yunke.home.R$layout.view_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ViewRecordBinding.bind(v2_1);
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
