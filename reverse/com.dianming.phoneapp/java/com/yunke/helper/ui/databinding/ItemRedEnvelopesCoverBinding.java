package com.yunke.helper.ui.databinding;
public final class ItemRedEnvelopesCoverBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCover;
    public final com.yunke.helper.widget.RoundCornerImageView ivCover;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.helper.widget.RoundCornerImageView vLabel;

    private ItemRedEnvelopesCoverBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.helper.widget.RoundCornerImageView p3, com.yunke.helper.widget.RoundCornerImageView p4)
    {
        this.rootView = p1;
        this.clCover = p2;
        this.ivCover = p3;
        this.vLabel = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemRedEnvelopesCoverBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemRedEnvelopesCoverBinding v0_0 = 2131362335;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362335));
        if (v1_2 != null) {
            v0_0 = 2131363521;
            com.yunke.helper.widget.RoundCornerImageView v2_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363521));
            if (v2_1 != null) {
                v0_0 = 2131366257;
                com.yunke.helper.widget.RoundCornerImageView v3_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366257));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemRedEnvelopesCoverBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemRedEnvelopesCoverBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemRedEnvelopesCoverBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemRedEnvelopesCoverBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemRedEnvelopesCoverBinding v2_1 = p2.inflate(2131559696, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemRedEnvelopesCoverBinding.bind(v2_1);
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
