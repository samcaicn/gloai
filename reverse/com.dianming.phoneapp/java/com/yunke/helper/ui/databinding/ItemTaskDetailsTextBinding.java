package com.yunke.helper.ui.databinding;
public final class ItemTaskDetailsTextBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemTaskDetailsTextBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2)
    {
        this.rootView = p1;
        this.clTitle = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsTextBinding bind(android.view.View p2)
    {
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131362703));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131362703)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemTaskDetailsTextBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsTextBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskDetailsTextBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsTextBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskDetailsTextBinding v2_1 = p2.inflate(2131559709, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskDetailsTextBinding.bind(v2_1);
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
