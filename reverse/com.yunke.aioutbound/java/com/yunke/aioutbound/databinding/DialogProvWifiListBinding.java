package com.yunke.aioutbound.databinding;
public final class DialogProvWifiListBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnManual;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvWifiSheet;
    public final android.widget.TextView tvScanStatus;

    private DialogProvWifiListBinding(android.widget.LinearLayout p1, android.widget.TextView p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.btnManual = p2;
        this.rvWifiSheet = p3;
        this.tvScanStatus = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogProvWifiListBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.DialogProvWifiListBinding v0_0 = jo3.btnManual;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.rvWifiSheet;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tvScanStatus;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.DialogProvWifiListBinding(((android.widget.LinearLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogProvWifiListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogProvWifiListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogProvWifiListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogProvWifiListBinding v2_1 = p2.inflate(ap3.dialog_prov_wifi_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogProvWifiListBinding.bind(v2_1);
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
