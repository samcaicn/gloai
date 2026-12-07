package com.yunke.aioutbound.databinding;
public final class DialogCloneRecordBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageButton ibCancel;
    public final android.widget.ImageButton ibConfirm;
    public final android.widget.ImageButton ibStart;
    public final android.widget.FrameLayout rootView;
    private final android.widget.FrameLayout rootView_;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvErrorTips;
    public final android.widget.TextView tvTime;
    public final android.widget.TextView tvTitle;

    private DialogCloneRecordBinding(android.widget.FrameLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.ImageButton p5, android.widget.FrameLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.ibCancel = p3;
        this.ibConfirm = p4;
        this.ibStart = p5;
        this.rootView = p6;
        this.tvContent = p7;
        this.tvDesc = p8;
        this.tvErrorTips = p9;
        this.tvTime = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogCloneRecordBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.ibCancel;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.ibConfirm;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.ibStart;
                    android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvContent;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvDesc;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                            if (v10_1 != null) {
                                v0_0 = jo3.tvErrorTips;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                if (v11_1 != null) {
                                    v0_0 = jo3.tvTime;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                    if (v12_1 != null) {
                                        v0_0 = jo3.tvTitle;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                        if (v13_1 != null) {
                                            return new com.yunke.aioutbound.databinding.DialogCloneRecordBinding(((android.widget.FrameLayout) p14), v4_1, v5_0, v6_1, v7_1, ((android.widget.FrameLayout) p14), v9_1, v10_1, v11_1, v12_1, v13_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogCloneRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogCloneRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogCloneRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogCloneRecordBinding v2_1 = p2.inflate(ap3.dialog_clone_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogCloneRecordBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView_;
    }
}
