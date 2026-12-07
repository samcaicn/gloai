package com.yunke.aioutbound.databinding;
public final class FragmentCustomerBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomLayout;
    public final android.widget.Button btAddTask;
    public final android.widget.CheckBox cbSelect;
    public final com.yunke.aioutbound.databinding.ViewClueExpandCardBinding clueExpandCard;
    public final androidx.recyclerview.widget.RecyclerView editRv;
    public final androidx.constraintlayout.widget.ConstraintLayout filterView;
    public final android.widget.ImageView ibAdd;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final com.scwang.smart.refresh.layout.SmartRefreshLayout rootView;
    public final com.yunke.aioutbound.databinding.ViewSearchBinding searchView;
    public final androidx.recyclerview.widget.RecyclerView sideRv;
    public final androidx.constraintlayout.widget.ConstraintLayout topBg;
    public final android.widget.TextView tvAll;
    public final android.widget.TextView tvBatch;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvInterested;
    public final android.widget.TextView tvPendingFollowUp;
    public final android.widget.TextView tvSide;
    public final android.widget.TextView tvSort;
    public final android.widget.TextView tvTitle;

    private FragmentCustomerBinding(com.scwang.smart.refresh.layout.SmartRefreshLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.Button p3, android.widget.CheckBox p4, com.yunke.aioutbound.databinding.ViewClueExpandCardBinding p5, androidx.recyclerview.widget.RecyclerView p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.ImageView p8, androidx.recyclerview.widget.RecyclerView p9, com.scwang.smart.refresh.layout.SmartRefreshLayout p10, com.yunke.aioutbound.databinding.ViewSearchBinding p11, androidx.recyclerview.widget.RecyclerView p12, androidx.constraintlayout.widget.ConstraintLayout p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21)
    {
        this.rootView = p1;
        this.bottomLayout = p2;
        this.btAddTask = p3;
        this.cbSelect = p4;
        this.clueExpandCard = p5;
        this.editRv = p6;
        this.filterView = p7;
        this.ibAdd = p8;
        this.recyclerView = p9;
        this.refreshLayout = p10;
        this.searchView = p11;
        this.sideRv = p12;
        this.topBg = p13;
        this.tvAll = p14;
        this.tvBatch = p15;
        this.tvCount = p16;
        this.tvInterested = p17;
        this.tvPendingFollowUp = p18;
        this.tvSide = p19;
        this.tvSort = p20;
        this.tvTitle = p21;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentCustomerBinding bind(android.view.View p25)
    {
        int v1_0 = jo3.bottomLayout;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p25));
        if (v5_1 != null) {
            v1_0 = jo3.btAddTask;
            android.widget.Button v6_1 = ((android.widget.Button) ww4.a(v1_0, p25));
            if (v6_1 != null) {
                v1_0 = jo3.cbSelect;
                android.widget.CheckBox v7_1 = ((android.widget.CheckBox) ww4.a(v1_0, p25));
                if (v7_1 != null) {
                    v1_0 = jo3.clueExpandCard;
                    android.view.View v2_4 = ww4.a(v1_0, p25);
                    if (v2_4 != null) {
                        com.yunke.aioutbound.databinding.ViewClueExpandCardBinding v8 = com.yunke.aioutbound.databinding.ViewClueExpandCardBinding.bind(v2_4);
                        v1_0 = jo3.editRv;
                        androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p25));
                        if (v9_1 != null) {
                            v1_0 = jo3.filterView;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p25));
                            if (v10_1 != null) {
                                v1_0 = jo3.ibAdd;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) ww4.a(v1_0, p25));
                                if (v11_1 != null) {
                                    v1_0 = jo3.recyclerView;
                                    androidx.recyclerview.widget.RecyclerView v12_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p25));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.searchView;
                                        android.view.View v2_10 = ww4.a(v1_0, p25);
                                        if (v2_10 != null) {
                                            com.yunke.aioutbound.databinding.ViewSearchBinding v14 = com.yunke.aioutbound.databinding.ViewSearchBinding.bind(v2_10);
                                            v1_0 = jo3.sideRv;
                                            androidx.recyclerview.widget.RecyclerView v15_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p25));
                                            if (v15_1 != null) {
                                                v1_0 = jo3.topBg;
                                                androidx.constraintlayout.widget.ConstraintLayout v16_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p25));
                                                if (v16_1 != null) {
                                                    v1_0 = jo3.tvAll;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                    if (v17_1 != null) {
                                                        v1_0 = jo3.tvBatch;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                        if (v18_1 != null) {
                                                            v1_0 = jo3.tvCount;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                            if (v19_1 != null) {
                                                                v1_0 = jo3.tvInterested;
                                                                android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                if (v20_1 != null) {
                                                                    v1_0 = jo3.tvPendingFollowUp;
                                                                    android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                    if (v21_1 != null) {
                                                                        v1_0 = jo3.tvSide;
                                                                        android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                        if (v22_1 != null) {
                                                                            v1_0 = jo3.tvSort;
                                                                            android.widget.TextView v23_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                            if (v23_1 != null) {
                                                                                v1_0 = jo3.tvTitle;
                                                                                android.widget.TextView v24_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                                if (v24_1 != null) {
                                                                                    return new com.yunke.aioutbound.databinding.FragmentCustomerBinding(((com.scwang.smart.refresh.layout.SmartRefreshLayout) p25), v5_1, v6_1, v7_1, v8, v9_1, v10_1, v11_1, v12_1, ((com.scwang.smart.refresh.layout.SmartRefreshLayout) p25), v14, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p25.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentCustomerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentCustomerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentCustomerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentCustomerBinding v2_1 = p2.inflate(ap3.fragment_customer, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentCustomerBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRoot()
    {
        return this.rootView;
    }
}
