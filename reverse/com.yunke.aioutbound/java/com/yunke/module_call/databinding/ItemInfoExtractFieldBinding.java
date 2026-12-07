package com.yunke.module_call.databinding;
public final class ItemInfoExtractFieldBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivEdit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.SwitchCompat switchEnable;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvPrompt;

    private ItemInfoExtractFieldBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, androidx.appcompat.widget.SwitchCompat p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivDelete = p2;
        this.ivEdit = p3;
        this.switchEnable = p4;
        this.tvLabel = p5;
        this.tvPrompt = p6;
        return;
    }

    public static com.yunke.module_call.databinding.ItemInfoExtractFieldBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.module_call.R$id.ivDelete;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.ivEdit;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.switchEnable;
                androidx.appcompat.widget.SwitchCompat v6_1 = ((androidx.appcompat.widget.SwitchCompat) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvLabel;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.tvPrompt;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.module_call.databinding.ItemInfoExtractFieldBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ItemInfoExtractFieldBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ItemInfoExtractFieldBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ItemInfoExtractFieldBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ItemInfoExtractFieldBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.item_info_extract_field, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ItemInfoExtractFieldBinding.bind(v2_1);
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
