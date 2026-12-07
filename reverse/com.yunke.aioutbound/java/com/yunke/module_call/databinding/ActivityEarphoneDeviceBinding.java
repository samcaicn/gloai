package com.yunke.module_call.databinding;
public final class ActivityEarphoneDeviceBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnBtSettings;
    public final android.widget.Button btnDisconnect;
    public final android.widget.Button btnScan;
    public final androidx.cardview.widget.CardView cardStatus;
    public final android.widget.LinearLayout deviceTabs;
    public final android.widget.ProgressBar progressScan;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvDevices;
    public final android.widget.TextView tabEarphone;
    public final android.widget.TextView tabSoundcard;
    public final android.widget.TextView tvAuthStatus;
    public final android.widget.TextView tvConnectionStatus;
    public final android.widget.TextView tvDeviceDetail;
    public final android.widget.TextView tvDeviceListTitle;
    public final android.widget.TextView tvDeviceName;
    public final android.widget.TextView tvEmpty;
    public final android.widget.TextView tvHfpStatus;
    public final android.widget.TextView tvMasterStatus;
    public final android.widget.TextView tvWearWarning;

    private ActivityEarphoneDeviceBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.Button p3, android.widget.Button p4, androidx.cardview.widget.CardView p5, android.widget.LinearLayout p6, android.widget.ProgressBar p7, androidx.recyclerview.widget.RecyclerView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19)
    {
        this.rootView = p1;
        this.btnBtSettings = p2;
        this.btnDisconnect = p3;
        this.btnScan = p4;
        this.cardStatus = p5;
        this.deviceTabs = p6;
        this.progressScan = p7;
        this.rvDevices = p8;
        this.tabEarphone = p9;
        this.tabSoundcard = p10;
        this.tvAuthStatus = p11;
        this.tvConnectionStatus = p12;
        this.tvDeviceDetail = p13;
        this.tvDeviceListTitle = p14;
        this.tvDeviceName = p15;
        this.tvEmpty = p16;
        this.tvHfpStatus = p17;
        this.tvMasterStatus = p18;
        this.tvWearWarning = p19;
        return;
    }

    public static com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding bind(android.view.View p23)
    {
        int v1_0 = com.yunke.module_call.R$id.btn_bt_settings;
        android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.btn_disconnect;
            android.widget.Button v6_1 = ((android.widget.Button) ww4.a(v1_0, p23));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.btn_scan;
                android.widget.Button v7_1 = ((android.widget.Button) ww4.a(v1_0, p23));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.card_status;
                    androidx.cardview.widget.CardView v8_1 = ((androidx.cardview.widget.CardView) ww4.a(v1_0, p23));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.device_tabs;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.progress_scan;
                            android.widget.ProgressBar v10_1 = ((android.widget.ProgressBar) ww4.a(v1_0, p23));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.rv_devices;
                                androidx.recyclerview.widget.RecyclerView v11_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p23));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.tab_earphone;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.tab_soundcard;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.tv_auth_status;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.tv_connection_status;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.tv_device_detail;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.tv_device_list_title;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.tv_device_name;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.module_call.R$id.tv_empty;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.module_call.R$id.tv_hfp_status;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.module_call.R$id.tv_master_status;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.module_call.R$id.tv_wear_warning;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                            if (v22_1 != null) {
                                                                                return new com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding(((androidx.constraintlayout.widget.ConstraintLayout) p23), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1);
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
            }
        }
        mv4.b("Missing required view with ID: ".concat(p23.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.activity_earphone_device, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding.bind(v2_1);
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
