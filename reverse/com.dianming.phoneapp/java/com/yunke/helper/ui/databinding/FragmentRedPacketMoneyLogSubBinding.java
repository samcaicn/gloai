package com.yunke.helper.ui.databinding;
public final class FragmentRedPacketMoneyLogSubBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBalance;
    private final com.yunke.view.PTRefresh rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTaskMoney;
    public final com.yunke.view.PTRefresh srlMoney;
    public final android.widget.TextView tvDescribe;
    public final android.widget.TextView tvMoney;
    public final android.widget.TextView tvTaskStart;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvUnit;
    public final android.view.View vStation;

    private FragmentRedPacketMoneyLogSubBinding(com.yunke.view.PTRefresh p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3, com.yunke.view.PTRefresh p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.view.View p10)
    {
        this.rootView = p1;
        this.clBalance = p2;
        this.rvTaskMoney = p3;
        this.srlMoney = p4;
        this.tvDescribe = p5;
        this.tvMoney = p6;
        this.tvTaskStart = p7;
        this.tvTitle = p8;
        this.tvUnit = p9;
        this.vStation = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentRedPacketMoneyLogSubBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362256;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362256));
        if (v4_1 != null) {
            v0_0 = 2131364437;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364437));
            if (v5_0 != null) {
                v0_0 = 2131365281;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365281));
                if (v7_1 != null) {
                    v0_0 = 2131365549;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365549));
                    if (v8_1 != null) {
                        v0_0 = 2131365984;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365984));
                        if (v9_1 != null) {
                            v0_0 = 2131366050;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366050));
                            if (v10_1 != null) {
                                v0_0 = 2131366105;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366105));
                                if (v11_1 != null) {
                                    v0_0 = 2131366279;
                                    android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366279);
                                    if (v12 != null) {
                                        return new com.yunke.helper.ui.databinding.FragmentRedPacketMoneyLogSubBinding(((com.yunke.view.PTRefresh) p13), v4_1, v5_0, ((com.yunke.view.PTRefresh) p13), v7_1, v8_1, v9_1, v10_1, v11_1, v12);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentRedPacketMoneyLogSubBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentRedPacketMoneyLogSubBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentRedPacketMoneyLogSubBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentRedPacketMoneyLogSubBinding v2_1 = p2.inflate(2131559209, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentRedPacketMoneyLogSubBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.yunke.view.PTRefresh getRoot()
    {
        return this.rootView;
    }
}
