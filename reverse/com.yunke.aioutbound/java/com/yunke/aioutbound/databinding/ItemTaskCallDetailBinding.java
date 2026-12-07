package com.yunke.aioutbound.databinding;
public final class ItemTaskCallDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibCall;
    public final android.widget.ImageView ivCallType;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCallSeconds;
    public final android.widget.TextView tvHangUp;
    public final android.widget.TextView tvIntention;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPersonnel;
    public final android.widget.TextView tvTime;

    private ItemTaskCallDetailBinding(android.widget.LinearLayout p1, android.widget.ImageButton p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.ibCall = p2;
        this.ivCallType = p3;
        this.tvCallSeconds = p4;
        this.tvHangUp = p5;
        this.tvIntention = p6;
        this.tvName = p7;
        this.tvPersonnel = p8;
        this.tvTime = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.ibCall;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.ivCallType;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.tvCallSeconds;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.tvHangUp;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvIntention;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvName;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvPersonnel;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvTime;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding(((android.widget.LinearLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding v2_1 = p2.inflate(ap3.item_task_call_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
