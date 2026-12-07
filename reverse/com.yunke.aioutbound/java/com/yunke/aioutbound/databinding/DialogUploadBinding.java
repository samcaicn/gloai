package com.yunke.aioutbound.databinding;
public final class DialogUploadBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btCancel;
    public final android.widget.TextView btRetry;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.view.View divider;
    public final androidx.constraintlayout.widget.Group groupError;
    public final androidx.constraintlayout.widget.Group groupProgress;
    public final android.widget.SeekBar progressBar;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvCurrentFile;
    public final android.widget.TextView tvErrorFile;
    public final android.widget.TextView tvErrorMsg;
    public final android.widget.TextView tvErrorTitle;
    public final android.widget.TextView tvProgressCount;
    public final android.widget.TextView tvTips;

    private DialogUploadBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.view.View p5, androidx.constraintlayout.widget.Group p6, androidx.constraintlayout.widget.Group p7, android.widget.SeekBar p8, androidx.constraintlayout.widget.ConstraintLayout p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView_ = p1;
        this.btCancel = p2;
        this.btRetry = p3;
        this.contentLayout = p4;
        this.divider = p5;
        this.groupError = p6;
        this.groupProgress = p7;
        this.progressBar = p8;
        this.rootView = p9;
        this.tvCurrentFile = p10;
        this.tvErrorFile = p11;
        this.tvErrorMsg = p12;
        this.tvErrorTitle = p13;
        this.tvProgressCount = p14;
        this.tvTips = p15;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogUploadBinding bind(android.view.View p19)
    {
        int v1_0 = jo3.btCancel;
        android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
        if (v5_1 != null) {
            v1_0 = jo3.btRetry;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
            if (v6_1 != null) {
                v1_0 = jo3.contentLayout;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p19));
                if (v7_1 != null) {
                    v1_0 = jo3.divider;
                    android.view.View v8 = ww4.a(v1_0, p19);
                    if (v8 != null) {
                        v1_0 = jo3.groupError;
                        androidx.constraintlayout.widget.Group v9_1 = ((androidx.constraintlayout.widget.Group) ww4.a(v1_0, p19));
                        if (v9_1 != null) {
                            v1_0 = jo3.groupProgress;
                            androidx.constraintlayout.widget.Group v10_1 = ((androidx.constraintlayout.widget.Group) ww4.a(v1_0, p19));
                            if (v10_1 != null) {
                                v1_0 = jo3.progressBar;
                                android.widget.SeekBar v11_1 = ((android.widget.SeekBar) ww4.a(v1_0, p19));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvCurrentFile;
                                    android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                    if (v13_1 != null) {
                                        v1_0 = jo3.tvErrorFile;
                                        android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                        if (v14_1 != null) {
                                            v1_0 = jo3.tvErrorMsg;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                            if (v15_1 != null) {
                                                v1_0 = jo3.tvErrorTitle;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                if (v16_1 != null) {
                                                    v1_0 = jo3.tvProgressCount;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                    if (v17_1 != null) {
                                                        v1_0 = jo3.tvTips;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                        if (v18_1 != null) {
                                                            return new com.yunke.aioutbound.databinding.DialogUploadBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8, v9_1, v10_1, v11_1, ((androidx.constraintlayout.widget.ConstraintLayout) p19), v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
        }
        mv4.b("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogUploadBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogUploadBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogUploadBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogUploadBinding v2_1 = p2.inflate(ap3.dialog_upload, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogUploadBinding.bind(v2_1);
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
