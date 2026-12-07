package com.yunke.home.databinding;
public final class ViewChooseMaterialEnterBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvBadgeCount;
    public final androidx.appcompat.widget.AppCompatTextView tvTitle;

    private ViewChooseMaterialEnterBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, androidx.appcompat.widget.AppCompatTextView p3, androidx.appcompat.widget.AppCompatTextView p4)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.tvBadgeCount = p3;
        this.tvTitle = p4;
        return;
    }

    public static com.yunke.home.databinding.ViewChooseMaterialEnterBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.ViewChooseMaterialEnterBinding v0_0 = com.yunke.home.R$id.ivIcon;
        String v1_2 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tvBadgeCount;
            androidx.appcompat.widget.AppCompatTextView v2_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tvTitle;
                androidx.appcompat.widget.AppCompatTextView v3_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.ViewChooseMaterialEnterBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ViewChooseMaterialEnterBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ViewChooseMaterialEnterBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ViewChooseMaterialEnterBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ViewChooseMaterialEnterBinding v2_1 = p2.inflate(com.yunke.home.R$layout.view_choose_material_enter, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ViewChooseMaterialEnterBinding.bind(v2_1);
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
