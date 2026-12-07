package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerChatActivity extends com.yunke.module_base.view.activity.web.BaseWebActivity {
    public static final synthetic int d;
    public java.util.List a;
    public java.util.List b;
    public int c;

    public CustomerChatActivity()
    {
        this.a = kotlin.collections.CollectionsKt.emptyList();
        this.b = kotlin.collections.CollectionsKt.emptyList();
        this.c = -1;
        return;
    }

    public final android.webkit.WebView getWebView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerChatBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.webView;
        }
    }

    public final void initData()
    {
        int v0_8 = this.getIntent().getStringArrayListExtra("titles");
        if (v0_8 == 0) {
            v0_8 = kotlin.collections.CollectionsKt.emptyList();
        }
        this.a = v0_8;
        int v0_2 = this.getIntent().getStringArrayListExtra("urls");
        if (v0_2 == 0) {
            v0_2 = kotlin.collections.CollectionsKt.emptyList();
        }
        this.b = v0_2;
        super.initData();
        int v0_3 = this.getToolBarView();
        if (v0_3 != 0) {
            v0_3.setTitleText("沟通记录");
        }
        int v0_4 = this.getToolBarView();
        w9 v1_3 = 8;
        if (v0_4 != 0) {
            v0_4.setMenuLayoutVisibility(8);
        }
        if (!this.b.isEmpty()) {
            int v2_4;
            int v0_7 = this.m();
            int v4 = 0;
            if ((this.b.size() != v0_7.size()) || (this.a.size() != v0_7.size())) {
                v2_4 = 0;
            } else {
                v2_4 = 1;
            }
            android.view.View v3_3 = ((com.yunke.aioutbound.databinding.ActivityCustomerChatBinding) this.viewBinding());
            if (v3_3 != null) {
                android.view.View v3_4 = v3_3.llTabs;
                if (v3_4 != null) {
                    if (v2_4 != 0) {
                        v1_3 = 0;
                    }
                    v3_4.setVisibility(v1_3);
                }
            }
            if (v2_4 != 0) {
                int v0_10 = ((Iterable) v0_7).iterator();
                while (v0_10.hasNext()) {
                    w9 v1_5 = v0_10.next();
                    int v2_5 = (v4 + 1);
                    if (v4 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    w9 v1_6 = ((kotlin.Triple) v1_5);
                    android.view.View v3_6 = ((android.view.View) v1_6.component1());
                    w9 v1_8 = ((android.widget.TextView) v1_6.component2());
                    if (v1_8 != null) {
                        v1_8.setText(((CharSequence) this.a.get(v4)));
                    }
                    if (v3_6 != null) {
                        v3_6.setOnClickListener(new w9(this, v4, 2));
                    }
                    v4 = v2_5;
                }
            }
            this.l(kotlin.collections.CollectionsKt.getLastIndex(this.b));
            return;
        } else {
            this.finish();
            return;
        }
    }

    public final boolean isDefaultTitle()
    {
        return 1;
    }

    public final void l(int p8)
    {
        if ((p8 != this.c) && ((p8 >= null) && (p8 < ((java.util.Collection) this.b).size()))) {
            this.c = p8;
            android.webkit.WebView v0_3 = ((Iterable) this.m()).iterator();
            int v2_0 = 0;
            while (v0_3.hasNext()) {
                android.view.View v3_1 = v0_3.next();
                int v4 = (v2_0 + 1);
                if (v2_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                android.view.View v3_2 = ((kotlin.Triple) v3_1);
                android.widget.TextView v5_1 = ((android.widget.TextView) v3_2.component2());
                android.view.View v3_4 = ((android.view.View) v3_2.component3());
                if (v5_1 != null) {
                    int v6_0;
                    if (v2_0 != p8) {
                        v6_0 = "#999999";
                    } else {
                        v6_0 = "#333333";
                    }
                    v5_1.setTextColor(android.graphics.Color.parseColor(v6_0));
                }
                if (v3_4 != null) {
                    int v2_1;
                    if (v2_0 != p8) {
                        v2_1 = 4;
                    } else {
                        v2_1 = 0;
                    }
                    v3_4.setVisibility(v2_1);
                }
                v2_0 = v4;
            }
            String v8_2 = ((String) this.b.get(p8));
            jg4.K(this.getWebView(), v8_2);
            android.webkit.WebView v7_1 = this.getWebView();
            if (v7_1 != null) {
                v7_1.loadUrl(v8_2);
            }
        }
        return;
    }

    public final java.util.List m()
    {
        kotlin.Triple v2_2;
        java.util.List v6_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerChatBinding) this.viewBinding());
        android.view.View v1 = 0;
        if (v6_2 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v6_2.llTab0;
        }
        kotlin.Triple v3_0;
        if (v6_2 == null) {
            v3_0 = 0;
        } else {
            v3_0 = v6_2.tvTab0;
        }
        int v4_0;
        if (v6_2 == null) {
            v4_0 = 0;
        } else {
            v4_0 = v6_2.vTab0;
        }
        kotlin.Triple v3_1;
        kotlin.Triple v0_0 = new kotlin.Triple(v2_2, v3_0, v4_0);
        if (v6_2 == null) {
            v3_1 = 0;
        } else {
            v3_1 = v6_2.llTab1;
        }
        int v4_1;
        if (v6_2 == null) {
            v4_1 = 0;
        } else {
            v4_1 = v6_2.tvTab1;
        }
        int v5_0;
        if (v6_2 == null) {
            v5_0 = 0;
        } else {
            v5_0 = v6_2.vTab1;
        }
        int v4_2;
        kotlin.Triple v2_1 = new kotlin.Triple(v3_1, v4_1, v5_0);
        if (v6_2 == null) {
            v4_2 = 0;
        } else {
            v4_2 = v6_2.llTab2;
        }
        int v5_1;
        if (v6_2 == null) {
            v5_1 = 0;
        } else {
            v5_1 = v6_2.tvTab2;
        }
        if (v6_2 != null) {
            v1 = v6_2.vTab2;
        }
        return kotlin.collections.CollectionsKt.listOf(new kotlin.Triple[] {v0_0, v2_1, new kotlin.Triple(v4_2, v5_1, v1)}));
    }

    public final varargs void onJsInterface(String p1, String[] p2)
    {
        p1.getClass();
        p2.getClass();
        return;
    }
}
