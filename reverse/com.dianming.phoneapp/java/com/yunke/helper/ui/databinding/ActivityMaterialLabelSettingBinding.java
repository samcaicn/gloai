package com.yunke.helper.ui.databinding;
public final class ActivityMaterialLabelSettingBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvDelete;

    private ActivityMaterialLabelSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.view.TitlebarUI p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.rv = p2;
        this.titleBar = p3;
        this.tvAdd = p4;
        this.tvDelete = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding bind(android.view.View p8)
    {
        int v0_0 = 2131364389;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364389));
        if (v4_1 != null) {
            v0_0 = 2131364887;
            com.yunke.view.TitlebarUI v5_0 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
            if (v5_0 != null) {
                v0_0 = 2131364967;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364967));
                if (v6_1 != null) {
                    v0_0 = 2131365278;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365278));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding v2_1 = p2.inflate(2131558607, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding.bind(v2_1);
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
