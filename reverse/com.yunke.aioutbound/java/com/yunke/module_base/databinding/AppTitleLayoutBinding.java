package com.yunke.module_base.databinding;
public final class AppTitleLayoutBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMenu;
    public final android.widget.ImageButton ibAdd;
    public final android.widget.ImageButton ibBack;
    public final android.widget.ImageButton ibSetting;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMenu;
    public final android.widget.TextView tvTitle;

    private AppTitleLayoutBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.ImageButton p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clMenu = p2;
        this.ibAdd = p3;
        this.ibBack = p4;
        this.ibSetting = p5;
        this.tvMenu = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.module_base.databinding.AppTitleLayoutBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.module_base.R$id.clMenu;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_base.R$id.ibAdd;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_base.R$id.ibBack;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_base.R$id.ibSetting;
                    android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_base.R$id.tvMenu;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_base.R$id.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.module_base.databinding.AppTitleLayoutBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_base.databinding.AppTitleLayoutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_base.databinding.AppTitleLayoutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_base.databinding.AppTitleLayoutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_base.databinding.AppTitleLayoutBinding v2_1 = p2.inflate(com.yunke.module_base.R$layout.app_title_layout, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_base.databinding.AppTitleLayoutBinding.bind(v2_1);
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
