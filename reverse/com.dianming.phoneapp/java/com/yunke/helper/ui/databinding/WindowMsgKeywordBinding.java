package com.yunke.helper.ui.databinding;
public final class WindowMsgKeywordBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMsgKeyword;
    public final android.widget.ImageView ivMsgKeyword;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMsgKeyword;
    public final android.widget.TextView tvMsgKeywordDesc;
    public final android.widget.TextView tvMsgKeywordTimer;
    public final android.view.View vMsgKeywordDot;
    public final android.view.View vMsgKeywordHandle;

    private WindowMsgKeywordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.view.View p7, android.view.View p8)
    {
        this.rootView = p1;
        this.clMsgKeyword = p2;
        this.ivMsgKeyword = p3;
        this.tvMsgKeyword = p4;
        this.tvMsgKeywordDesc = p5;
        this.tvMsgKeywordTimer = p6;
        this.vMsgKeywordDot = p7;
        this.vMsgKeywordHandle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowMsgKeywordBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362503;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362503));
        if (v4_1 != null) {
            v0_0 = 2131363645;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363645));
            if (v5_0 != null) {
                v0_0 = 2131365581;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365581));
                if (v6_1 != null) {
                    v0_0 = 2131365582;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365582));
                    if (v7_1 != null) {
                        v0_0 = 2131365583;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365583));
                        if (v8_1 != null) {
                            v0_0 = 2131366272;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366272);
                            if (v9 != null) {
                                v0_0 = 2131366273;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366273);
                                if (v10 != null) {
                                    return new com.yunke.helper.ui.databinding.WindowMsgKeywordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9, v10);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowMsgKeywordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowMsgKeywordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowMsgKeywordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowMsgKeywordBinding v2_1 = p2.inflate(2131560544, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowMsgKeywordBinding.bind(v2_1);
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
