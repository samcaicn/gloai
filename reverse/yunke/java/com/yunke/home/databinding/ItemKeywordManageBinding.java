package com.yunke.home.databinding;
public final class ItemKeywordManageBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivDel;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvName;

    private ItemKeywordManageBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, androidx.appcompat.widget.AppCompatTextView p3)
    {
        this.rootView = p1;
        this.ivDel = p2;
        this.tvName = p3;
        return;
    }

    public static com.yunke.home.databinding.ItemKeywordManageBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.ItemKeywordManageBinding v0_0 = com.yunke.home.R$id.ivDel;
        String v1_2 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tvName;
            androidx.appcompat.widget.AppCompatTextView v2_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.ItemKeywordManageBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemKeywordManageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemKeywordManageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemKeywordManageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemKeywordManageBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_keyword_manage, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemKeywordManageBinding.bind(v2_1);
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
