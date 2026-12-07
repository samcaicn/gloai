package com.yunke.aioutbound.databinding;
public final class FragmentDialBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Barrier barrierTopEnd;
    public final android.widget.LinearLayout dialLayout;
    public final android.widget.ImageButton ibBluetooth;
    public final android.widget.ImageButton ibCustomTask;
    public final android.widget.ImageButton ibDelete;
    public final android.widget.ImageButton ibDial;
    public final android.widget.ImageButton ibSms;
    public final android.widget.ImageButton ibTutu;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final com.scwang.smart.refresh.layout.SmartRefreshLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvDial;
    public final com.yunke.aioutbound.databinding.ViewSearchBinding searchView;
    public final android.widget.TextView tvNull;
    public final android.widget.TextView tvPhone;

    private FragmentDialBinding(com.scwang.smart.refresh.layout.SmartRefreshLayout p1, androidx.constraintlayout.widget.Barrier p2, android.widget.LinearLayout p3, android.widget.ImageButton p4, android.widget.ImageButton p5, android.widget.ImageButton p6, android.widget.ImageButton p7, android.widget.ImageButton p8, android.widget.ImageButton p9, androidx.recyclerview.widget.RecyclerView p10, com.scwang.smart.refresh.layout.SmartRefreshLayout p11, androidx.recyclerview.widget.RecyclerView p12, com.yunke.aioutbound.databinding.ViewSearchBinding p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.barrierTopEnd = p2;
        this.dialLayout = p3;
        this.ibBluetooth = p4;
        this.ibCustomTask = p5;
        this.ibDelete = p6;
        this.ibDial = p7;
        this.ibSms = p8;
        this.ibTutu = p9;
        this.recyclerView = p10;
        this.refreshLayout = p11;
        this.rvDial = p12;
        this.searchView = p13;
        this.tvNull = p14;
        this.tvPhone = p15;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentDialBinding bind(android.view.View p19)
    {
        int v1_0 = jo3.barrierTopEnd;
        androidx.constraintlayout.widget.Barrier v5_1 = ((androidx.constraintlayout.widget.Barrier) ww4.a(v1_0, p19));
        if (v5_1 != null) {
            v1_0 = jo3.dialLayout;
            android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p19));
            if (v6_1 != null) {
                v1_0 = jo3.ibBluetooth;
                android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v1_0, p19));
                if (v7_1 != null) {
                    v1_0 = jo3.ibCustomTask;
                    android.widget.ImageButton v8_1 = ((android.widget.ImageButton) ww4.a(v1_0, p19));
                    if (v8_1 != null) {
                        v1_0 = jo3.ibDelete;
                        android.widget.ImageButton v9_1 = ((android.widget.ImageButton) ww4.a(v1_0, p19));
                        if (v9_1 != null) {
                            v1_0 = jo3.ibDial;
                            android.widget.ImageButton v10_1 = ((android.widget.ImageButton) ww4.a(v1_0, p19));
                            if (v10_1 != null) {
                                v1_0 = jo3.ibSms;
                                android.widget.ImageButton v11_1 = ((android.widget.ImageButton) ww4.a(v1_0, p19));
                                if (v11_1 != null) {
                                    v1_0 = jo3.ibTutu;
                                    android.widget.ImageButton v12_1 = ((android.widget.ImageButton) ww4.a(v1_0, p19));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.recyclerView;
                                        androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p19));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.rvDial;
                                            androidx.recyclerview.widget.RecyclerView v15_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p19));
                                            if (v15_1 != null) {
                                                v1_0 = jo3.searchView;
                                                android.view.View v2_9 = ww4.a(v1_0, p19);
                                                if (v2_9 != null) {
                                                    com.yunke.aioutbound.databinding.ViewSearchBinding v16 = com.yunke.aioutbound.databinding.ViewSearchBinding.bind(v2_9);
                                                    v1_0 = jo3.tvNull;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                    if (v17_1 != null) {
                                                        v1_0 = jo3.tvPhone;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                        if (v18_1 != null) {
                                                            return new com.yunke.aioutbound.databinding.FragmentDialBinding(((com.scwang.smart.refresh.layout.SmartRefreshLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, ((com.scwang.smart.refresh.layout.SmartRefreshLayout) p19), v15_1, v16, v17_1, v18_1);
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
        mv4.b("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentDialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentDialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentDialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentDialBinding v2_1 = p2.inflate(ap3.fragment_dial, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentDialBinding.bind(v2_1);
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
