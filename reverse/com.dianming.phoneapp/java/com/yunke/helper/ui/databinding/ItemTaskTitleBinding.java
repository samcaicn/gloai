package com.yunke.helper.ui.databinding;
public final class ItemTaskTitleBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Group gTaskReward;
    public final android.widget.ImageView ivRedEnvelopes;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTaskFlag;
    public final android.widget.TextView tvTaskReward;
    public final android.widget.TextView tvTaskStart;
    public final android.widget.TextView tvTaskStatus;
    public final android.widget.TextView tvTaskTitle;

    private ItemTaskTitleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Group p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.gTaskReward = p2;
        this.ivRedEnvelopes = p3;
        this.tvTaskFlag = p4;
        this.tvTaskReward = p5;
        this.tvTaskStart = p6;
        this.tvTaskStatus = p7;
        this.tvTaskTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskTitleBinding bind(android.view.View p11)
    {
        int v0_0 = 2131363239;
        androidx.constraintlayout.widget.Group v4_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363239));
        if (v4_1 != null) {
            v0_0 = 2131363716;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363716));
            if (v5_0 != null) {
                v0_0 = 2131365977;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365977));
                if (v6_1 != null) {
                    v0_0 = 2131365983;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365983));
                    if (v7_1 != null) {
                        v0_0 = 2131365984;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365984));
                        if (v8_1 != null) {
                            v0_0 = 2131365985;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365985));
                            if (v9_1 != null) {
                                v0_0 = 2131365987;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365987));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemTaskTitleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskTitleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskTitleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskTitleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskTitleBinding v2_1 = p2.inflate(2131559724, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskTitleBinding.bind(v2_1);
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
