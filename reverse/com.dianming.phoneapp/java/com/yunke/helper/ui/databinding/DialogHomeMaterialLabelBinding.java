package com.yunke.helper.ui.databinding;
public final class DialogHomeMaterialLabelBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.ConstraintLayout clSetting;
    public final androidx.constraintlayout.widget.ConstraintLayout content;
    public final android.widget.FrameLayout fRv;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvLabelSetting;
    public final android.widget.TextView tvTitle;

    private DialogHomeMaterialLabelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.FrameLayout p5, androidx.recyclerview.widget.RecyclerView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clClose = p2;
        this.clSetting = p3;
        this.content = p4;
        this.fRv = p5;
        this.rv = p6;
        this.tvLabelSetting = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogHomeMaterialLabelBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362294;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362294));
        if (v4_1 != null) {
            v0_0 = 2131362615;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362615));
            if (v5_0 != null) {
                v0_0 = 2131363177;
                android.widget.FrameLayout v7_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363177));
                if (v7_1 != null) {
                    v0_0 = 2131364389;
                    androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364389));
                    if (v8_1 != null) {
                        v0_0 = 2131365452;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365452));
                        if (v9_1 != null) {
                            v0_0 = 2131366050;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                            if (v10_1 != null) {
                                return new com.yunke.helper.ui.databinding.DialogHomeMaterialLabelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p11), v7_1, v8_1, v9_1, v10_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogHomeMaterialLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogHomeMaterialLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogHomeMaterialLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogHomeMaterialLabelBinding v2_1 = p2.inflate(2131559104, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogHomeMaterialLabelBinding.bind(v2_1);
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
