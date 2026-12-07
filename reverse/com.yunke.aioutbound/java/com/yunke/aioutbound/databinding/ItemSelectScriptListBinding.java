package com.yunke.aioutbound.databinding;
public final class ItemSelectScriptListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvCheck;
    public final android.widget.TextView tvLocked;
    public final android.widget.TextView tvSetting;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvType;

    private ItemSelectScriptListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView_ = p1;
        this.rootView = p2;
        this.tvCheck = p3;
        this.tvLocked = p4;
        this.tvSetting = p5;
        this.tvTitle = p6;
        this.tvType = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSelectScriptListBinding bind(android.view.View p8)
    {
        com.yunke.aioutbound.databinding.ItemSelectScriptListBinding v0_0 = jo3.tvCheck;
        android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
        if (v3_1 != null) {
            v0_0 = jo3.tvLocked;
            android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v4_1 != null) {
                v0_0 = jo3.tvSetting;
                android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v5_1 != null) {
                    v0_0 = jo3.tvTitle;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v6_1 != null) {
                        v0_0 = jo3.tvType;
                        android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                        if (v7_1 != null) {
                            return new com.yunke.aioutbound.databinding.ItemSelectScriptListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), ((androidx.constraintlayout.widget.ConstraintLayout) p8), v3_1, v4_1, v5_1, v6_1, v7_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemSelectScriptListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSelectScriptListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSelectScriptListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSelectScriptListBinding v2_1 = p2.inflate(ap3.item_select_script_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSelectScriptListBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
