package com.yunke.helper.ui.databinding;
public final class ItemTaskSystemMsgBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Group groupMore;
    public final android.widget.ImageView ivRight;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDetails;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvTime;
    public final android.widget.TextView tvTitle;
    public final android.view.View viewLine;

    private ItemTaskSystemMsgBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Group p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.groupMore = p2;
        this.ivRight = p3;
        this.tvDetails = p4;
        this.tvMessage = p5;
        this.tvTime = p6;
        this.tvTitle = p7;
        this.viewLine = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskSystemMsgBinding bind(android.view.View p11)
    {
        int v0_0 = 2131363285;
        androidx.constraintlayout.widget.Group v4_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363285));
        if (v4_1 != null) {
            v0_0 = 2131363727;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363727));
            if (v5_0 != null) {
                v0_0 = 2131365283;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365283));
                if (v6_1 != null) {
                    v0_0 = 2131365517;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365517));
                    if (v7_1 != null) {
                        v0_0 = 2131366034;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366034));
                        if (v8_1 != null) {
                            v0_0 = 2131366050;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                            if (v9_1 != null) {
                                v0_0 = 2131366316;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366316);
                                if (v10 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemTaskSystemMsgBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskSystemMsgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskSystemMsgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskSystemMsgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskSystemMsgBinding v2_1 = p2.inflate(2131559722, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskSystemMsgBinding.bind(v2_1);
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
