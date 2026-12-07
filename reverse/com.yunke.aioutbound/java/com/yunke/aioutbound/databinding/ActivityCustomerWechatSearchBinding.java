package com.yunke.aioutbound.databinding;
public final class ActivityCustomerWechatSearchBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etInput;
    public final android.widget.LinearLayout llLiner;
    public final android.widget.RelativeLayout rlBottom;
    public final android.widget.RelativeLayout rlTop;
    private final android.widget.RelativeLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvList;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout smartLayout;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvQuding;

    private ActivityCustomerWechatSearchBinding(android.widget.RelativeLayout p1, android.widget.EditText p2, android.widget.LinearLayout p3, android.widget.RelativeLayout p4, android.widget.RelativeLayout p5, androidx.recyclerview.widget.RecyclerView p6, com.scwang.smart.refresh.layout.SmartRefreshLayout p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.etInput = p2;
        this.llLiner = p3;
        this.rlBottom = p4;
        this.rlTop = p5;
        this.rvList = p6;
        this.smartLayout = p7;
        this.tvCancel = p8;
        this.tvQuding = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.et_input;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.ll_liner;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.rl_bottom;
                android.widget.RelativeLayout v6_1 = ((android.widget.RelativeLayout) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.rl_top;
                    android.widget.RelativeLayout v7_1 = ((android.widget.RelativeLayout) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.rv_list;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.smart_layout;
                            com.scwang.smart.refresh.layout.SmartRefreshLayout v9_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.tv_cancel;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tv_quding;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding(((android.widget.RelativeLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding v2_1 = p2.inflate(ap3.activity_customer_wechat_search, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
