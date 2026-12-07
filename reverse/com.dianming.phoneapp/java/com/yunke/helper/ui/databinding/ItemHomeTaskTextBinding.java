package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskTextBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    private final com.lihang.ShadowLayout rootView;

    private ItemHomeTaskTextBinding(com.lihang.ShadowLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2)
    {
        this.rootView = p1;
        this.clTitle = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskTextBinding bind(android.view.View p2)
    {
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131362703));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131362703)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemHomeTaskTextBinding(((com.lihang.ShadowLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskTextBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskTextBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskTextBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskTextBinding v2_1 = p2.inflate(2131559621, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskTextBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.lihang.ShadowLayout getRoot()
    {
        return this.rootView;
    }
}
