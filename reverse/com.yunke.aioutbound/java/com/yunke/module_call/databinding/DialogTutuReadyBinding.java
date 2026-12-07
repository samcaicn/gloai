package com.yunke.module_call.databinding;
public final class DialogTutuReadyBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout cardContainer;
    public final android.widget.TextView centerIcon;
    public final android.view.View divider;
    public final android.view.View dotAuth;
    public final android.view.View dotReady;
    public final android.view.View dotTcp;
    public final android.view.View pulseRingInner;
    public final android.view.View pulseRingOuter;
    public final android.widget.FrameLayout rootContainer;
    private final android.widget.FrameLayout rootView;
    public final android.widget.LinearLayout statusContainer;
    public final android.widget.TextView tvAuth;
    public final android.widget.TextView tvReady;
    public final android.widget.TextView tvSubtitle;
    public final android.widget.TextView tvTcp;
    public final android.widget.TextView tvTitle;

    private DialogTutuReadyBinding(android.widget.FrameLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.view.View p4, android.view.View p5, android.view.View p6, android.view.View p7, android.view.View p8, android.view.View p9, android.widget.FrameLayout p10, android.widget.LinearLayout p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16)
    {
        this.rootView = p1;
        this.cardContainer = p2;
        this.centerIcon = p3;
        this.divider = p4;
        this.dotAuth = p5;
        this.dotReady = p6;
        this.dotTcp = p7;
        this.pulseRingInner = p8;
        this.pulseRingOuter = p9;
        this.rootContainer = p10;
        this.statusContainer = p11;
        this.tvAuth = p12;
        this.tvReady = p13;
        this.tvSubtitle = p14;
        this.tvTcp = p15;
        this.tvTitle = p16;
        return;
    }

    public static com.yunke.module_call.databinding.DialogTutuReadyBinding bind(android.view.View p20)
    {
        int v1_0 = com.yunke.module_call.R$id.cardContainer;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.centerIcon;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.divider;
                android.view.View v7 = ww4.a(v1_0, p20);
                if (v7 != null) {
                    v1_0 = com.yunke.module_call.R$id.dotAuth;
                    android.view.View v8 = ww4.a(v1_0, p20);
                    if (v8 != null) {
                        v1_0 = com.yunke.module_call.R$id.dotReady;
                        android.view.View v9 = ww4.a(v1_0, p20);
                        if (v9 != null) {
                            v1_0 = com.yunke.module_call.R$id.dotTcp;
                            android.view.View v10 = ww4.a(v1_0, p20);
                            if (v10 != null) {
                                v1_0 = com.yunke.module_call.R$id.pulseRingInner;
                                android.view.View v11 = ww4.a(v1_0, p20);
                                if (v11 != null) {
                                    v1_0 = com.yunke.module_call.R$id.pulseRingOuter;
                                    android.view.View v12 = ww4.a(v1_0, p20);
                                    if (v12 != null) {
                                        v1_0 = com.yunke.module_call.R$id.statusContainer;
                                        android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.tvAuth;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.tvReady;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.tvSubtitle;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.tvTcp;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.tvTitle;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                            if (v19_1 != null) {
                                                                return new com.yunke.module_call.databinding.DialogTutuReadyBinding(((android.widget.FrameLayout) p20), v5_1, v6_1, v7, v8, v9, v10, v11, v12, ((android.widget.FrameLayout) p20), v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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
        mv4.b("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogTutuReadyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogTutuReadyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogTutuReadyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogTutuReadyBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_tutu_ready, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogTutuReadyBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
