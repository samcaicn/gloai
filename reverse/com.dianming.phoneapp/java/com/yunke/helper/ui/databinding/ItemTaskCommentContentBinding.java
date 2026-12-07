package com.yunke.helper.ui.databinding;
public final class ItemTaskCommentContentBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText edit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slClear;
    public final com.lihang.ShadowLayout slDelete;

    private ItemTaskCommentContentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4)
    {
        this.rootView = p1;
        this.edit = p2;
        this.slClear = p3;
        this.slDelete = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskCommentContentBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskCommentContentBinding v0_0 = 2131362946;
        String v1_2 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362946));
        if (v1_2 != null) {
            v0_0 = 2131364585;
            com.lihang.ShadowLayout v2_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364585));
            if (v2_1 != null) {
                v0_0 = 2131364598;
                com.lihang.ShadowLayout v3_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364598));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemTaskCommentContentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskCommentContentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskCommentContentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskCommentContentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskCommentContentBinding v2_1 = p2.inflate(2131559705, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskCommentContentBinding.bind(v2_1);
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
