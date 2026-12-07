package com.yunke.helper.ui.databinding;
public final class ItemTiktokMaterialLabelMyChannelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText edit;
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivAddMsg;
    public final android.widget.ImageView ivDel;
    public final android.widget.ImageView ivRemove;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;

    private ItemTiktokMaterialLabelMyChannelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.edit = p2;
        this.item = p3;
        this.ivAddMsg = p4;
        this.ivDel = p5;
        this.ivRemove = p6;
        this.tvContent = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTiktokMaterialLabelMyChannelBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362946;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362946));
        if (v4_1 != null) {
            v0_0 = 2131363389;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363389));
            if (v5_0 != null) {
                v0_0 = 2131363425;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363425));
                if (v6_1 != null) {
                    v0_0 = 2131363532;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363532));
                    if (v7_1 != null) {
                        v0_0 = 2131363723;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363723));
                        if (v8_1 != null) {
                            v0_0 = 2131365207;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365207));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemTiktokMaterialLabelMyChannelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTiktokMaterialLabelMyChannelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTiktokMaterialLabelMyChannelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTiktokMaterialLabelMyChannelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTiktokMaterialLabelMyChannelBinding v2_1 = p2.inflate(2131559731, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTiktokMaterialLabelMyChannelBinding.bind(v2_1);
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
