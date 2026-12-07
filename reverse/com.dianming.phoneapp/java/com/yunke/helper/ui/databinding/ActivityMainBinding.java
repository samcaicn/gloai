package com.yunke.helper.ui.databinding;
public final class ActivityMainBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout container;
    public final androidx.fragment.app.FragmentContainerView navHostFragmentActivityMain;
    public final com.yunke.view.bottomNavigationView.BottomNavigationViewEx navView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ActivityMainBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.fragment.app.FragmentContainerView p3, com.yunke.view.bottomNavigationView.BottomNavigationViewEx p4)
    {
        this.rootView = p1;
        this.container = p2;
        this.navHostFragmentActivityMain = p3;
        this.navView = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityMainBinding bind(android.view.View p4)
    {
        String v1_1 = 2131364155;
        androidx.fragment.app.FragmentContainerView v2_1 = ((androidx.fragment.app.FragmentContainerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364155));
        if (v2_1 != null) {
            v1_1 = 2131364157;
            com.yunke.view.bottomNavigationView.BottomNavigationViewEx v3_0 = ((com.yunke.view.bottomNavigationView.BottomNavigationViewEx) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364157));
            if (v3_0 != null) {
                return new com.yunke.helper.ui.databinding.ActivityMainBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), ((androidx.constraintlayout.widget.ConstraintLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.helper.ui.databinding.ActivityMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityMainBinding v2_1 = p2.inflate(2131558598, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityMainBinding.bind(v2_1);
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
