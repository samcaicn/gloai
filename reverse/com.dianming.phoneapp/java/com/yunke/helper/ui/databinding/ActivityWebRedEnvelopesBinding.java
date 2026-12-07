package com.yunke.helper.ui.databinding;
public final class ActivityWebRedEnvelopesBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clContainer;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;

    private ActivityWebRedEnvelopesBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.view.TitlebarUI p3)
    {
        this.rootView = p1;
        this.clContainer = p2;
        this.titlebar = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding v0_0 = 2131362325;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131362325));
        if (v1_2 != null) {
            v0_0 = 2131364893;
            com.yunke.view.TitlebarUI v2_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364893));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding v2_1 = p2.inflate(2131558696, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding.bind(v2_1);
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
