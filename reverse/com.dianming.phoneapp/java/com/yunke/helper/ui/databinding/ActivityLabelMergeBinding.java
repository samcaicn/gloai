package com.yunke.helper.ui.databinding;
public final class ActivityLabelMergeBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.ui.navigation.AppBarUi appbarUi;
    public final android.widget.Button btn;
    public final android.widget.EditText etCount;
    public final android.widget.EditText etTime;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvCountTitle;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvLabelTitle;
    public final android.widget.TextView tvMergeLabel;
    public final android.widget.TextView tvText;
    public final android.widget.TextView tvTimeTitle;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;
    public final android.view.View viewLine3;

    private ActivityLabelMergeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.helper.ui.navigation.AppBarUi p2, android.widget.Button p3, android.widget.EditText p4, android.widget.EditText p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.view.View p13, android.view.View p14, android.view.View p15)
    {
        this.rootView = p1;
        this.appbarUi = p2;
        this.btn = p3;
        this.etCount = p4;
        this.etTime = p5;
        this.titleBar = p6;
        this.tvCountTitle = p7;
        this.tvLabel = p8;
        this.tvLabelTitle = p9;
        this.tvMergeLabel = p10;
        this.tvText = p11;
        this.tvTimeTitle = p12;
        this.viewLine = p13;
        this.viewLine2 = p14;
        this.viewLine3 = p15;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityLabelMergeBinding bind(android.view.View p19)
    {
        int v1_0 = 2131361917;
        com.yunke.helper.ui.navigation.AppBarUi v5_1 = ((com.yunke.helper.ui.navigation.AppBarUi) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131361917));
        if (v5_1 != null) {
            v1_0 = 2131361952;
            android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131361952));
            if (v6_1 != null) {
                v1_0 = 2131363056;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363056));
                if (v7_1 != null) {
                    v1_0 = 2131363116;
                    android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363116));
                    if (v8_1 != null) {
                        v1_0 = 2131364887;
                        com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364887));
                        if (v9_1 != null) {
                            v1_0 = 2131365238;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365238));
                            if (v10_1 != null) {
                                v1_0 = 2131365446;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365446));
                                if (v11_1 != null) {
                                    v1_0 = 2131365456;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365456));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365516;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365516));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365996;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365996));
                                            if (v14_1 != null) {
                                                v1_0 = 2131366044;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366044));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366316;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366316);
                                                    if (v16 != null) {
                                                        v1_0 = 2131366324;
                                                        android.view.View v17 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366324);
                                                        if (v17 != null) {
                                                            v1_0 = 2131366325;
                                                            android.view.View v18 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366325);
                                                            if (v18 != null) {
                                                                return new com.yunke.helper.ui.databinding.ActivityLabelMergeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16, v17, v18);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityLabelMergeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityLabelMergeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityLabelMergeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityLabelMergeBinding v2_1 = p2.inflate(2131558586, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityLabelMergeBinding.bind(v2_1);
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
