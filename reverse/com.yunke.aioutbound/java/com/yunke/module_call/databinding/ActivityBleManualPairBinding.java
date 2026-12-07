package com.yunke.module_call.databinding;
public final class ActivityBleManualPairBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnScan;
    public final android.widget.ImageView ivBack;
    public final android.widget.LinearLayout llScanStatus;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvDevices;
    public final android.widget.LinearLayout toolbar;
    public final android.widget.TextView tvEmpty;
    public final android.widget.TextView tvScanStatus;
    public final android.widget.TextView tvTips;

    private ActivityBleManualPairBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.ImageView p3, android.widget.LinearLayout p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.LinearLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.btnScan = p2;
        this.ivBack = p3;
        this.llScanStatus = p4;
        this.rvDevices = p5;
        this.toolbar = p6;
        this.tvEmpty = p7;
        this.tvScanStatus = p8;
        this.tvTips = p9;
        return;
    }

    public static com.yunke.module_call.databinding.ActivityBleManualPairBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.module_call.R$id.btn_scan;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.iv_back;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.ll_scan_status;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.rv_devices;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.toolbar;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_call.R$id.tv_empty;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.module_call.R$id.tv_scan_status;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.module_call.R$id.tv_tips;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.module_call.databinding.ActivityBleManualPairBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.module_call.databinding.ActivityBleManualPairBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ActivityBleManualPairBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ActivityBleManualPairBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ActivityBleManualPairBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.activity_ble_manual_pair, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ActivityBleManualPairBinding.bind(v2_1);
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
