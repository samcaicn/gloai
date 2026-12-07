package com.yunke.helper.ui.databinding;
public final class ViewReplyContentBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivHead;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slHead;
    public final android.widget.TextView tvContent;

    private ViewReplyContentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.lihang.ShadowLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivHead = p2;
        this.slHead = p3;
        this.tvContent = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewReplyContentBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ViewReplyContentBinding v0_0 = 2131363571;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363571));
        if (v1_2 != null) {
            v0_0 = 2131364606;
            com.lihang.ShadowLayout v2_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364606));
            if (v2_1 != null) {
                v0_0 = 2131365207;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365207));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ViewReplyContentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewReplyContentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewReplyContentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewReplyContentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewReplyContentBinding v2_1 = p2.inflate(2131560470, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewReplyContentBinding.bind(v2_1);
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
