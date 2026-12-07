package com.yunke.helper.ui.databinding;
public final class DialogMaterialAddBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMaterialGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout clMore;
    public final androidx.constraintlayout.widget.ConstraintLayout clSns;
    public final androidx.constraintlayout.widget.ConstraintLayout clVideo;
    public final android.widget.ImageView ivGroup;
    public final android.widget.ImageView ivMore;
    public final android.widget.ImageView ivSns;
    public final android.widget.ImageView ivVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.view.View viewLine;

    private DialogMaterialAddBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.TextView p10, android.view.View p11)
    {
        this.rootView = p1;
        this.clMaterialGroup = p2;
        this.clMore = p3;
        this.clSns = p4;
        this.clVideo = p5;
        this.ivGroup = p6;
        this.ivMore = p7;
        this.ivSns = p8;
        this.ivVideo = p9;
        this.tvCancel = p10;
        this.viewLine = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogMaterialAddBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362483;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362483));
        if (v4_1 != null) {
            v0_0 = 2131362500;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362500));
            if (v5_0 != null) {
                v0_0 = 2131362633;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362633));
                if (v6_1 != null) {
                    v0_0 = 2131362731;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362731));
                    if (v7_1 != null) {
                        v0_0 = 2131363564;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363564));
                        if (v8_1 != null) {
                            v0_0 = 2131363642;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363642));
                            if (v9_1 != null) {
                                v0_0 = 2131363760;
                                android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363760));
                                if (v10_1 != null) {
                                    v0_0 = 2131363820;
                                    android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363820));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365114;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365114));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366316;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366316);
                                            if (v13 != null) {
                                                return new com.yunke.helper.ui.databinding.DialogMaterialAddBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13);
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

    public static com.yunke.helper.ui.databinding.DialogMaterialAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogMaterialAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogMaterialAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogMaterialAddBinding v2_1 = p2.inflate(2131559118, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogMaterialAddBinding.bind(v2_1);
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
