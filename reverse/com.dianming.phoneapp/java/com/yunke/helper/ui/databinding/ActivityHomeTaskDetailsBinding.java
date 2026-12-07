package com.yunke.helper.ui.databinding;
public final class ActivityHomeTaskDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clContent;
    public final androidx.constraintlayout.widget.ConstraintLayout clEmpty;
    public final androidx.constraintlayout.widget.ConstraintLayout clTaskInfo;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitleLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout clTkTask;
    public final androidx.constraintlayout.widget.Group groupSl;
    public final android.widget.ImageView ivBackground;
    public final android.widget.ImageView ivImage;
    public final android.widget.ImageView ivTask;
    public final com.google.android.material.progressindicator.LinearProgressIndicator linearProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.ScrollView scrollView;
    public final com.lihang.ShadowLayout slAdd;
    public final com.lihang.ShadowLayout slBtn;
    public final com.lihang.ShadowLayout slLine;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddText;
    public final android.widget.TextView tvButtonTaskName;
    public final android.widget.TextView tvButtonTaskNameL;
    public final android.widget.TextView tvCondition;
    public final android.widget.TextView tvDetailsTitle;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvEndTimeL;
    public final android.widget.TextView tvExecuteRemark;
    public final android.widget.TextView tvHistory;
    public final android.widget.TextView tvPromotionType;
    public final android.widget.TextView tvPromotionTypeL;
    public final android.widget.TextView tvPush;
    public final android.widget.TextView tvPushL;
    public final android.widget.TextView tvPushTime;
    public final android.widget.TextView tvPushTimeL;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvStatusType;
    public final android.widget.TextView tvTaskConditionL;
    public final android.widget.TextView tvTaskInfo;
    public final android.widget.TextView tvTaskName;
    public final android.widget.TextView tvTaskTypeL;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvTkEndTime;
    public final android.widget.TextView tvTkEndTimeL;
    public final android.widget.TextView tvTkPush;
    public final android.widget.TextView tvTkPushL;
    public final android.widget.TextView tvTkPushTime;
    public final android.widget.TextView tvTkPushTimeL;
    public final android.widget.TextView tvTkScope;
    public final android.widget.TextView tvTkScopeL;
    public final android.widget.TextView tvTkTitle;
    public final android.widget.TextView tvTkType;
    public final android.widget.TextView tvTkTypeL;
    public final android.widget.TextView tvType;
    public final android.widget.TextView tvTypeL;

    private ActivityHomeTaskDetailsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.Group p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, com.google.android.material.progressindicator.LinearProgressIndicator p11, androidx.recyclerview.widget.RecyclerView p12, android.widget.ScrollView p13, com.lihang.ShadowLayout p14, com.lihang.ShadowLayout p15, com.lihang.ShadowLayout p16, com.hjq.bar.TitleBar p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.TextView p29, android.widget.TextView p30, android.widget.TextView p31, android.widget.TextView p32, android.widget.TextView p33, android.widget.TextView p34, android.widget.TextView p35, android.widget.TextView p36, android.widget.TextView p37, android.widget.TextView p38, android.widget.TextView p39, android.widget.TextView p40, android.widget.TextView p41, android.widget.TextView p42, android.widget.TextView p43, android.widget.TextView p44, android.widget.TextView p45, android.widget.TextView p46, android.widget.TextView p47, android.widget.TextView p48, android.widget.TextView p49, android.widget.TextView p50, android.widget.TextView p51, android.widget.TextView p52)
    {
        this.rootView = p1;
        this.clContent = p2;
        this.clEmpty = p3;
        this.clTaskInfo = p4;
        this.clTitleLayout = p5;
        this.clTkTask = p6;
        this.groupSl = p7;
        this.ivBackground = p8;
        this.ivImage = p9;
        this.ivTask = p10;
        this.linearProgress = p11;
        this.rv = p12;
        this.scrollView = p13;
        this.slAdd = p14;
        this.slBtn = p15;
        this.slLine = p16;
        this.titleBar = p17;
        this.tvAddText = p18;
        this.tvButtonTaskName = p19;
        this.tvButtonTaskNameL = p20;
        this.tvCondition = p21;
        this.tvDetailsTitle = p22;
        this.tvEndTime = p23;
        this.tvEndTimeL = p24;
        this.tvExecuteRemark = p25;
        this.tvHistory = p26;
        this.tvPromotionType = p27;
        this.tvPromotionTypeL = p28;
        this.tvPush = p29;
        this.tvPushL = p30;
        this.tvPushTime = p31;
        this.tvPushTimeL = p32;
        this.tvStatus = p33;
        this.tvStatusType = p34;
        this.tvTaskConditionL = p35;
        this.tvTaskInfo = p36;
        this.tvTaskName = p37;
        this.tvTaskTypeL = p38;
        this.tvTitle = p39;
        this.tvTkEndTime = p40;
        this.tvTkEndTimeL = p41;
        this.tvTkPush = p42;
        this.tvTkPushL = p43;
        this.tvTkPushTime = p44;
        this.tvTkPushTimeL = p45;
        this.tvTkScope = p46;
        this.tvTkScopeL = p47;
        this.tvTkTitle = p48;
        this.tvTkType = p49;
        this.tvTkTypeL = p50;
        this.tvType = p51;
        this.tvTypeL = p52;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding bind(android.view.View p56)
    {
        int v1_0 = 2131362326;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131362326));
        if (v5_1 != null) {
            v1_0 = 2131362369;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131362369));
            if (v6_1 != null) {
                v1_0 = 2131362670;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131362670));
                if (v7_1 != null) {
                    v1_0 = 2131362705;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131362705));
                    if (v8_1 != null) {
                        v1_0 = 2131362708;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131362708));
                        if (v9_1 != null) {
                            v1_0 = 2131363300;
                            androidx.constraintlayout.widget.Group v10_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131363300));
                            if (v10_1 != null) {
                                v1_0 = 2131363455;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131363455));
                                if (v11_1 != null) {
                                    v1_0 = 2131363584;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131363584));
                                    if (v12_1 != null) {
                                        v1_0 = 2131363779;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131363779));
                                        if (v13_1 != null) {
                                            v1_0 = 2131363920;
                                            com.google.android.material.progressindicator.LinearProgressIndicator v14_1 = ((com.google.android.material.progressindicator.LinearProgressIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131363920));
                                            if (v14_1 != null) {
                                                v1_0 = 2131364389;
                                                androidx.recyclerview.widget.RecyclerView v15_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131364389));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131364510;
                                                    android.widget.ScrollView v16_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131364510));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131364566;
                                                        com.lihang.ShadowLayout v17_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131364566));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131364582;
                                                            com.lihang.ShadowLayout v18_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131364582));
                                                            if (v18_1 != null) {
                                                                v1_0 = 2131364614;
                                                                com.lihang.ShadowLayout v19_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131364614));
                                                                if (v19_1 != null) {
                                                                    v1_0 = 2131364887;
                                                                    com.hjq.bar.TitleBar v20_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131364887));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = 2131364999;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131364999));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = 2131365107;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365107));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = 2131365108;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365108));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = 2131365198;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365198));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = 2131365284;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365284));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = 2131365308;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365308));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = 2131365309;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365309));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = 2131365323;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365323));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = 2131365402;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365402));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = 2131365723;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365723));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = 2131365724;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365724));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = 2131365728;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365728));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = 2131365729;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365729));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = 2131365731;
                                                                                                                            android.widget.TextView v34_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365731));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = 2131365732;
                                                                                                                                android.widget.TextView v35_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365732));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = 2131365944;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365944));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = 2131365946;
                                                                                                                                        android.widget.TextView v37_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365946));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = 2131365972;
                                                                                                                                            android.widget.TextView v38_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365972));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = 2131365978;
                                                                                                                                                android.widget.TextView v39_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365978));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    v1_0 = 2131365981;
                                                                                                                                                    android.widget.TextView v40_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365981));
                                                                                                                                                    if (v40_1 != null) {
                                                                                                                                                        v1_0 = 2131365989;
                                                                                                                                                        android.widget.TextView v41_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131365989));
                                                                                                                                                        if (v41_1 != null) {
                                                                                                                                                            v1_0 = 2131366050;
                                                                                                                                                            android.widget.TextView v42_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366050));
                                                                                                                                                            if (v42_1 != null) {
                                                                                                                                                                v1_0 = 2131366058;
                                                                                                                                                                android.widget.TextView v43_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366058));
                                                                                                                                                                if (v43_1 != null) {
                                                                                                                                                                    v1_0 = 2131366059;
                                                                                                                                                                    android.widget.TextView v44_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366059));
                                                                                                                                                                    if (v44_1 != null) {
                                                                                                                                                                        v1_0 = 2131366060;
                                                                                                                                                                        android.widget.TextView v45_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366060));
                                                                                                                                                                        if (v45_1 != null) {
                                                                                                                                                                            v1_0 = 2131366061;
                                                                                                                                                                            android.widget.TextView v46_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366061));
                                                                                                                                                                            if (v46_1 != null) {
                                                                                                                                                                                v1_0 = 2131366062;
                                                                                                                                                                                android.widget.TextView v47_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366062));
                                                                                                                                                                                if (v47_1 != null) {
                                                                                                                                                                                    v1_0 = 2131366063;
                                                                                                                                                                                    android.widget.TextView v48_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366063));
                                                                                                                                                                                    if (v48_1 != null) {
                                                                                                                                                                                        v1_0 = 2131366064;
                                                                                                                                                                                        android.widget.TextView v49_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366064));
                                                                                                                                                                                        if (v49_1 != null) {
                                                                                                                                                                                            v1_0 = 2131366065;
                                                                                                                                                                                            android.widget.TextView v50_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366065));
                                                                                                                                                                                            if (v50_1 != null) {
                                                                                                                                                                                                v1_0 = 2131366066;
                                                                                                                                                                                                android.widget.TextView v51_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366066));
                                                                                                                                                                                                if (v51_1 != null) {
                                                                                                                                                                                                    v1_0 = 2131366067;
                                                                                                                                                                                                    android.widget.TextView v52_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366067));
                                                                                                                                                                                                    if (v52_1 != null) {
                                                                                                                                                                                                        v1_0 = 2131366068;
                                                                                                                                                                                                        android.widget.TextView v53_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366068));
                                                                                                                                                                                                        if (v53_1 != null) {
                                                                                                                                                                                                            v1_0 = 2131366093;
                                                                                                                                                                                                            android.widget.TextView v54_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366093));
                                                                                                                                                                                                            if (v54_1 != null) {
                                                                                                                                                                                                                v1_0 = 2131366099;
                                                                                                                                                                                                                android.widget.TextView v55_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p56, 2131366099));
                                                                                                                                                                                                                if (v55_1 != null) {
                                                                                                                                                                                                                    return new com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p56), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v45_1, v46_1, v47_1, v48_1, v49_1, v50_1, v51_1, v52_1, v53_1, v54_1, v55_1);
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
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p56.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v2_1 = p2.inflate(2131558574, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding.bind(v2_1);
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
