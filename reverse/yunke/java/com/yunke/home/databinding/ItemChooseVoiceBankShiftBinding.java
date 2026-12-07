package com.yunke.home.databinding;
public final class ItemChooseVoiceBankShiftBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDown;
    public final android.widget.ImageView ivNameImg;
    public final android.widget.ImageView ivUp;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDetails;
    public final android.widget.TextView tvName;
    public final android.view.View vLine;

    private ItemChooseVoiceBankShiftBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.view.View p7)
    {
        this.rootView = p1;
        this.ivDown = p2;
        this.ivNameImg = p3;
        this.ivUp = p4;
        this.tvDetails = p5;
        this.tvName = p6;
        this.vLine = p7;
        return;
    }

    public static com.yunke.home.databinding.ItemChooseVoiceBankShiftBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.iv_down;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_name_img;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_up;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_details;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_name;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.v_line;
                            android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0);
                            if (v9 != null) {
                                return new com.yunke.home.databinding.ItemChooseVoiceBankShiftBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemChooseVoiceBankShiftBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChooseVoiceBankShiftBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChooseVoiceBankShiftBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChooseVoiceBankShiftBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_voice_bank_shift, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChooseVoiceBankShiftBinding.bind(v2_1);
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
