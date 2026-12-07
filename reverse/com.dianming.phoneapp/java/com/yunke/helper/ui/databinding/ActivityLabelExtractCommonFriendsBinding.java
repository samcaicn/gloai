package com.yunke.helper.ui.databinding;
public final class ActivityLabelExtractCommonFriendsBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.ui.navigation.AppBarUi appbarUi;
    public final android.widget.Button btn;
    public final android.widget.EditText etLabel;
    public final android.widget.EditText etTime;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvLabelTitle;
    public final android.widget.TextView tvText;
    public final android.widget.TextView tvTimeTitle;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;

    private ActivityLabelExtractCommonFriendsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.helper.ui.navigation.AppBarUi p2, android.widget.Button p3, android.widget.EditText p4, android.widget.EditText p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11, android.view.View p12)
    {
        this.rootView = p1;
        this.appbarUi = p2;
        this.btn = p3;
        this.etLabel = p4;
        this.etTime = p5;
        this.titleBar = p6;
        this.tvLabel = p7;
        this.tvLabelTitle = p8;
        this.tvText = p9;
        this.tvTimeTitle = p10;
        this.viewLine = p11;
        this.viewLine2 = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding bind(android.view.View p15)
    {
        int v0_0 = 2131361917;
        com.yunke.helper.ui.navigation.AppBarUi v4_1 = ((com.yunke.helper.ui.navigation.AppBarUi) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361917));
        if (v4_1 != null) {
            v0_0 = 2131361952;
            android.widget.Button v5_0 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361952));
            if (v5_0 != null) {
                v0_0 = 2131363076;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363076));
                if (v6_1 != null) {
                    v0_0 = 2131363116;
                    android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363116));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364887));
                        if (v8_1 != null) {
                            v0_0 = 2131365446;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365446));
                            if (v9_1 != null) {
                                v0_0 = 2131365456;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365456));
                                if (v10_1 != null) {
                                    v0_0 = 2131365996;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365996));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366044;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131366044));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366316;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131366316);
                                            if (v13 != null) {
                                                v0_0 = 2131366324;
                                                android.view.View v14 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131366324);
                                                if (v14 != null) {
                                                    return new com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13, v14);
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

    public static com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding v2_1 = p2.inflate(2131558585, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityLabelExtractCommonFriendsBinding.bind(v2_1);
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
