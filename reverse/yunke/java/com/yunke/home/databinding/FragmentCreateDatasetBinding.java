package com.yunke.home.databinding;
public final class FragmentCreateDatasetBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clDescription;
    public final androidx.constraintlayout.widget.ConstraintLayout clInfo;
    public final android.widget.EditText etDescription;
    public final android.widget.EditText etName;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slBtn;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvDescriptionTitle;
    public final android.widget.TextView tvNameTitle;

    private FragmentCreateDatasetBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.EditText p5, com.lihang.ShadowLayout p6, com.hjq.bar.TitleBar p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clDescription = p2;
        this.clInfo = p3;
        this.etDescription = p4;
        this.etName = p5;
        this.slBtn = p6;
        this.titleBar = p7;
        this.tvDescriptionTitle = p8;
        this.tvNameTitle = p9;
        return;
    }

    public static com.yunke.home.databinding.FragmentCreateDatasetBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.home.R$id.cl_description;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_info;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.et_description;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.et_name;
                    android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.sl_btn;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.title_bar;
                            com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_description_title;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_name_title;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.home.databinding.FragmentCreateDatasetBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.home.databinding.FragmentCreateDatasetBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentCreateDatasetBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentCreateDatasetBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentCreateDatasetBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_create_dataset, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentCreateDatasetBinding.bind(v2_1);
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
