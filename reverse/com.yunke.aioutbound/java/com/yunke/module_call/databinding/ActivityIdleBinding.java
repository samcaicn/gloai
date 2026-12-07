package com.yunke.module_call.databinding;
public final class ActivityIdleBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btSave;
    public final androidx.recyclerview.widget.RecyclerView dataRv;
    public final com.yunke.module_call.databinding.WindowWheelDateBinding dateLayout;
    public final android.widget.EditText etSummary;
    public final android.widget.LinearLayout extractInfoContainer;
    public final android.widget.LinearLayout extractInfoLayout;
    public final com.yunke.module_call.databinding.WindowIdleGroupBinding groupLayout;
    public final android.widget.ImageButton ibBack;
    public final android.widget.ImageView ivWeixin;
    public final android.widget.LinearLayout llAnalyzeResult;
    public final com.yunke.module_base.databinding.DialogLoadingBinding loadingLayout;
    public final com.yunke.module_call.databinding.WindowIdleGroupBinding progressLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView tagRv;
    public final android.widget.TextView tvCompany;
    public final android.widget.TextView tvInterference;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNext;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvSubmit;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvUsage;
    public final android.widget.TextView tvWechat;
    public final androidx.recyclerview.widget.RecyclerView typeRv;

    private ActivityIdleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.recyclerview.widget.RecyclerView p3, com.yunke.module_call.databinding.WindowWheelDateBinding p4, android.widget.EditText p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, com.yunke.module_call.databinding.WindowIdleGroupBinding p8, android.widget.ImageButton p9, android.widget.ImageView p10, android.widget.LinearLayout p11, com.yunke.module_base.databinding.DialogLoadingBinding p12, com.yunke.module_call.databinding.WindowIdleGroupBinding p13, androidx.recyclerview.widget.RecyclerView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, androidx.recyclerview.widget.RecyclerView p24)
    {
        this.rootView = p1;
        this.btSave = p2;
        this.dataRv = p3;
        this.dateLayout = p4;
        this.etSummary = p5;
        this.extractInfoContainer = p6;
        this.extractInfoLayout = p7;
        this.groupLayout = p8;
        this.ibBack = p9;
        this.ivWeixin = p10;
        this.llAnalyzeResult = p11;
        this.loadingLayout = p12;
        this.progressLayout = p13;
        this.tagRv = p14;
        this.tvCompany = p15;
        this.tvInterference = p16;
        this.tvName = p17;
        this.tvNext = p18;
        this.tvPhone = p19;
        this.tvSubmit = p20;
        this.tvTitle = p21;
        this.tvUsage = p22;
        this.tvWechat = p23;
        this.typeRv = p24;
        return;
    }

    public static com.yunke.module_call.databinding.ActivityIdleBinding bind(android.view.View p28)
    {
        int v1_0 = com.yunke.module_call.R$id.btSave;
        android.widget.Button v5_1 = ((android.widget.Button) ww4.a(v1_0, p28));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.dataRv;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p28));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.dateLayout;
                android.view.View v2_6 = ww4.a(v1_0, p28);
                if (v2_6 != null) {
                    com.yunke.module_call.databinding.WindowWheelDateBinding v7 = com.yunke.module_call.databinding.WindowWheelDateBinding.bind(v2_6);
                    v1_0 = com.yunke.module_call.R$id.etSummary;
                    android.widget.EditText v8_1 = ((android.widget.EditText) ww4.a(v1_0, p28));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.extractInfoContainer;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p28));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.extractInfoLayout;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p28));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.groupLayout;
                                android.view.View v2_11 = ww4.a(v1_0, p28);
                                if (v2_11 != null) {
                                    com.yunke.module_call.databinding.WindowIdleGroupBinding v11 = com.yunke.module_call.databinding.WindowIdleGroupBinding.bind(v2_11);
                                    v1_0 = com.yunke.module_call.R$id.ibBack;
                                    android.widget.ImageButton v12_1 = ((android.widget.ImageButton) ww4.a(v1_0, p28));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.iv_weixin;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) ww4.a(v1_0, p28));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.llAnalyzeResult;
                                            android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p28));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.loadingLayout;
                                                android.view.View v2_15 = ww4.a(v1_0, p28);
                                                if (v2_15 != null) {
                                                    com.yunke.module_base.databinding.DialogLoadingBinding v15 = com.yunke.module_base.databinding.DialogLoadingBinding.bind(v2_15);
                                                    v1_0 = com.yunke.module_call.R$id.progressLayout;
                                                    android.view.View v2_16 = ww4.a(v1_0, p28);
                                                    if (v2_16 != null) {
                                                        com.yunke.module_call.databinding.WindowIdleGroupBinding v16 = com.yunke.module_call.databinding.WindowIdleGroupBinding.bind(v2_16);
                                                        v1_0 = com.yunke.module_call.R$id.tagRv;
                                                        androidx.recyclerview.widget.RecyclerView v17_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p28));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.tvCompany;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.module_call.R$id.tvInterference;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.module_call.R$id.tvName;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.module_call.R$id.tvNext;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.module_call.R$id.tvPhone;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.module_call.R$id.tvSubmit;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.module_call.R$id.tvTitle;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.module_call.R$id.tvUsage;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.module_call.R$id.tvWechat;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) ww4.a(v1_0, p28));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.module_call.R$id.typeRv;
                                                                                                androidx.recyclerview.widget.RecyclerView v27_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p28));
                                                                                                if (v27_1 != null) {
                                                                                                    return new com.yunke.module_call.databinding.ActivityIdleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p28), v5_1, v6_1, v7, v8_1, v9_1, v10_1, v11, v12_1, v13_1, v14_1, v15, v16, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1);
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
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p28.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ActivityIdleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ActivityIdleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ActivityIdleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ActivityIdleBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.activity_idle, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ActivityIdleBinding.bind(v2_1);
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
