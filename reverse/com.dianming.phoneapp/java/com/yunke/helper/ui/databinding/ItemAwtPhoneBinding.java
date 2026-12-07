package com.yunke.helper.ui.databinding;
public final class ItemAwtPhoneBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clEdit;
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivStatus;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEditText;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvStatus;

    private ItemAwtPhoneBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clEdit = p2;
        this.ivDelete = p3;
        this.ivStatus = p4;
        this.tvEditText = p5;
        this.tvPhone = p6;
        this.tvStatus = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAwtPhoneBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362365;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362365));
        if (v4_1 != null) {
            v0_0 = 2131363534;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363534));
            if (v5_0 != null) {
                v0_0 = 2131363770;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363770));
                if (v6_1 != null) {
                    v0_0 = 2131365302;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365302));
                    if (v7_1 != null) {
                        v0_0 = 2131365688;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365688));
                        if (v8_1 != null) {
                            v0_0 = 2131365944;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365944));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemAwtPhoneBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAwtPhoneBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAwtPhoneBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAwtPhoneBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAwtPhoneBinding v2_1 = p2.inflate(2131559562, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAwtPhoneBinding.bind(v2_1);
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
