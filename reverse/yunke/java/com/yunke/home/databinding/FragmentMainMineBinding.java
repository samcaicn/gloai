package com.yunke.home.databinding;
public final class FragmentMainMineBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivMinePhoto;
    public final com.android.lib.base.widget.CircleImageView ivUserHeader;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutLivePre;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutLiveStop;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutLiveTaskInfo;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutRoomLink;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutSettings;
    private final androidx.swiperefreshlayout.widget.SwipeRefreshLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout rowFloatWindow;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout srlRefresh;
    public final com.kyleduo.switchbutton.SwitchButton switchBackOldVersion;
    public final com.kyleduo.switchbutton.SwitchButton switchFloatWindow;
    public final com.kyleduo.switchbutton.SwitchButton switchUseMicRecordTransverter;
    public final androidx.appcompat.widget.AppCompatTextView tvBackOldVersion;
    public final androidx.appcompat.widget.AppCompatTextView tvCacheSize;
    public final androidx.appcompat.widget.AppCompatTextView tvCheckUpgrade;
    public final androidx.appcompat.widget.AppCompatTextView tvClearCache;
    public final androidx.appcompat.widget.AppCompatTextView tvCompany;
    public final androidx.appcompat.widget.AppCompatTextView tvContactUs;
    public final androidx.appcompat.widget.AppCompatTextView tvDatasetManage;
    public final androidx.appcompat.widget.AppCompatTextView tvDeviceInfo;
    public final androidx.appcompat.widget.AppCompatTextView tvDigitalPerson;
    public final androidx.appcompat.widget.AppCompatTextView tvFloatWindow;
    public final androidx.appcompat.widget.AppCompatTextView tvHBXBindInfo;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveDigitalPerson;
    public final androidx.appcompat.widget.AppCompatTextView tvLivePreCount;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveStopCount;
    public final androidx.appcompat.widget.AppCompatTextView tvMineDYRoomLinkLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvMineDYRoomLinkValue;
    public final androidx.appcompat.widget.AppCompatTextView tvMineLive;
    public final androidx.appcompat.widget.AppCompatTextView tvPushType;
    public final androidx.appcompat.widget.AppCompatTextView tvPushTypeValue;
    public final androidx.appcompat.widget.AppCompatTextView tvSettings;
    public final androidx.appcompat.widget.AppCompatTextView tvUploadLog;
    public final androidx.appcompat.widget.AppCompatTextView tvUseMicRecordTransverter;
    public final androidx.appcompat.widget.AppCompatTextView tvUserName;
    public final androidx.appcompat.widget.AppCompatTextView tvUserPhone;
    public final android.widget.TextView tvVersion;

    private FragmentMainMineBinding(androidx.swiperefreshlayout.widget.SwipeRefreshLayout p1, android.widget.ImageView p2, com.android.lib.base.widget.CircleImageView p3, androidx.appcompat.widget.LinearLayoutCompat p4, androidx.appcompat.widget.LinearLayoutCompat p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, androidx.constraintlayout.widget.ConstraintLayout p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p10, com.kyleduo.switchbutton.SwitchButton p11, com.kyleduo.switchbutton.SwitchButton p12, com.kyleduo.switchbutton.SwitchButton p13, androidx.appcompat.widget.AppCompatTextView p14, androidx.appcompat.widget.AppCompatTextView p15, androidx.appcompat.widget.AppCompatTextView p16, androidx.appcompat.widget.AppCompatTextView p17, androidx.appcompat.widget.AppCompatTextView p18, androidx.appcompat.widget.AppCompatTextView p19, androidx.appcompat.widget.AppCompatTextView p20, androidx.appcompat.widget.AppCompatTextView p21, androidx.appcompat.widget.AppCompatTextView p22, androidx.appcompat.widget.AppCompatTextView p23, androidx.appcompat.widget.AppCompatTextView p24, androidx.appcompat.widget.AppCompatTextView p25, androidx.appcompat.widget.AppCompatTextView p26, androidx.appcompat.widget.AppCompatTextView p27, androidx.appcompat.widget.AppCompatTextView p28, androidx.appcompat.widget.AppCompatTextView p29, androidx.appcompat.widget.AppCompatTextView p30, androidx.appcompat.widget.AppCompatTextView p31, androidx.appcompat.widget.AppCompatTextView p32, androidx.appcompat.widget.AppCompatTextView p33, androidx.appcompat.widget.AppCompatTextView p34, androidx.appcompat.widget.AppCompatTextView p35, androidx.appcompat.widget.AppCompatTextView p36, androidx.appcompat.widget.AppCompatTextView p37, android.widget.TextView p38)
    {
        this.rootView = p1;
        this.ivMinePhoto = p2;
        this.ivUserHeader = p3;
        this.layoutLivePre = p4;
        this.layoutLiveStop = p5;
        this.layoutLiveTaskInfo = p6;
        this.layoutRoomLink = p7;
        this.layoutSettings = p8;
        this.rowFloatWindow = p9;
        this.srlRefresh = p10;
        this.switchBackOldVersion = p11;
        this.switchFloatWindow = p12;
        this.switchUseMicRecordTransverter = p13;
        this.tvBackOldVersion = p14;
        this.tvCacheSize = p15;
        this.tvCheckUpgrade = p16;
        this.tvClearCache = p17;
        this.tvCompany = p18;
        this.tvContactUs = p19;
        this.tvDatasetManage = p20;
        this.tvDeviceInfo = p21;
        this.tvDigitalPerson = p22;
        this.tvFloatWindow = p23;
        this.tvHBXBindInfo = p24;
        this.tvLiveDigitalPerson = p25;
        this.tvLivePreCount = p26;
        this.tvLiveStopCount = p27;
        this.tvMineDYRoomLinkLabel = p28;
        this.tvMineDYRoomLinkValue = p29;
        this.tvMineLive = p30;
        this.tvPushType = p31;
        this.tvPushTypeValue = p32;
        this.tvSettings = p33;
        this.tvUploadLog = p34;
        this.tvUseMicRecordTransverter = p35;
        this.tvUserName = p36;
        this.tvUserPhone = p37;
        this.tvVersion = p38;
        return;
    }

    public static com.yunke.home.databinding.FragmentMainMineBinding bind(android.view.View p42)
    {
        int v1_0 = com.yunke.home.R$id.iv_mine_photo;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.ivUserHeader;
            com.android.lib.base.widget.CircleImageView v6_1 = ((com.android.lib.base.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.layoutLivePre;
                androidx.appcompat.widget.LinearLayoutCompat v7_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.layoutLiveStop;
                    androidx.appcompat.widget.LinearLayoutCompat v8_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.layoutLiveTaskInfo;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.layoutRoomLink;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.layoutSettings;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.rowFloatWindow;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.switchBackOldVersion;
                                        com.kyleduo.switchbutton.SwitchButton v14_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.home.R$id.switchFloatWindow;
                                            com.kyleduo.switchbutton.SwitchButton v15_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.switchUseMicRecordTransverter;
                                                com.kyleduo.switchbutton.SwitchButton v16_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvBackOldVersion;
                                                    androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvCacheSize;
                                                        androidx.appcompat.widget.AppCompatTextView v18_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvCheckUpgrade;
                                                            androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvClearCache;
                                                                androidx.appcompat.widget.AppCompatTextView v20_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                if (v20_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvCompany;
                                                                    androidx.appcompat.widget.AppCompatTextView v21_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                    if (v21_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvContactUs;
                                                                        androidx.appcompat.widget.AppCompatTextView v22_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                        if (v22_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tvDatasetManage;
                                                                            androidx.appcompat.widget.AppCompatTextView v23_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                            if (v23_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tvDeviceInfo;
                                                                                androidx.appcompat.widget.AppCompatTextView v24_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                if (v24_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tvDigitalPerson;
                                                                                    androidx.appcompat.widget.AppCompatTextView v25_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                    if (v25_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tvFloatWindow;
                                                                                        androidx.appcompat.widget.AppCompatTextView v26_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                        if (v26_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tvHBXBindInfo;
                                                                                            androidx.appcompat.widget.AppCompatTextView v27_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                            if (v27_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tv_live_digital_person;
                                                                                                androidx.appcompat.widget.AppCompatTextView v28_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                if (v28_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tvLivePreCount;
                                                                                                    androidx.appcompat.widget.AppCompatTextView v29_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                    if (v29_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.tvLiveStopCount;
                                                                                                        androidx.appcompat.widget.AppCompatTextView v30_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                        if (v30_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.tvMineDYRoomLinkLabel;
                                                                                                            androidx.appcompat.widget.AppCompatTextView v31_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                            if (v31_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tvMineDYRoomLinkValue;
                                                                                                                androidx.appcompat.widget.AppCompatTextView v32_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                if (v32_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.tvMineLive;
                                                                                                                    androidx.appcompat.widget.AppCompatTextView v33_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                    if (v33_1 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.tvPushType;
                                                                                                                        androidx.appcompat.widget.AppCompatTextView v34_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                        if (v34_1 != null) {
                                                                                                                            v1_0 = com.yunke.home.R$id.tvPushTypeValue;
                                                                                                                            androidx.appcompat.widget.AppCompatTextView v35_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                            if (v35_1 != null) {
                                                                                                                                v1_0 = com.yunke.home.R$id.tvSettings;
                                                                                                                                androidx.appcompat.widget.AppCompatTextView v36_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                                if (v36_1 != null) {
                                                                                                                                    v1_0 = com.yunke.home.R$id.tvUploadLog;
                                                                                                                                    androidx.appcompat.widget.AppCompatTextView v37_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                                    if (v37_1 != null) {
                                                                                                                                        v1_0 = com.yunke.home.R$id.tvUseMicRecordTransverter;
                                                                                                                                        androidx.appcompat.widget.AppCompatTextView v38_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                                        if (v38_1 != null) {
                                                                                                                                            v1_0 = com.yunke.home.R$id.tvUserName;
                                                                                                                                            androidx.appcompat.widget.AppCompatTextView v39_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                                            if (v39_1 != null) {
                                                                                                                                                v1_0 = com.yunke.home.R$id.tvUserPhone;
                                                                                                                                                androidx.appcompat.widget.AppCompatTextView v40_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                                                if (v40_1 != null) {
                                                                                                                                                    v1_0 = com.yunke.home.R$id.tv_version;
                                                                                                                                                    android.widget.TextView v41_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p42, v1_0));
                                                                                                                                                    if (v41_1 != null) {
                                                                                                                                                        return new com.yunke.home.databinding.FragmentMainMineBinding(((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) p42), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) p42), v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p42.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentMainMineBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentMainMineBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentMainMineBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentMainMineBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_main_mine, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentMainMineBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout getRoot()
    {
        return this.rootView;
    }
}
