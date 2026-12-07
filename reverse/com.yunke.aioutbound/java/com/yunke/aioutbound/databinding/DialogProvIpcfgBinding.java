package com.yunke.aioutbound.databinding;
public final class DialogProvIpcfgBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnIpApply;
    public final android.widget.EditText etDns1;
    public final android.widget.EditText etDns2;
    public final android.widget.EditText etGw;
    public final android.widget.EditText etIp;
    public final android.widget.EditText etMask;
    public final android.widget.RadioButton rbDhcp;
    public final android.widget.RadioButton rbDns;
    public final android.widget.RadioButton rbStatic;
    public final android.widget.RadioGroup rgIpMode;
    private final android.widget.LinearLayout rootView;

    private DialogProvIpcfgBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.EditText p3, android.widget.EditText p4, android.widget.EditText p5, android.widget.EditText p6, android.widget.EditText p7, android.widget.RadioButton p8, android.widget.RadioButton p9, android.widget.RadioButton p10, android.widget.RadioGroup p11)
    {
        this.rootView = p1;
        this.btnIpApply = p2;
        this.etDns1 = p3;
        this.etDns2 = p4;
        this.etGw = p5;
        this.etIp = p6;
        this.etMask = p7;
        this.rbDhcp = p8;
        this.rbDns = p9;
        this.rbStatic = p10;
        this.rgIpMode = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogProvIpcfgBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.btnIpApply;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.etDns1;
            android.widget.EditText v5_0 = ((android.widget.EditText) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.etDns2;
                android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.etGw;
                    android.widget.EditText v7_1 = ((android.widget.EditText) ww4.a(v0_0, p14));
                    if (v7_1 != null) {
                        v0_0 = jo3.etIp;
                        android.widget.EditText v8_1 = ((android.widget.EditText) ww4.a(v0_0, p14));
                        if (v8_1 != null) {
                            v0_0 = jo3.etMask;
                            android.widget.EditText v9_1 = ((android.widget.EditText) ww4.a(v0_0, p14));
                            if (v9_1 != null) {
                                v0_0 = jo3.rbDhcp;
                                android.widget.RadioButton v10_1 = ((android.widget.RadioButton) ww4.a(v0_0, p14));
                                if (v10_1 != null) {
                                    v0_0 = jo3.rbDns;
                                    android.widget.RadioButton v11_1 = ((android.widget.RadioButton) ww4.a(v0_0, p14));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.rbStatic;
                                        android.widget.RadioButton v12_1 = ((android.widget.RadioButton) ww4.a(v0_0, p14));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.rgIpMode;
                                            android.widget.RadioGroup v13_1 = ((android.widget.RadioGroup) ww4.a(v0_0, p14));
                                            if (v13_1 != null) {
                                                return new com.yunke.aioutbound.databinding.DialogProvIpcfgBinding(((android.widget.LinearLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogProvIpcfgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogProvIpcfgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogProvIpcfgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogProvIpcfgBinding v2_1 = p2.inflate(ap3.dialog_prov_ipcfg, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogProvIpcfgBinding.bind(v2_1);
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
