package com.yunke.helper.ui.databinding;
public final class FragmentRedEvelopesShareDialogBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView civHeader;
    public final androidx.constraintlayout.widget.ConstraintLayout clContent;
    public final androidx.constraintlayout.widget.ConstraintLayout clCover;
    public final androidx.constraintlayout.widget.ConstraintLayout clPoster;
    public final android.widget.ImageView ivCover;
    public final com.yunke.helper.widget.CircleBorderImageView ivHead;
    public final android.widget.ImageView ivLogo;
    public final android.widget.ImageView ivQrCode;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvHelp;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvPeopleMessage;
    public final android.widget.TextView tvRedEnvelopeDescription;

    private FragmentRedEvelopesShareDialogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.common.widget.CircleImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, com.yunke.helper.widget.CircleBorderImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.civHeader = p2;
        this.clContent = p3;
        this.clCover = p4;
        this.clPoster = p5;
        this.ivCover = p6;
        this.ivHead = p7;
        this.ivLogo = p8;
        this.ivQrCode = p9;
        this.tvBtn = p10;
        this.tvHelp = p11;
        this.tvMessage = p12;
        this.tvPeopleMessage = p13;
        this.tvRedEnvelopeDescription = p14;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding bind(android.view.View p18)
    {
        int v1_0 = 2131362181;
        com.yunke.common.widget.CircleImageView v5_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362181));
        if (v5_1 != null) {
            v1_0 = 2131362326;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362326));
            if (v6_1 != null) {
                v1_0 = 2131362335;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362335));
                if (v7_1 != null) {
                    v1_0 = 2131362547;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131362547));
                    if (v8_1 != null) {
                        v1_0 = 2131363521;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363521));
                        if (v9_1 != null) {
                            v1_0 = 2131363571;
                            com.yunke.helper.widget.CircleBorderImageView v10_1 = ((com.yunke.helper.widget.CircleBorderImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363571));
                            if (v10_1 != null) {
                                v1_0 = 2131363625;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363625));
                                if (v11_1 != null) {
                                    v1_0 = 2131363702;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363702));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365102;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365102));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365396;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365396));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365517;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365517));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365676;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365676));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365753;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365753));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding v2_1 = p2.inflate(2131559208, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding.bind(v2_1);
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
