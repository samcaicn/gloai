package com.yunke.helper.ui.databinding;
public final class FragmentRedEvelopesCoverDialogBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCover;
    public final android.widget.ImageView ivClose;
    public final com.yunke.helper.widget.RoundCornerImageView ivCover;
    public final com.yunke.helper.widget.RoundCornerImageView ivImage;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvConfirm;

    private FragmentRedEvelopesCoverDialogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, com.yunke.helper.widget.RoundCornerImageView p4, com.yunke.helper.widget.RoundCornerImageView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clCover = p2;
        this.ivClose = p3;
        this.ivCover = p4;
        this.ivImage = p5;
        this.tvConfirm = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362335;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362335));
        if (v4_1 != null) {
            v0_0 = 2131363490;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363490));
            if (v5_0 != null) {
                v0_0 = 2131363521;
                com.yunke.helper.widget.RoundCornerImageView v6_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363521));
                if (v6_1 != null) {
                    v0_0 = 2131363584;
                    com.yunke.helper.widget.RoundCornerImageView v7_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363584));
                    if (v7_1 != null) {
                        v0_0 = 2131365199;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365199));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding v2_1 = p2.inflate(2131559207, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentRedEvelopesCoverDialogBinding.bind(v2_1);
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
