package com.yunke.aioutbound.databinding;
public final class DialogVersionBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btCancel;
    public final android.widget.Button btConfirm;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.LinearLayout layoutVersion;
    public final android.view.View line;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvIgnoreVersion;
    public final android.widget.TextView tvTips;
    public final android.widget.TextView tvVersionArrow;
    public final android.widget.TextView tvVersionNew;
    public final android.widget.TextView tvVersionOld;

    private DialogVersionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.Button p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.LinearLayout p5, android.view.View p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView_ = p1;
        this.btCancel = p2;
        this.btConfirm = p3;
        this.contentLayout = p4;
        this.layoutVersion = p5;
        this.line = p6;
        this.rootView = p7;
        this.tvContent = p8;
        this.tvIgnoreVersion = p9;
        this.tvTips = p10;
        this.tvVersionArrow = p11;
        this.tvVersionNew = p12;
        this.tvVersionOld = p13;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogVersionBinding bind(android.view.View p17)
    {
        int v1_0 = jo3.btCancel;
        android.widget.Button v5_1 = ((android.widget.Button) ww4.a(v1_0, p17));
        if (v5_1 != null) {
            v1_0 = jo3.btConfirm;
            android.widget.Button v6_1 = ((android.widget.Button) ww4.a(v1_0, p17));
            if (v6_1 != null) {
                v1_0 = jo3.contentLayout;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p17));
                if (v7_1 != null) {
                    v1_0 = jo3.layoutVersion;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p17));
                    if (v8_1 != null) {
                        v1_0 = jo3.line;
                        android.view.View v9 = ww4.a(v1_0, p17);
                        if (v9 != null) {
                            v1_0 = jo3.tvContent;
                            android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                            if (v11_1 != null) {
                                v1_0 = jo3.tvIgnoreVersion;
                                android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                if (v12_1 != null) {
                                    v1_0 = jo3.tvTips;
                                    android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                    if (v13_1 != null) {
                                        v1_0 = jo3.tvVersionArrow;
                                        android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                        if (v14_1 != null) {
                                            v1_0 = jo3.tvVersionNew;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                            if (v15_1 != null) {
                                                v1_0 = jo3.tvVersionOld;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                if (v16_1 != null) {
                                                    return new com.yunke.aioutbound.databinding.DialogVersionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9, ((androidx.constraintlayout.widget.ConstraintLayout) p17), v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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

    public static com.yunke.aioutbound.databinding.DialogVersionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogVersionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogVersionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogVersionBinding v2_1 = p2.inflate(ap3.dialog_version, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogVersionBinding.bind(v2_1);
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
