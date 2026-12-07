package com.yunke.aioutbound.databinding;
public final class ActivityCustomerFollowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etInput;
    public final com.google.android.material.chip.ChipGroup fbAtUsers;
    public final android.widget.LinearLayout llAtUserEmptyEntry;
    public final android.widget.LinearLayout llAtUserSelectedActions;
    public final androidx.recyclerview.widget.RecyclerView lvFujian;
    public final android.widget.RelativeLayout rlAtUserHeader;
    public final android.widget.LinearLayout rlAtUsers;
    public final android.widget.RelativeLayout rlDizhi;
    public final android.widget.RelativeLayout rlFujian;
    public final android.widget.RelativeLayout rlGenjin;
    public final android.widget.RelativeLayout rlTupian;
    private final androidx.core.widget.NestedScrollView rootView;
    public final android.widget.TextView tvAdress;
    public final android.widget.TextView tvAtUserClear;
    public final android.widget.TextView tvAtUserCountSummary;
    public final android.widget.TextView tvStrcount;
    public final androidx.recyclerview.widget.RecyclerView vImgpaper;

    private ActivityCustomerFollowBinding(androidx.core.widget.NestedScrollView p1, android.widget.EditText p2, com.google.android.material.chip.ChipGroup p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, androidx.recyclerview.widget.RecyclerView p6, android.widget.RelativeLayout p7, android.widget.LinearLayout p8, android.widget.RelativeLayout p9, android.widget.RelativeLayout p10, android.widget.RelativeLayout p11, android.widget.RelativeLayout p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, androidx.recyclerview.widget.RecyclerView p17)
    {
        this.rootView = p1;
        this.etInput = p2;
        this.fbAtUsers = p3;
        this.llAtUserEmptyEntry = p4;
        this.llAtUserSelectedActions = p5;
        this.lvFujian = p6;
        this.rlAtUserHeader = p7;
        this.rlAtUsers = p8;
        this.rlDizhi = p9;
        this.rlFujian = p10;
        this.rlGenjin = p11;
        this.rlTupian = p12;
        this.tvAdress = p13;
        this.tvAtUserClear = p14;
        this.tvAtUserCountSummary = p15;
        this.tvStrcount = p16;
        this.vImgpaper = p17;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding bind(android.view.View p21)
    {
        int v1_0 = jo3.et_input;
        android.widget.EditText v5_1 = ((android.widget.EditText) ww4.a(v1_0, p21));
        if (v5_1 != null) {
            v1_0 = jo3.fb_at_users;
            com.google.android.material.chip.ChipGroup v6_1 = ((com.google.android.material.chip.ChipGroup) ww4.a(v1_0, p21));
            if (v6_1 != null) {
                v1_0 = jo3.ll_at_user_empty_entry;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p21));
                if (v7_1 != null) {
                    v1_0 = jo3.ll_at_user_selected_actions;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p21));
                    if (v8_1 != null) {
                        v1_0 = jo3.lv_fujian;
                        androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p21));
                        if (v9_1 != null) {
                            v1_0 = jo3.rl_at_user_header;
                            android.widget.RelativeLayout v10_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p21));
                            if (v10_1 != null) {
                                v1_0 = jo3.rl_at_users;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p21));
                                if (v11_1 != null) {
                                    v1_0 = jo3.rl_dizhi;
                                    android.widget.RelativeLayout v12_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p21));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.rl_fujian;
                                        android.widget.RelativeLayout v13_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p21));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.rl_genjin;
                                            android.widget.RelativeLayout v14_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p21));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.rl_tupian;
                                                android.widget.RelativeLayout v15_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p21));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tv_adress;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tv_at_user_clear;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tv_at_user_count_summary;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.tv_strcount;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.v_imgpaper;
                                                                    androidx.recyclerview.widget.RecyclerView v20_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p21));
                                                                    if (v20_1 != null) {
                                                                        return new com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding(((androidx.core.widget.NestedScrollView) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1);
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
        mv4.b("Missing required view with ID: ".concat(p21.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding v2_1 = p2.inflate(ap3.activity_customer_follow, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCustomerFollowBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
