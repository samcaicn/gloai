package com.yunke.helper.ui.databinding;
public final class ItemPosterSquareBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clImg;
    public final android.widget.ImageView ivPoster;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;

    private ItemPosterSquareBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.clImg = p2;
        this.ivPoster = p3;
        this.tvTitle = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemPosterSquareBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemPosterSquareBinding v0_0 = 2131362420;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362420));
        if (v1_2 != null) {
            v0_0 = 2131363693;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363693));
            if (v2_1 != null) {
                v0_0 = 2131366050;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366050));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemPosterSquareBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemPosterSquareBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemPosterSquareBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemPosterSquareBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemPosterSquareBinding v2_1 = p2.inflate(2131559687, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemPosterSquareBinding.bind(v2_1);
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
