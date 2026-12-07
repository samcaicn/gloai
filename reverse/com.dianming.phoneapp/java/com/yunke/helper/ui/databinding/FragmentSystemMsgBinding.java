package com.yunke.helper.ui.databinding;
public final class FragmentSystemMsgBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMsg;
    public final com.yunke.view.PTRefresh srlRefresh;

    private FragmentSystemMsgBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.view.PTRefresh p3)
    {
        this.rootView = p1;
        this.rvMsg = p2;
        this.srlRefresh = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentSystemMsgBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.FragmentSystemMsgBinding v0_0 = 2131364417;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364417));
        if (v1_2 != null) {
            v0_0 = 2131364703;
            com.yunke.view.PTRefresh v2_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364703));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.FragmentSystemMsgBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentSystemMsgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentSystemMsgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentSystemMsgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentSystemMsgBinding v2_1 = p2.inflate(2131559219, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentSystemMsgBinding.bind(v2_1);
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
