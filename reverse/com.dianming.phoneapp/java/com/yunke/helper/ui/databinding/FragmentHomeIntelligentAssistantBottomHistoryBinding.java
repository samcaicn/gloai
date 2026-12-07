package com.yunke.helper.ui.databinding;
public final class FragmentHomeIntelligentAssistantBottomHistoryBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout srlRefresh;

    private FragmentHomeIntelligentAssistantBottomHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p3)
    {
        this.rootView = p1;
        this.rv = p2;
        this.srlRefresh = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding v0_0 = 2131364389;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364389));
        if (v1_2 != null) {
            v0_0 = 2131364703;
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout v2_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364703));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding v2_1 = p2.inflate(2131559190, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding.bind(v2_1);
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
