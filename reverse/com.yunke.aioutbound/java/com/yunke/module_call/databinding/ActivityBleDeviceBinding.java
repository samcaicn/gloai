package com.yunke.module_call.databinding;
public final class ActivityBleDeviceBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnConnect;
    public final android.widget.Button btnDisconnect;
    public final android.widget.TextView btnGotoBtSettings;
    public final android.widget.Button btnOta;
    public final android.widget.Button btnScanClassic;
    public final android.widget.ImageView btnUacSettings;
    public final androidx.cardview.widget.CardView cardStatus;
    public final android.widget.LinearLayout deviceTabs;
    public final android.widget.LinearLayout layoutDeviceInfo;
    public final android.widget.LinearLayout layoutHfpMetrics;
    public final android.widget.LinearLayout layoutHfpStatus;
    public final android.widget.LinearLayout layoutSpeedStats;
    public final android.widget.LinearLayout layoutSysStats;
    public final android.widget.ProgressBar progressScan;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvDevices;
    public final android.widget.TextView tabEarphone;
    public final android.widget.TextView tabSoundcard;
    public final android.widget.TextView tvAuthStatus;
    public final android.widget.TextView tvConnectionStatus;
    public final android.widget.TextView tvDataMode;
    public final android.widget.TextView tvDeviceFw;
    public final android.widget.TextView tvDeviceListTitle;
    public final android.widget.TextView tvDeviceName;
    public final android.widget.TextView tvDeviceSn;
    public final android.widget.TextView tvDeviceType;
    public final android.widget.TextView tvDownloadSpeed;
    public final android.widget.TextView tvEmpty;
    public final android.widget.TextView tvHfpBadge;
    public final android.widget.TextView tvHfpBattery;
    public final android.widget.TextView tvHfpOperator;
    public final android.widget.TextView tvHfpPeerName;
    public final android.widget.TextView tvHfpPhoneState;
    public final android.widget.TextView tvHfpSignal;
    public final android.widget.TextView tvHpStatus;
    public final android.widget.TextView tvSysCpu;
    public final android.widget.TextView tvSysMem;
    public final android.widget.TextView tvSysTemp;
    public final android.widget.TextView tvSysUptime;
    public final android.widget.TextView tvUploadSpeed;

    private ActivityBleDeviceBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.Button p3, android.widget.TextView p4, android.widget.Button p5, android.widget.Button p6, android.widget.ImageView p7, androidx.cardview.widget.CardView p8, android.widget.LinearLayout p9, android.widget.LinearLayout p10, android.widget.LinearLayout p11, android.widget.LinearLayout p12, android.widget.LinearLayout p13, android.widget.LinearLayout p14, android.widget.ProgressBar p15, androidx.recyclerview.widget.RecyclerView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.TextView p29, android.widget.TextView p30, android.widget.TextView p31, android.widget.TextView p32, android.widget.TextView p33, android.widget.TextView p34, android.widget.TextView p35, android.widget.TextView p36, android.widget.TextView p37, android.widget.TextView p38, android.widget.TextView p39, android.widget.TextView p40)
    {
        this.rootView = p1;
        this.btnConnect = p2;
        this.btnDisconnect = p3;
        this.btnGotoBtSettings = p4;
        this.btnOta = p5;
        this.btnScanClassic = p6;
        this.btnUacSettings = p7;
        this.cardStatus = p8;
        this.deviceTabs = p9;
        this.layoutDeviceInfo = p10;
        this.layoutHfpMetrics = p11;
        this.layoutHfpStatus = p12;
        this.layoutSpeedStats = p13;
        this.layoutSysStats = p14;
        this.progressScan = p15;
        this.rvDevices = p16;
        this.tabEarphone = p17;
        this.tabSoundcard = p18;
        this.tvAuthStatus = p19;
        this.tvConnectionStatus = p20;
        this.tvDataMode = p21;
        this.tvDeviceFw = p22;
        this.tvDeviceListTitle = p23;
        this.tvDeviceName = p24;
        this.tvDeviceSn = p25;
        this.tvDeviceType = p26;
        this.tvDownloadSpeed = p27;
        this.tvEmpty = p28;
        this.tvHfpBadge = p29;
        this.tvHfpBattery = p30;
        this.tvHfpOperator = p31;
        this.tvHfpPeerName = p32;
        this.tvHfpPhoneState = p33;
        this.tvHfpSignal = p34;
        this.tvHpStatus = p35;
        this.tvSysCpu = p36;
        this.tvSysMem = p37;
        this.tvSysTemp = p38;
        this.tvSysUptime = p39;
        this.tvUploadSpeed = p40;
        return;
    }

    public static com.yunke.module_call.databinding.ActivityBleDeviceBinding bind(android.view.View p44)
    {
        int v1_0 = com.yunke.module_call.R$id.btn_connect;
        android.widget.Button v5_1 = ((android.widget.Button) ww4.a(v1_0, p44));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.btn_disconnect;
            android.widget.Button v6_1 = ((android.widget.Button) ww4.a(v1_0, p44));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.btn_goto_bt_settings;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.btn_ota;
                    android.widget.Button v8_1 = ((android.widget.Button) ww4.a(v1_0, p44));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.btn_scan_classic;
                        android.widget.Button v9_1 = ((android.widget.Button) ww4.a(v1_0, p44));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.btn_uac_settings;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) ww4.a(v1_0, p44));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.card_status;
                                androidx.cardview.widget.CardView v11_1 = ((androidx.cardview.widget.CardView) ww4.a(v1_0, p44));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.device_tabs;
                                    android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p44));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.layout_device_info;
                                        android.widget.LinearLayout v13_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p44));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.layout_hfp_metrics;
                                            android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p44));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.layout_hfp_status;
                                                android.widget.LinearLayout v15_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p44));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.layout_speed_stats;
                                                    android.widget.LinearLayout v16_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p44));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.layout_sys_stats;
                                                        android.widget.LinearLayout v17_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p44));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.progress_scan;
                                                            android.widget.ProgressBar v18_1 = ((android.widget.ProgressBar) ww4.a(v1_0, p44));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.module_call.R$id.rv_devices;
                                                                androidx.recyclerview.widget.RecyclerView v19_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p44));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.module_call.R$id.tab_earphone;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.module_call.R$id.tab_soundcard;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.module_call.R$id.tv_auth_status;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.module_call.R$id.tv_connection_status;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.module_call.R$id.tv_data_mode;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.module_call.R$id.tv_device_fw;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.module_call.R$id.tv_device_list_title;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.module_call.R$id.tv_device_name;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_device_sn;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_device_type;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_download_speed;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_empty;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_hfp_badge;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_hfp_battery;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_hfp_operator;
                                                                                                                            android.widget.TextView v34_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_hfp_peer_name;
                                                                                                                                android.widget.TextView v35_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_hfp_phone_state;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_hfp_signal;
                                                                                                                                        android.widget.TextView v37_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_hp_status;
                                                                                                                                            android.widget.TextView v38_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_sys_cpu;
                                                                                                                                                android.widget.TextView v39_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_sys_mem;
                                                                                                                                                    android.widget.TextView v40_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                                    if (v40_1 != null) {
                                                                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_sys_temp;
                                                                                                                                                        android.widget.TextView v41_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                                        if (v41_1 != null) {
                                                                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_sys_uptime;
                                                                                                                                                            android.widget.TextView v42_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                                            if (v42_1 != null) {
                                                                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_upload_speed;
                                                                                                                                                                android.widget.TextView v43_1 = ((android.widget.TextView) ww4.a(v1_0, p44));
                                                                                                                                                                if (v43_1 != null) {
                                                                                                                                                                    return new com.yunke.module_call.databinding.ActivityBleDeviceBinding(((androidx.constraintlayout.widget.ConstraintLayout) p44), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1);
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
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p44.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ActivityBleDeviceBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ActivityBleDeviceBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ActivityBleDeviceBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ActivityBleDeviceBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.activity_ble_device, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ActivityBleDeviceBinding.bind(v2_1);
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
