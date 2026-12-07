package com.yunke.aioutbound.databinding;
public final class ViewAssistantCheckCardBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivAssistantIcon;
    public final android.widget.LinearLayout llAssistantStatus;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAssistantDetect;
    public final android.widget.TextView tvAssistantDownload;
    public final android.widget.TextView tvAssistantStatus;
    public final android.widget.TextView tvAssistantTitle;
    public final android.view.View viewAssistantStatusDot;

    private ViewAssistantCheckCardBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.LinearLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.ivAssistantIcon = p2;
        this.llAssistantStatus = p3;
        this.tvAssistantDetect = p4;
        this.tvAssistantDownload = p5;
        this.tvAssistantStatus = p6;
        this.tvAssistantTitle = p7;
        this.viewAssistantStatusDot = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.ivAssistantIcon;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.llAssistantStatus;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.tvAssistantDetect;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tvAssistantDownload;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvAssistantStatus;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvAssistantTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.viewAssistantStatusDot;
                                android.view.View v10 = ww4.a(v0_0, p11);
                                if (v10 != null) {
                                    return new com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10);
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

    public static com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding v2_1 = p2.inflate(ap3.view_assistant_check_card, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding.bind(v2_1);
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
