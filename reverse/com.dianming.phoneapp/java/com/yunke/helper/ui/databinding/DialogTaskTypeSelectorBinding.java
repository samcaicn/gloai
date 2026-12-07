package com.yunke.helper.ui.databinding;
public final class DialogTaskTypeSelectorBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clFriend;
    public final androidx.constraintlayout.widget.ConstraintLayout clGroup;
    public final android.widget.ImageView ivClose;
    public final android.widget.ImageView ivFriend;
    public final android.widget.ImageView ivGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private DialogTaskTypeSelectorBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6)
    {
        this.rootView = p1;
        this.clFriend = p2;
        this.clGroup = p3;
        this.ivClose = p4;
        this.ivFriend = p5;
        this.ivGroup = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogTaskTypeSelectorBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362394;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362394));
        if (v4_1 != null) {
            v0_0 = 2131362401;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362401));
            if (v5_0 != null) {
                v0_0 = 2131363490;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363490));
                if (v6_1 != null) {
                    v0_0 = 2131363556;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363556));
                    if (v7_1 != null) {
                        v0_0 = 2131363564;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363564));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.DialogTaskTypeSelectorBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogTaskTypeSelectorBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogTaskTypeSelectorBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogTaskTypeSelectorBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogTaskTypeSelectorBinding v2_1 = p2.inflate(2131559141, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogTaskTypeSelectorBinding.bind(v2_1);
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
