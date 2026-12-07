package com.yunke.helper.ui.databinding;
public final class ItemBusinessCardBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCardContent;
    public final androidx.constraintlayout.widget.ConstraintLayout clTopBase;
    public final android.widget.ImageView ivAvatar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCardTitle;
    public final android.widget.TextView tvCardType;
    public final android.widget.TextView tvCompanyName;
    public final android.widget.TextView tvCompanyTag;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvEditCard;
    public final android.view.View vLine;

    private ItemBusinessCardBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11)
    {
        this.rootView = p1;
        this.clCardContent = p2;
        this.clTopBase = p3;
        this.ivAvatar = p4;
        this.tvCardTitle = p5;
        this.tvCardType = p6;
        this.tvCompanyName = p7;
        this.tvCompanyTag = p8;
        this.tvDelete = p9;
        this.tvEditCard = p10;
        this.vLine = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemBusinessCardBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362282;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362282));
        if (v4_1 != null) {
            v0_0 = 2131362719;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362719));
            if (v5_0 != null) {
                v0_0 = 2131363452;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363452));
                if (v6_1 != null) {
                    v0_0 = 2131365115;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365115));
                    if (v7_1 != null) {
                        v0_0 = 2131365116;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365116));
                        if (v8_1 != null) {
                            v0_0 = 2131365191;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365191));
                            if (v9_1 != null) {
                                v0_0 = 2131365193;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365193));
                                if (v10_1 != null) {
                                    v0_0 = 2131365278;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365278));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365298;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365298));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366258;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366258);
                                            if (v13 != null) {
                                                return new com.yunke.helper.ui.databinding.ItemBusinessCardBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemBusinessCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemBusinessCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemBusinessCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemBusinessCardBinding v2_1 = p2.inflate(2131559565, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemBusinessCardBinding.bind(v2_1);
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
