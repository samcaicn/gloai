package com.yunke.helper.ui.databinding;
public final class ItemTaskMoreDetailsLinkBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clLink;
    public final com.shehuan.niv.NiceImageView ivLinkThumb;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLinkDescribe;
    public final android.widget.TextView tvRemark;

    private ItemTaskMoreDetailsLinkBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.shehuan.niv.NiceImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clLink = p2;
        this.ivLinkThumb = p3;
        this.tvLinkDescribe = p4;
        this.tvRemark = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskMoreDetailsLinkBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362468;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362468));
        if (v4_1 != null) {
            v0_0 = 2131363618;
            com.shehuan.niv.NiceImageView v5_0 = ((com.shehuan.niv.NiceImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363618));
            if (v5_0 != null) {
                v0_0 = 2131365479;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365479));
                if (v6_1 != null) {
                    v0_0 = 2131365770;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365770));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemTaskMoreDetailsLinkBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskMoreDetailsLinkBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskMoreDetailsLinkBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskMoreDetailsLinkBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskMoreDetailsLinkBinding v2_1 = p2.inflate(2131559717, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskMoreDetailsLinkBinding.bind(v2_1);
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
