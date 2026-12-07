package com.yunke.helper.ui.databinding;
public final class ItemCommentFilterWordBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clItem;
    public final android.widget.ImageView ivAdd;
    public final android.widget.ImageView ivRemove;
    public final android.widget.ImageView ivSelected;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;

    private ItemCommentFilterWordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clItem = p2;
        this.ivAdd = p3;
        this.ivRemove = p4;
        this.ivSelected = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding bind(android.view.View p7)
    {
        com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding v0_0 = 2131363422;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131363422));
        if (v3_1 != null) {
            v0_0 = 2131363723;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131363723));
            if (v4_1 != null) {
                v0_0 = 2131363741;
                android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131363741));
                if (v5_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131366050));
                    if (v6_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p7), ((androidx.constraintlayout.widget.ConstraintLayout) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding v2_1 = p2.inflate(2131559570, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding.bind(v2_1);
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
