package com.yunke.helper.ui.databinding;
public final class ActivityAdDialogWindowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivBg;
    public final android.widget.ImageView ivClosed;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ActivityAdDialogWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3)
    {
        this.rootView = p1;
        this.ivBg = p2;
        this.ivClosed = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding v0_0 = 2131363459;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363459));
        if (v1_2 != null) {
            v0_0 = 2131363491;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363491));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding v2_1 = p2.inflate(2131558450, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding.bind(v2_1);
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
