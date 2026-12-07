package com.yunke.helper.ui.databinding;
public final class ActivityNewMainBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.compose.ui.platform.ComposeView composeBottomBar;
    public final androidx.compose.ui.platform.ComposeView composeTaskOverlay;
    public final androidx.fragment.app.FragmentContainerView newNavFragment;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ActivityNewMainBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.compose.ui.platform.ComposeView p2, androidx.compose.ui.platform.ComposeView p3, androidx.fragment.app.FragmentContainerView p4)
    {
        this.rootView = p1;
        this.composeBottomBar = p2;
        this.composeTaskOverlay = p3;
        this.newNavFragment = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMainBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ActivityNewMainBinding v0_0 = 2131362823;
        String v1_2 = ((androidx.compose.ui.platform.ComposeView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362823));
        if (v1_2 != null) {
            v0_0 = 2131362825;
            androidx.compose.ui.platform.ComposeView v2_1 = ((androidx.compose.ui.platform.ComposeView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362825));
            if (v2_1 != null) {
                v0_0 = 2131364173;
                androidx.fragment.app.FragmentContainerView v3_1 = ((androidx.fragment.app.FragmentContainerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364173));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ActivityNewMainBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityNewMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityNewMainBinding v2_1 = p2.inflate(2131558616, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityNewMainBinding.bind(v2_1);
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
