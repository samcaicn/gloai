package com.yunke.aioutbound.databinding;
public final class ActivitySkbClueDetailBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.core.widget.NestedScrollView rootView;
    public final android.widget.TextView tvCompany;
    public final android.widget.TextView tvCreateTask;
    public final android.widget.TextView tvCreateTime;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvPosition;
    public final android.widget.TextView tvRecentCall;

    private ActivitySkbClueDetailBinding(androidx.core.widget.NestedScrollView p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.tvCompany = p2;
        this.tvCreateTask = p3;
        this.tvCreateTime = p4;
        this.tvName = p5;
        this.tvPhone = p6;
        this.tvPosition = p7;
        this.tvRecentCall = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.tv_company;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.tv_create_task;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.tv_create_time;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_name;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tv_phone;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tv_position;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tv_recent_call;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding(((androidx.core.widget.NestedScrollView) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding v2_1 = p2.inflate(ap3.activity_skb_clue_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySkbClueDetailBinding.bind(v2_1);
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
