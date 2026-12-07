package com.yunke.module_auxiliary.databinding;
public final class WindowAuxiliaryBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibEdit;
    public final android.widget.ImageButton ibHandUp;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.view.View topView;
    public final android.widget.TextView tvCallingTime;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvTitle;

    private WindowAuxiliaryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageButton p3, androidx.recyclerview.widget.RecyclerView p4, android.view.View p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.ibEdit = p2;
        this.ibHandUp = p3;
        this.recyclerView = p4;
        this.topView = p5;
        this.tvCallingTime = p6;
        this.tvName = p7;
        this.tvPhone = p8;
        this.tvTitle = p9;
        return;
    }

    public static com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding bind(android.view.View p12)
    {
        com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding v0_0 = com.yunke.module_auxiliary.R$id.ibEdit;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_auxiliary.R$id.ibHandUp;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_auxiliary.R$id.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_auxiliary.R$id.topView;
                    android.view.View v7 = androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0);
                    if (v7 != null) {
                        v0_0 = com.yunke.module_auxiliary.R$id.tvCallingTime;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_auxiliary.R$id.tvName;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.module_auxiliary.R$id.tvPhone;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.module_auxiliary.R$id.tvTitle;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding v0_3 = new com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding;
                                        v0_3(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7, v8_1, v9_1, v10_1, v11_1);
                                        return v0_3;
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

    public static com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding v2_1 = p2.inflate(com.yunke.module_auxiliary.R$layout.window_auxiliary, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_auxiliary.databinding.WindowAuxiliaryBinding.bind(v2_1);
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
