package com.yunke.aioutbound.databinding;
public final class DialogOpeningGreetingEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView chipCompanyName;
    public final android.widget.TextView chipCustomerName;
    public final android.widget.TextView chipCustomerRemark;
    public final android.widget.HorizontalScrollView chipToolbar;
    public final android.widget.FrameLayout customEtLayout;
    public final android.widget.FrameLayout defaultEtLayout;
    public final android.widget.EditText etCustom;
    public final android.widget.EditText etDefault;
    private final android.widget.ScrollView rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvCustomCount;
    public final android.widget.TextView tvCustomLabel;
    public final android.widget.TextView tvCustomSubtitle;
    public final android.widget.TextView tvDefaultCount;
    public final android.widget.TextView tvDefaultLabel;
    public final android.widget.TextView tvTitle;

    private DialogOpeningGreetingEditBinding(android.widget.ScrollView p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.HorizontalScrollView p5, android.widget.FrameLayout p6, android.widget.FrameLayout p7, android.widget.EditText p8, android.widget.EditText p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17)
    {
        this.rootView = p1;
        this.chipCompanyName = p2;
        this.chipCustomerName = p3;
        this.chipCustomerRemark = p4;
        this.chipToolbar = p5;
        this.customEtLayout = p6;
        this.defaultEtLayout = p7;
        this.etCustom = p8;
        this.etDefault = p9;
        this.tvCancel = p10;
        this.tvConfirm = p11;
        this.tvCustomCount = p12;
        this.tvCustomLabel = p13;
        this.tvCustomSubtitle = p14;
        this.tvDefaultCount = p15;
        this.tvDefaultLabel = p16;
        this.tvTitle = p17;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding bind(android.view.View p21)
    {
        int v1_0 = jo3.chipCompanyName;
        android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
        if (v5_1 != null) {
            v1_0 = jo3.chipCustomerName;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
            if (v6_1 != null) {
                v1_0 = jo3.chipCustomerRemark;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                if (v7_1 != null) {
                    v1_0 = jo3.chipToolbar;
                    android.widget.HorizontalScrollView v8_1 = ((android.widget.HorizontalScrollView) ww4.a(v1_0, p21));
                    if (v8_1 != null) {
                        v1_0 = jo3.customEtLayout;
                        android.widget.FrameLayout v9_1 = ((android.widget.FrameLayout) ww4.a(v1_0, p21));
                        if (v9_1 != null) {
                            v1_0 = jo3.defaultEtLayout;
                            android.widget.FrameLayout v10_1 = ((android.widget.FrameLayout) ww4.a(v1_0, p21));
                            if (v10_1 != null) {
                                v1_0 = jo3.etCustom;
                                android.widget.EditText v11_1 = ((android.widget.EditText) ww4.a(v1_0, p21));
                                if (v11_1 != null) {
                                    v1_0 = jo3.etDefault;
                                    android.widget.EditText v12_1 = ((android.widget.EditText) ww4.a(v1_0, p21));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvCancel;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvConfirm;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvCustomCount;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvCustomLabel;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tvCustomSubtitle;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tvDefaultCount;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.tvDefaultLabel;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.tvTitle;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p21));
                                                                    if (v20_1 != null) {
                                                                        return new com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding(((android.widget.ScrollView) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1);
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

    public static com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding v2_1 = p2.inflate(ap3.dialog_opening_greeting_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogOpeningGreetingEditBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.ScrollView getRoot()
    {
        return this.rootView;
    }
}
