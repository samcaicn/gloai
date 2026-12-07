package com.yunke.aioutbound.databinding;
public final class FragmentClueListBinding implements androidx.viewbinding.ViewBinding {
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
    public final android.widget.TextView tvCreateTask;
    public final android.widget.TextView tvNull;
    public final android.widget.TextView tvSelectedCount;
    public final android.widget.TextView tvTabClue;
    public final android.widget.TextView tvTabContact;

    private FragmentClueListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.CheckBox p3, android.widget.EditText p4, android.view.View p5, android.view.View p6, android.widget.ImageView p7, android.widget.ImageView p8, androidx.recyclerview.widget.RecyclerView p9, com.scwang.smart.refresh.layout.SmartRefreshLayout p10, android.widget.LinearLayout p11, android.widget.LinearLayout p12, android.widget.LinearLayout p13, android.widget.LinearLayout p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19)
    {
        this.rootView = p1;
        this.bottomBar = p2;
        this.cbAllSelect = p3;
        this.etSearch = p4;
        this.indicatorClue = p5;
        this.indicatorContact = p6;
        this.ivFilter = p7;
        this.ivSort = p8;
        this.recyclerView = p9;
        this.refreshLayout = p10;
        this.searchBar = p11;
        this.tabBar = p12;
        this.tabClueWrap = p13;
        this.tabContactWrap = p14;
        this.tvCreateTask = p15;
        this.tvNull = p16;
        this.tvSelectedCount = p17;
        this.tvTabClue = p18;
        this.tvTabContact = p19;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentClueListBinding bind(android.view.View p23)
    {
        int v1_0 = jo3.bottomBar;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
        if (v5_1 != null) {
            v1_0 = jo3.cbAllSelect;
            android.widget.CheckBox v6_1 = ((android.widget.CheckBox) ww4.a(v1_0, p23));
            if (v6_1 != null) {
                v1_0 = jo3.etSearch;
                android.widget.EditText v7_1 = ((android.widget.EditText) ww4.a(v1_0, p23));
                if (v7_1 != null) {
                    v1_0 = jo3.indicatorClue;
                    android.view.View v8 = ww4.a(v1_0, p23);
                    if (v8 != null) {
                        v1_0 = jo3.indicatorContact;
                        android.view.View v9 = ww4.a(v1_0, p23);
                        if (v9 != null) {
                            v1_0 = jo3.ivFilter;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) ww4.a(v1_0, p23));
                            if (v10_1 != null) {
                                v1_0 = jo3.ivSort;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) ww4.a(v1_0, p23));
                                if (v11_1 != null) {
                                    v1_0 = jo3.recyclerView;
                                    androidx.recyclerview.widget.RecyclerView v12_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p23));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.refreshLayout;
                                        com.scwang.smart.refresh.layout.SmartRefreshLayout v13_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v1_0, p23));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.searchBar;
                                            android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tabBar;
                                                android.widget.LinearLayout v15_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tabClueWrap;
                                                    android.widget.LinearLayout v16_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tabContactWrap;
                                                        android.widget.LinearLayout v17_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tvCreateTask;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.tvNull;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.tvSelectedCount;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = jo3.tvTabClue;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = jo3.tvTabContact;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                            if (v22_1 != null) {
                                                                                return new com.yunke.aioutbound.databinding.FragmentClueListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p23), v5_1, v6_1, v7_1, v8, v9, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1);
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
        mv4.b("Missing required view with ID: ".concat(p23.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentClueListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentClueListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentClueListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentClueListBinding v2_1 = p2.inflate(ap3.fragment_clue_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentClueListBinding.bind(v2_1);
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
