package com.yunke.home.databinding;
public final class ActivityRecordSoundBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvListener;
    public final android.widget.TextView tvRecord;
    public final android.widget.TextView tvTips;
    public final android.widget.TextView tvUploadFile;

    private ActivityRecordSoundBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.hjq.bar.TitleBar p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.titleBar = p2;
        this.tvContent = p3;
        this.tvListener = p4;
        this.tvRecord = p5;
        this.tvTips = p6;
        this.tvUploadFile = p7;
        return;
    }

    public static com.yunke.home.databinding.ActivityRecordSoundBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.title_bar;
        com.hjq.bar.TitleBar v4_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.tvContent;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tvListener;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvRecord;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvTips;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvUploadFile;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ActivityRecordSoundBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ActivityRecordSoundBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityRecordSoundBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityRecordSoundBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityRecordSoundBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_record_sound, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityRecordSoundBinding.bind(v2_1);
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
