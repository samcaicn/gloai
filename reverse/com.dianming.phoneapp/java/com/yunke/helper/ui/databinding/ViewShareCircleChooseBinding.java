package com.yunke.helper.ui.databinding;
public final class ViewShareCircleChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clShareNo;
    public final androidx.constraintlayout.widget.ConstraintLayout clShareYes;
    public final android.widget.EditText etShareContent;
    public final android.widget.ImageView ivShareNo;
    public final android.widget.ImageView ivShareYes;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvShareNo;
    public final android.widget.TextView tvShareTitle;
    public final android.widget.TextView tvShareYes;

    private ViewShareCircleChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clShareNo = p2;
        this.clShareYes = p3;
        this.etShareContent = p4;
        this.ivShareNo = p5;
        this.ivShareYes = p6;
        this.tvShareNo = p7;
        this.tvShareTitle = p8;
        this.tvShareYes = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362625;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362625));
        if (v4_1 != null) {
            v0_0 = 2131362628;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362628));
            if (v5_0 != null) {
                v0_0 = 2131363107;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363107));
                if (v6_1 != null) {
                    v0_0 = 2131363749;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363749));
                    if (v7_1 != null) {
                        v0_0 = 2131363754;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363754));
                        if (v8_1 != null) {
                            v0_0 = 2131365896;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365896));
                            if (v9_1 != null) {
                                v0_0 = 2131365897;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365897));
                                if (v10_1 != null) {
                                    v0_0 = 2131365899;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365899));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding v2_1 = p2.inflate(2131560472, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding.bind(v2_1);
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
