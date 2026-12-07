package com.yunke.aioutbound.databinding;
public final class DialogProvWifiManualBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etPass;
    public final android.widget.EditText etSsid;
    private final android.widget.LinearLayout rootView;

    private DialogProvWifiManualBinding(android.widget.LinearLayout p1, android.widget.EditText p2, android.widget.EditText p3)
    {
        this.rootView = p1;
        this.etPass = p2;
        this.etSsid = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogProvWifiManualBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.DialogProvWifiManualBinding v0_0 = jo3.etPass;
        android.widget.EditText v1_1 = ((android.widget.EditText) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.etSsid;
            android.widget.EditText v2_1 = ((android.widget.EditText) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.DialogProvWifiManualBinding(((android.widget.LinearLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogProvWifiManualBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogProvWifiManualBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogProvWifiManualBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogProvWifiManualBinding v2_1 = p2.inflate(ap3.dialog_prov_wifi_manual, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogProvWifiManualBinding.bind(v2_1);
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
