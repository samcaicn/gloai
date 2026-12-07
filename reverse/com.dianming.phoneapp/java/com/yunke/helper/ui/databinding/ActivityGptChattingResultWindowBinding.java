package com.yunke.helper.ui.databinding;
public final class ActivityGptChattingResultWindowBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clData;
    public final androidx.constraintlayout.widget.ConstraintLayout clEdit;
    public final android.widget.EditText edit;
    public final android.widget.ImageView ivHistory;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.recyclerview.widget.RecyclerView rvQuestion;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvInhibit;
    public final android.widget.TextView tvSend;
    public final android.view.View viewButtonLine;

    private ActivityGptChattingResultWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.EditText p5, android.widget.ImageView p6, androidx.recyclerview.widget.RecyclerView p7, androidx.recyclerview.widget.RecyclerView p8, com.hjq.bar.TitleBar p9, android.widget.TextView p10, android.widget.TextView p11, android.view.View p12)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clData = p3;
        this.clEdit = p4;
        this.edit = p5;
        this.ivHistory = p6;
        this.rv = p7;
        this.rvQuestion = p8;
        this.titleBar = p9;
        this.tvInhibit = p10;
        this.tvSend = p11;
        this.viewButtonLine = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362270;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362270));
        if (v4_1 != null) {
            v0_0 = 2131362340;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362340));
            if (v5_0 != null) {
                v0_0 = 2131362365;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362365));
                if (v6_1 != null) {
                    v0_0 = 2131362946;
                    android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362946));
                    if (v7_1 != null) {
                        v0_0 = 2131363580;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363580));
                        if (v8_1 != null) {
                            v0_0 = 2131364389;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364389));
                            if (v9_1 != null) {
                                v0_0 = 2131364424;
                                androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364424));
                                if (v10_1 != null) {
                                    v0_0 = 2131364887;
                                    com.hjq.bar.TitleBar v11_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364887));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365413;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365413));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365843;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365843));
                                            if (v13_1 != null) {
                                                v0_0 = 2131366300;
                                                android.view.View v14 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131366300);
                                                if (v14 != null) {
                                                    return new com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding v2_1 = p2.inflate(2131558561, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding.bind(v2_1);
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
