package com.yunke.helper.ui.databinding;
public final class ViewTaskDetailsLinkBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clLink;
    public final android.widget.ImageView ivImg;
    private final android.view.View rootView;
    public final android.widget.TextView tvLinkDescribe;
    public final android.widget.TextView tvRemark;

    private ViewTaskDetailsLinkBinding(android.view.View p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clLink = p2;
        this.ivImg = p3;
        this.tvLinkDescribe = p4;
        this.tvRemark = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsLinkBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362468;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362468));
        if (v4_1 != null) {
            v0_0 = 2131363594;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363594));
            if (v5_0 != null) {
                v0_0 = 2131365479;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365479));
                if (v6_1 != null) {
                    v0_0 = 2131365770;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365770));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ViewTaskDetailsLinkBinding(p8, v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsLinkBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560477, p2);
            return com.yunke.helper.ui.databinding.ViewTaskDetailsLinkBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
