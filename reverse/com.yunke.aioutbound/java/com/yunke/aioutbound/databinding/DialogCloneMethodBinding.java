package com.yunke.aioutbound.databinding;
public final class DialogCloneMethodBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCallRecord;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvRecord;
    public final android.widget.TextView tvRemaining;
    public final android.widget.TextView tvTips;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvUpload;

    private DialogCloneMethodBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.tvCallRecord = p3;
        this.tvCancel = p4;
        this.tvRecord = p5;
        this.tvRemaining = p6;
        this.tvTips = p7;
        this.tvTitle = p8;
        this.tvUpload = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogCloneMethodBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.tvCallRecord;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.tvCancel;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.tvRecord;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvRemaining;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvTips;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvTitle;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvUpload;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.DialogCloneMethodBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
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

    public static com.yunke.aioutbound.databinding.DialogCloneMethodBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogCloneMethodBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogCloneMethodBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogCloneMethodBinding v2_1 = p2.inflate(ap3.dialog_clone_method, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogCloneMethodBinding.bind(v2_1);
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
