package com.yunke.home.databinding;
public final class DialogChooseMaterialDurationBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomSheet;
    public final android.widget.ImageView ivClosed;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMaterialList;
    public final android.widget.TextView tvTitle;

    private DialogChooseMaterialDurationBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.ivClosed = p3;
        this.rvMaterialList = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.home.databinding.DialogChooseMaterialDurationBinding bind(android.view.View p6)
    {
        com.yunke.home.databinding.DialogChooseMaterialDurationBinding v0_0 = com.yunke.home.R$id.iv_closed;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.rv_material_list;
            androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_title;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
                if (v5_1 != null) {
                    return new com.yunke.home.databinding.DialogChooseMaterialDurationBinding(((androidx.constraintlayout.widget.ConstraintLayout) p6), ((androidx.constraintlayout.widget.ConstraintLayout) p6), v3_1, v4_1, v5_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p6.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogChooseMaterialDurationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChooseMaterialDurationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChooseMaterialDurationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChooseMaterialDurationBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_choose_material_duration, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChooseMaterialDurationBinding.bind(v2_1);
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
