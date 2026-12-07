package com.yunke.helper.ui.databinding;
public final class ActivityTaskRewardBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTaskReward;
    public final com.yunke.view.PTRefresh srlTaskReward;
    public final com.yunke.view.TitlebarUI titlebar;

    private ActivityTaskRewardBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.view.PTRefresh p3, com.yunke.view.TitlebarUI p4)
    {
        this.rootView = p1;
        this.rvTaskReward = p2;
        this.srlTaskReward = p3;
        this.titlebar = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskRewardBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ActivityTaskRewardBinding v0_0 = 2131364439;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364439));
        if (v1_2 != null) {
            v0_0 = 2131364707;
            com.yunke.view.PTRefresh v2_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364707));
            if (v2_1 != null) {
                v0_0 = 2131364893;
                com.yunke.view.TitlebarUI v3_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364893));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ActivityTaskRewardBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskRewardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTaskRewardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskRewardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTaskRewardBinding v2_1 = p2.inflate(2131558675, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTaskRewardBinding.bind(v2_1);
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
