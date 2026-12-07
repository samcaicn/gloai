package com.yunke.helper.ui.databinding;
public final class WindowAddFriendRepeatBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout clPhone;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAddStart;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvEnsureBtn;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvPhoneText;
    public final android.widget.TextView tvRepeatCount;
    public final android.widget.TextView tvSum;
    public final android.widget.TextView tvTitle;

    private WindowAddFriendRepeatBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.clAdd = p2;
        this.clPhone = p3;
        this.tvAddStart = p4;
        this.tvCancel = p5;
        this.tvEnsureBtn = p6;
        this.tvHint = p7;
        this.tvMessage = p8;
        this.tvPhoneText = p9;
        this.tvRepeatCount = p10;
        this.tvSum = p11;
        this.tvTitle = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowAddFriendRepeatBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362203;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362203));
        if (v4_1 != null) {
            v0_0 = 2131362541;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362541));
            if (v5_0 != null) {
                v0_0 = 2131364997;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364997));
                if (v6_1 != null) {
                    v0_0 = 2131365114;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365114));
                    if (v7_1 != null) {
                        v0_0 = 2131365313;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365313));
                        if (v8_1 != null) {
                            v0_0 = 2131365400;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365400));
                            if (v9_1 != null) {
                                v0_0 = 2131365517;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365517));
                                if (v10_1 != null) {
                                    v0_0 = 2131365692;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365692));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365779;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365779));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365949;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365949));
                                            if (v13_1 != null) {
                                                v0_0 = 2131366050;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131366050));
                                                if (v14_1 != null) {
                                                    return new com.yunke.helper.ui.databinding.WindowAddFriendRepeatBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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

    public static com.yunke.helper.ui.databinding.WindowAddFriendRepeatBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowAddFriendRepeatBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowAddFriendRepeatBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowAddFriendRepeatBinding v2_1 = p2.inflate(2131560516, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowAddFriendRepeatBinding.bind(v2_1);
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
