package com.yunke.helper.ui.databinding;
public final class DialogTaskAddFriendIntervalBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final android.widget.EditText edit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.kyleduo.switchbutton.SwitchButton switch1;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvLabelTitle;
    public final android.widget.TextView tvTips;
    public final android.widget.TextView tvTipsHint;
    public final android.view.View viewLine;

    private DialogTaskAddFriendIntervalBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.EditText p3, com.kyleduo.switchbutton.SwitchButton p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11)
    {
        this.rootView = p1;
        this.clLabel = p2;
        this.edit = p3;
        this.switch1 = p4;
        this.tvAdd = p5;
        this.tvCancel = p6;
        this.tvHint = p7;
        this.tvLabelTitle = p8;
        this.tvTips = p9;
        this.tvTipsHint = p10;
        this.viewLine = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogTaskAddFriendIntervalBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362451;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362451));
        if (v4_1 != null) {
            v0_0 = 2131362946;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362946));
            if (v5_0 != null) {
                v0_0 = 2131364738;
                com.kyleduo.switchbutton.SwitchButton v6_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364738));
                if (v6_1 != null) {
                    v0_0 = 2131364967;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364967));
                    if (v7_1 != null) {
                        v0_0 = 2131365114;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365114));
                        if (v8_1 != null) {
                            v0_0 = 2131365400;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365400));
                            if (v9_1 != null) {
                                v0_0 = 2131365456;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365456));
                                if (v10_1 != null) {
                                    v0_0 = 2131366047;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366047));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366049;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366049));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366316;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366316);
                                            if (v13 != null) {
                                                return new com.yunke.helper.ui.databinding.DialogTaskAddFriendIntervalBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogTaskAddFriendIntervalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogTaskAddFriendIntervalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogTaskAddFriendIntervalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogTaskAddFriendIntervalBinding v2_1 = p2.inflate(2131559139, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogTaskAddFriendIntervalBinding.bind(v2_1);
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
