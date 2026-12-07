package com.yunke.home.databinding;
public final class FragmentAiNumericalEmployeesBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout srlRefresh;

    private FragmentAiNumericalEmployeesBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p3)
    {
        this.rootView = p1;
        this.rv = p2;
        this.srlRefresh = p3;
        return;
    }

    public static com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding v0_0 = com.yunke.home.R$id.rv;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.srl_refresh;
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout v2_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_ai_numerical_employees, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding.bind(v2_1);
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
