package com.yunke.helper.ui.databinding;
public final class ItemFunctionGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clItemBaseBg;
    public final android.widget.ImageView ivBaseHelp;
    public final androidx.constraintlayout.widget.ConstraintLayout llBaseItem;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvFunctionTools;
    public final android.widget.TextView tvGroupTitle;

    private ItemFunctionGroupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clItemBaseBg = p2;
        this.ivBaseHelp = p3;
        this.llBaseItem = p4;
        this.rvFunctionTools = p5;
        this.tvGroupTitle = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemFunctionGroupBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362438;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362438));
        if (v4_1 != null) {
            v0_0 = 2131363457;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363457));
            if (v5_0 != null) {
                v0_0 = 2131364403;
                androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364403));
                if (v7_1 != null) {
                    v0_0 = 2131365390;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365390));
                    if (v8_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemFunctionGroupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p9), v7_1, v8_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemFunctionGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemFunctionGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemFunctionGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemFunctionGroupBinding v2_1 = p2.inflate(2131559585, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemFunctionGroupBinding.bind(v2_1);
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
