package com.yunke.helper.ui.databinding;
public final class ActivityHomeMaterialSearchBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clSearch;
    public final androidx.constraintlayout.widget.ConstraintLayout clTop;
    public final android.widget.EditText edit;
    public final android.widget.ImageView iv;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.PTRefresh srl;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvSearch;

    private ActivityHomeMaterialSearchBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.ImageView p5, androidx.recyclerview.widget.RecyclerView p6, com.yunke.view.PTRefresh p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clSearch = p2;
        this.clTop = p3;
        this.edit = p4;
        this.iv = p5;
        this.rv = p6;
        this.srl = p7;
        this.tvCancel = p8;
        this.tvSearch = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362604;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362604));
        if (v4_1 != null) {
            v0_0 = 2131362716;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362716));
            if (v5_0 != null) {
                v0_0 = 2131362946;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362946));
                if (v6_1 != null) {
                    v0_0 = 2131363392;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363392));
                    if (v7_1 != null) {
                        v0_0 = 2131364389;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364389));
                        if (v8_1 != null) {
                            v0_0 = 2131364694;
                            com.yunke.view.PTRefresh v9_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364694));
                            if (v9_1 != null) {
                                v0_0 = 2131365114;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365114));
                                if (v10_1 != null) {
                                    v0_0 = 2131365836;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365836));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding v2_1 = p2.inflate(2131558573, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding.bind(v2_1);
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
