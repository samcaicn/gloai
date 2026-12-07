package com.yunke.aioutbound.databinding;
public final class FragmentSkbListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Barrier barrierTop;
    public final android.widget.LinearLayout bottomBar;
    public final android.widget.CheckBox cbAllSelect;
    public final android.widget.EditText etSearch;
    public final android.view.View indicatorClue;
    public final android.view.View indicatorContact;
    public final android.widget.ImageView ivFilter;
    public final android.widget.ImageView ivSort;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.LinearLayout searchBar;
    public final android.widget.LinearLayout tabBar;
    public final android.widget.LinearLayout tabClueWrap;
    public final android.widget.LinearLayout tabContactWrap;
    public final android.widget.TextView tvContactTotal;
    public final android.widget.TextView tvCreateTask;
    public final android.widget.TextView tvNull;
    public final android.widget.TextView tvSelectedCount;
    public final android.widget.TextView tvTabClue;
    public final android.widget.TextView tvTabContact;

    private FragmentSkbListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Barrier p2, android.widget.LinearLayout p3, android.widget.CheckBox p4, android.widget.EditText p5, android.view.View p6, android.view.View p7, android.widget.ImageView p8, android.widget.ImageView p9, androidx.recyclerview.widget.RecyclerView p10, com.scwang.smart.refresh.layout.SmartRefreshLayout p11, android.widget.LinearLayout p12, android.widget.LinearLayout p13, android.widget.LinearLayout p14, android.widget.LinearLayout p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21)
    {
        this.rootView = p1;
        this.barrierTop = p2;
        this.bottomBar = p3;
        this.cbAllSelect = p4;
        this.etSearch = p5;
        this.indicatorClue = p6;
        this.indicatorContact = p7;
        this.ivFilter = p8;
        this.ivSort = p9;
        this.recyclerView = p10;
        this.refreshLayout = p11;
        this.searchBar = p12;
        this.tabBar = p13;
        this.tabClueWrap = p14;
        this.tabContactWrap = p15;
        this.tvContactTotal = p16;
        this.tvCreateTask = p17;
        this.tvNull = p18;
        this.tvSelectedCount = p19;
        this.tvTabClue = p20;
        this.tvTabContact = p21;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentSkbListBinding bind(android.view.View p25)
    {
        int v1_0 = jo3.barrierTop;
        androidx.constraintlayout.widget.Barrier v5_1 = ((androidx.constraintlayout.widget.Barrier) ww4.a(v1_0, p25));
        if (v5_1 != null) {
            v1_0 = jo3.bottomBar;
            android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p25));
            if (v6_1 != null) {
                v1_0 = jo3.cbAllSelect;
                android.widget.CheckBox v7_1 = ((android.widget.CheckBox) ww4.a(v1_0, p25));
                if (v7_1 != null) {
                    v1_0 = jo3.etSearch;
                    android.widget.EditText v8_1 = ((android.widget.EditText) ww4.a(v1_0, p25));
                    if (v8_1 != null) {
                        v1_0 = jo3.indicatorClue;
                        android.view.View v9 = ww4.a(v1_0, p25);
                        if (v9 != null) {
                            v1_0 = jo3.indicatorContact;
                            android.view.View v10 = ww4.a(v1_0, p25);
                            if (v10 != null) {
                                v1_0 = jo3.ivFilter;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) ww4.a(v1_0, p25));
                                if (v11_1 != null) {
                                    v1_0 = jo3.ivSort;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) ww4.a(v1_0, p25));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.recyclerView;
                                        androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p25));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.refreshLayout;
                                            com.scwang.smart.refresh.layout.SmartRefreshLayout v14_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v1_0, p25));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.searchBar;
                                                android.widget.LinearLayout v15_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p25));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tabBar;
                                                    android.widget.LinearLayout v16_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p25));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tabClueWrap;
                                                        android.widget.LinearLayout v17_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p25));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tabContactWrap;
                                                            android.widget.LinearLayout v18_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p25));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.tvContactTotal;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.tvCreateTask;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = jo3.tvNull;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = jo3.tvSelectedCount;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = jo3.tvTabClue;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = jo3.tvTabContact;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) ww4.a(v1_0, p25));
                                                                                    if (v24_1 != null) {
                                                                                        return new com.yunke.aioutbound.databinding.FragmentSkbListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p25), v5_1, v6_1, v7_1, v8_1, v9, v10, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1);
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
        }
        mv4.b("Missing required view with ID: ".concat(p25.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentSkbListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentSkbListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentSkbListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentSkbListBinding v2_1 = p2.inflate(ap3.fragment_skb_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentSkbListBinding.bind(v2_1);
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
