package com.yunke.aioutbound.databinding;
public final class ActivityCustomerChatBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llTab0;
    public final android.widget.LinearLayout llTab1;
    public final android.widget.LinearLayout llTab2;
    public final android.widget.LinearLayout llTabs;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvTab0;
    public final android.widget.TextView tvTab1;
    public final android.widget.TextView tvTab2;
    public final android.view.View vTab0;
    public final android.view.View vTab1;
    public final android.view.View vTab2;
    public final android.webkit.WebView webView;

    private ActivityCustomerChatBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.view.View p9, android.view.View p10, android.view.View p11, android.webkit.WebView p12)
    {
        this.rootView = p1;
        this.llTab0 = p2;
        this.llTab1 = p3;
        this.llTab2 = p4;
        this.llTabs = p5;
        this.tvTab0 = p6;
        this.tvTab1 = p7;
        this.tvTab2 = p8;
        this.vTab0 = p9;
        this.vTab1 = p10;
        this.vTab2 = p11;
        this.webView = p12;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerChatBinding bind(android.view.View p15)
    {
        int v0_0 = jo3.llTab0;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
        if (v4_1 != null) {
            v0_0 = jo3.llTab1;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
            if (v5_0 != null) {
                v0_0 = jo3.llTab2;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
                if (v6_1 != null) {
                    v0_0 = jo3.llTabs;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTab0;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvTab1;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvTab2;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                if (v10_1 != null) {
                                    v0_0 = jo3.vTab0;
                                    android.view.View v11 = ww4.a(v0_0, p15);
                                    if (v11 != null) {
                                        v0_0 = jo3.vTab1;
                                        android.view.View v12 = ww4.a(v0_0, p15);
                                        if (v12 != null) {
                                            v0_0 = jo3.vTab2;
                                            android.view.View v13 = ww4.a(v0_0, p15);
                                            if (v13 != null) {
                                                v0_0 = jo3.webView;
                                                android.webkit.WebView v14_1 = ((android.webkit.WebView) ww4.a(v0_0, p15));
                                                if (v14_1 != null) {
                                                    return new com.yunke.aioutbound.databinding.ActivityCustomerChatBinding(((android.widget.LinearLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11, v12, v13, v14_1);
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
        mv4.b("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerChatBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCustomerChatBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerChatBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCustomerChatBinding v2_1 = p2.inflate(ap3.activity_customer_chat, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCustomerChatBinding.bind(v2_1);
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
