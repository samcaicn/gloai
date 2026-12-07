package com.yunke.helper.ui.databinding;
public final class ItemBreakUpAddLabelBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clItem;
    public final android.widget.EditText editStart;
    public final android.widget.EditText editStop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvDelete;
    public final android.view.View view;
    public final androidx.constraintlayout.widget.ConstraintLayout viewTitle;

    private ItemBreakUpAddLabelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.EditText p3, android.widget.EditText p4, android.widget.TextView p5, android.widget.TextView p6, android.view.View p7, androidx.constraintlayout.widget.ConstraintLayout p8)
    {
        this.rootView = p1;
        this.clItem = p2;
        this.editStart = p3;
        this.editStop = p4;
        this.tvAdd = p5;
        this.tvDelete = p6;
        this.view = p7;
        this.viewTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemBreakUpAddLabelBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362433;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362433));
        if (v4_1 != null) {
            v0_0 = 2131362991;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362991));
            if (v5_0 != null) {
                v0_0 = 2131362993;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362993));
                if (v6_1 != null) {
                    v0_0 = 2131364967;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364967));
                    if (v7_1 != null) {
                        v0_0 = 2131365278;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365278));
                        if (v8_1 != null) {
                            v0_0 = 2131366294;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366294);
                            if (v9 != null) {
                                return new com.yunke.helper.ui.databinding.ItemBreakUpAddLabelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9, ((androidx.constraintlayout.widget.ConstraintLayout) p11));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemBreakUpAddLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemBreakUpAddLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemBreakUpAddLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemBreakUpAddLabelBinding v2_1 = p2.inflate(2131559563, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemBreakUpAddLabelBinding.bind(v2_1);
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
