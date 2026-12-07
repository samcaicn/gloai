package com.yunke.module_call.databinding;
public final class ActivityOtaUpgradeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton btnClearFirmware;
    public final android.widget.Button btnClearLogs;
    public final android.widget.Button btnRefresh;
    public final android.widget.Button btnSelectFirmware;
    public final android.widget.Button btnSourceFactoryAction;
    public final android.widget.Button btnSourceOnlineAction;
    public final android.widget.TextView btnSourceOnlineCancel;
    public final android.widget.Button btnStart;
    public final androidx.cardview.widget.CardView cardDeviceInfo;
    public final androidx.cardview.widget.CardView cardFirmware;
    public final androidx.cardview.widget.CardView cardLogs;
    public final androidx.cardview.widget.CardView cardProgress;
    public final android.widget.LinearLayout cardSourceLocal;
    public final android.widget.FrameLayout cardSourceOnline;
    public final android.widget.ImageView ivStatusIcon;
    public final android.widget.LinearLayout layoutDeviceInfo;
    public final android.widget.LinearLayout layoutFirmwareInfo;
    public final android.widget.LinearLayout layoutFirmwareSources;
    public final android.widget.LinearLayout layoutSourceFactory;
    public final android.widget.LinearLayout layoutSourceOnlineProgress;
    public final android.widget.ProgressBar progressBar;
    public final android.widget.ProgressBar progressSourceOnline;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollLogs;
    public final android.widget.TextView tvBadgeLatest;
    public final android.widget.TextView tvBadgeRecommended;
    public final android.widget.TextView tvDeviceInfoHint;
    public final android.widget.TextView tvDeviceType;
    public final android.widget.TextView tvFirmwareName;
    public final android.widget.TextView tvFirmwareSize;
    public final android.widget.TextView tvFirmwareSourceBadge;
    public final android.widget.TextView tvLogs;
    public final android.widget.TextView tvOtaSupport;
    public final android.widget.TextView tvProgressDetail;
    public final android.widget.TextView tvProgressPercent;
    public final android.widget.TextView tvSerialNumber;
    public final android.widget.TextView tvSourceFactoryTitle;
    public final android.widget.TextView tvSourceOnlineError;
    public final android.widget.TextView tvSourceOnlineProgressText;
    public final android.widget.TextView tvSourceOnlineSubtitle;
    public final android.widget.TextView tvSourceOnlineTitle;
    public final android.widget.TextView tvSpeed;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvVersion;

    private ActivityOtaUpgradeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.Button p3, android.widget.Button p4, android.widget.Button p5, android.widget.Button p6, android.widget.Button p7, android.widget.TextView p8, android.widget.Button p9, androidx.cardview.widget.CardView p10, androidx.cardview.widget.CardView p11, androidx.cardview.widget.CardView p12, androidx.cardview.widget.CardView p13, android.widget.LinearLayout p14, android.widget.FrameLayout p15, android.widget.ImageView p16, android.widget.LinearLayout p17, android.widget.LinearLayout p18, android.widget.LinearLayout p19, android.widget.LinearLayout p20, android.widget.LinearLayout p21, android.widget.ProgressBar p22, android.widget.ProgressBar p23, android.widget.ScrollView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.TextView p29, android.widget.TextView p30, android.widget.TextView p31, android.widget.TextView p32, android.widget.TextView p33, android.widget.TextView p34, android.widget.TextView p35, android.widget.TextView p36, android.widget.TextView p37, android.widget.TextView p38, android.widget.TextView p39, android.widget.TextView p40, android.widget.TextView p41, android.widget.TextView p42, android.widget.TextView p43, android.widget.TextView p44)
    {
        this.rootView = p1;
        this.btnClearFirmware = p2;
        this.btnClearLogs = p3;
        this.btnRefresh = p4;
        this.btnSelectFirmware = p5;
        this.btnSourceFactoryAction = p6;
        this.btnSourceOnlineAction = p7;
        this.btnSourceOnlineCancel = p8;
        this.btnStart = p9;
        this.cardDeviceInfo = p10;
        this.cardFirmware = p11;
        this.cardLogs = p12;
        this.cardProgress = p13;
        this.cardSourceLocal = p14;
        this.cardSourceOnline = p15;
        this.ivStatusIcon = p16;
        this.layoutDeviceInfo = p17;
        this.layoutFirmwareInfo = p18;
        this.layoutFirmwareSources = p19;
        this.layoutSourceFactory = p20;
        this.layoutSourceOnlineProgress = p21;
        this.progressBar = p22;
        this.progressSourceOnline = p23;
        this.scrollLogs = p24;
        this.tvBadgeLatest = p25;
        this.tvBadgeRecommended = p26;
        this.tvDeviceInfoHint = p27;
        this.tvDeviceType = p28;
        this.tvFirmwareName = p29;
        this.tvFirmwareSize = p30;
        this.tvFirmwareSourceBadge = p31;
        this.tvLogs = p32;
        this.tvOtaSupport = p33;
        this.tvProgressDetail = p34;
        this.tvProgressPercent = p35;
        this.tvSerialNumber = p36;
        this.tvSourceFactoryTitle = p37;
        this.tvSourceOnlineError = p38;
        this.tvSourceOnlineProgressText = p39;
        this.tvSourceOnlineSubtitle = p40;
        this.tvSourceOnlineTitle = p41;
        this.tvSpeed = p42;
        this.tvStatus = p43;
        this.tvVersion = p44;
        return;
    }

    public static com.yunke.module_call.databinding.ActivityOtaUpgradeBinding bind(android.view.View p48)
    {
        int v1_0 = com.yunke.module_call.R$id.btn_clear_firmware;
        android.widget.ImageButton v5_1 = ((android.widget.ImageButton) ww4.a(v1_0, p48));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.btn_clear_logs;
            android.widget.Button v6_1 = ((android.widget.Button) ww4.a(v1_0, p48));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.btn_refresh;
                android.widget.Button v7_1 = ((android.widget.Button) ww4.a(v1_0, p48));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.btn_select_firmware;
                    android.widget.Button v8_1 = ((android.widget.Button) ww4.a(v1_0, p48));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.btn_source_factory_action;
                        android.widget.Button v9_1 = ((android.widget.Button) ww4.a(v1_0, p48));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.btn_source_online_action;
                            android.widget.Button v10_1 = ((android.widget.Button) ww4.a(v1_0, p48));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.btn_source_online_cancel;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.btn_start;
                                    android.widget.Button v12_1 = ((android.widget.Button) ww4.a(v1_0, p48));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.card_device_info;
                                        androidx.cardview.widget.CardView v13_1 = ((androidx.cardview.widget.CardView) ww4.a(v1_0, p48));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.card_firmware;
                                            androidx.cardview.widget.CardView v14_1 = ((androidx.cardview.widget.CardView) ww4.a(v1_0, p48));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.card_logs;
                                                androidx.cardview.widget.CardView v15_1 = ((androidx.cardview.widget.CardView) ww4.a(v1_0, p48));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.card_progress;
                                                    androidx.cardview.widget.CardView v16_1 = ((androidx.cardview.widget.CardView) ww4.a(v1_0, p48));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.card_source_local;
                                                        android.widget.LinearLayout v17_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p48));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.card_source_online;
                                                            android.widget.FrameLayout v18_1 = ((android.widget.FrameLayout) ww4.a(v1_0, p48));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.module_call.R$id.iv_status_icon;
                                                                android.widget.ImageView v19_1 = ((android.widget.ImageView) ww4.a(v1_0, p48));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.module_call.R$id.layout_device_info;
                                                                    android.widget.LinearLayout v20_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p48));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.module_call.R$id.layout_firmware_info;
                                                                        android.widget.LinearLayout v21_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p48));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.module_call.R$id.layout_firmware_sources;
                                                                            android.widget.LinearLayout v22_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p48));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.module_call.R$id.layout_source_factory;
                                                                                android.widget.LinearLayout v23_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p48));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.module_call.R$id.layout_source_online_progress;
                                                                                    android.widget.LinearLayout v24_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p48));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.module_call.R$id.progress_bar;
                                                                                        android.widget.ProgressBar v25_1 = ((android.widget.ProgressBar) ww4.a(v1_0, p48));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.module_call.R$id.progress_source_online;
                                                                                            android.widget.ProgressBar v26_1 = ((android.widget.ProgressBar) ww4.a(v1_0, p48));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.module_call.R$id.scroll_logs;
                                                                                                android.widget.ScrollView v27_1 = ((android.widget.ScrollView) ww4.a(v1_0, p48));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_badge_latest;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_badge_recommended;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_device_info_hint;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_device_type;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_firmware_name;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_firmware_size;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_firmware_source_badge;
                                                                                                                            android.widget.TextView v34_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_logs;
                                                                                                                                android.widget.TextView v35_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_ota_support;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_progress_detail;
                                                                                                                                        android.widget.TextView v37_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_progress_percent;
                                                                                                                                            android.widget.TextView v38_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_serial_number;
                                                                                                                                                android.widget.TextView v39_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_source_factory_title;
                                                                                                                                                    android.widget.TextView v40_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                    if (v40_1 != null) {
                                                                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_source_online_error;
                                                                                                                                                        android.widget.TextView v41_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                        if (v41_1 != null) {
                                                                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_source_online_progress_text;
                                                                                                                                                            android.widget.TextView v42_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                            if (v42_1 != null) {
                                                                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_source_online_subtitle;
                                                                                                                                                                android.widget.TextView v43_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                                if (v43_1 != null) {
                                                                                                                                                                    v1_0 = com.yunke.module_call.R$id.tv_source_online_title;
                                                                                                                                                                    android.widget.TextView v44_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                                    if (v44_1 != null) {
                                                                                                                                                                        v1_0 = com.yunke.module_call.R$id.tv_speed;
                                                                                                                                                                        android.widget.TextView v45_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                                        if (v45_1 != null) {
                                                                                                                                                                            v1_0 = com.yunke.module_call.R$id.tv_status;
                                                                                                                                                                            android.widget.TextView v46_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                                            if (v46_1 != null) {
                                                                                                                                                                                v1_0 = com.yunke.module_call.R$id.tv_version;
                                                                                                                                                                                android.widget.TextView v47_1 = ((android.widget.TextView) ww4.a(v1_0, p48));
                                                                                                                                                                                if (v47_1 != null) {
                                                                                                                                                                                    return new com.yunke.module_call.databinding.ActivityOtaUpgradeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p48), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v45_1, v46_1, v47_1);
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
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p48.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ActivityOtaUpgradeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ActivityOtaUpgradeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ActivityOtaUpgradeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ActivityOtaUpgradeBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.activity_ota_upgrade, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ActivityOtaUpgradeBinding.bind(v2_1);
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
