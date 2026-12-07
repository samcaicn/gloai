package com.yunke.helper.ui.databinding;
public final class ActivityAddWindowNotificationReplyGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.RadioButton allRadio;
    public final android.widget.TextView btn;
    public final androidx.constraintlayout.widget.ConstraintLayout clAddMessage;
    public final androidx.constraintlayout.widget.ConstraintLayout clDefTime;
    public final androidx.constraintlayout.widget.ConstraintLayout clDelayTime;
    public final androidx.constraintlayout.widget.ConstraintLayout clKey;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clMessage;
    public final androidx.constraintlayout.widget.ConstraintLayout clName;
    public final androidx.constraintlayout.widget.ConstraintLayout clSuffix;
    public final android.widget.EditText editGroupName;
    public final android.widget.EditText editStartIndexCount;
    public final android.widget.EditText editSuffix;
    public final com.zhy.view.flowlayout.TagFlowLayout glLable;
    public final android.widget.ImageView ivDateMessage;
    public final android.widget.ImageView ivDelayMessage;
    public final android.widget.ImageView ivEdit;
    public final android.widget.ImageView ivKey;
    public final android.widget.ImageView ivMessage;
    public final android.widget.ImageView ivSuffixTitle;
    public final android.widget.RadioButton labelRadio;
    public final com.yunke.view.OnlyScrollableScrollView onlyScrollView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.recyclerview.widget.RecyclerView rvAccurate;
    public final androidx.recyclerview.widget.RecyclerView rvFuzz;
    public final com.lihang.ShadowLayout slAllLabel;
    public final com.lihang.ShadowLayout slWcLabel;
    public final com.kyleduo.switchbutton.SwitchButton switchSuffix;
    public final android.view.View timeLine;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvAddCount;
    public final android.widget.TextView tvAddLeft;
    public final android.widget.TextView tvDateMessage;
    public final android.widget.TextView tvDelayMessage;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvFuzzyWords;
    public final android.widget.TextView tvKeyTitle;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvLabelTitle;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvMessageTitle;
    public final android.widget.TextView tvPreciseWords;
    public final android.widget.TextView tvStartIndexLeft;
    public final android.widget.TextView tvStartIndexRight;
    public final android.widget.TextView tvStartIndexSetting;
    public final android.widget.TextView tvStartTime;
    public final android.widget.TextView tvSuffixTitle;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;
    public final android.view.View viewLine4;

    private ActivityAddWindowNotificationReplyGroupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.RadioButton p2, android.widget.TextView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, androidx.constraintlayout.widget.ConstraintLayout p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.constraintlayout.widget.ConstraintLayout p10, androidx.constraintlayout.widget.ConstraintLayout p11, android.widget.EditText p12, android.widget.EditText p13, android.widget.EditText p14, com.zhy.view.flowlayout.TagFlowLayout p15, android.widget.ImageView p16, android.widget.ImageView p17, android.widget.ImageView p18, android.widget.ImageView p19, android.widget.ImageView p20, android.widget.ImageView p21, android.widget.RadioButton p22, com.yunke.view.OnlyScrollableScrollView p23, androidx.recyclerview.widget.RecyclerView p24, androidx.recyclerview.widget.RecyclerView p25, androidx.recyclerview.widget.RecyclerView p26, com.lihang.ShadowLayout p27, com.lihang.ShadowLayout p28, com.kyleduo.switchbutton.SwitchButton p29, android.view.View p30, com.yunke.view.TitlebarUI p31, android.widget.TextView p32, android.widget.TextView p33, android.widget.TextView p34, android.widget.TextView p35, android.widget.TextView p36, android.widget.TextView p37, android.widget.TextView p38, android.widget.TextView p39, android.widget.TextView p40, android.widget.TextView p41, android.widget.TextView p42, android.widget.TextView p43, android.widget.TextView p44, android.widget.TextView p45, android.widget.TextView p46, android.widget.TextView p47, android.widget.TextView p48, android.view.View p49, android.view.View p50, android.view.View p51)
    {
        this.rootView = p1;
        this.allRadio = p2;
        this.btn = p3;
        this.clAddMessage = p4;
        this.clDefTime = p5;
        this.clDelayTime = p6;
        this.clKey = p7;
        this.clLabel = p8;
        this.clMessage = p9;
        this.clName = p10;
        this.clSuffix = p11;
        this.editGroupName = p12;
        this.editStartIndexCount = p13;
        this.editSuffix = p14;
        this.glLable = p15;
        this.ivDateMessage = p16;
        this.ivDelayMessage = p17;
        this.ivEdit = p18;
        this.ivKey = p19;
        this.ivMessage = p20;
        this.ivSuffixTitle = p21;
        this.labelRadio = p22;
        this.onlyScrollView = p23;
        this.rv = p24;
        this.rvAccurate = p25;
        this.rvFuzz = p26;
        this.slAllLabel = p27;
        this.slWcLabel = p28;
        this.switchSuffix = p29;
        this.timeLine = p30;
        this.titleBar = p31;
        this.tvAddCount = p32;
        this.tvAddLeft = p33;
        this.tvDateMessage = p34;
        this.tvDelayMessage = p35;
        this.tvEndTime = p36;
        this.tvFuzzyWords = p37;
        this.tvKeyTitle = p38;
        this.tvLabel = p39;
        this.tvLabelTitle = p40;
        this.tvMessage = p41;
        this.tvMessageTitle = p42;
        this.tvPreciseWords = p43;
        this.tvStartIndexLeft = p44;
        this.tvStartIndexRight = p45;
        this.tvStartIndexSetting = p46;
        this.tvStartTime = p47;
        this.tvSuffixTitle = p48;
        this.viewLine = p49;
        this.viewLine2 = p50;
        this.viewLine4 = p51;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding bind(android.view.View p55)
    {
        int v1_0 = 2131361905;
        android.widget.RadioButton v5_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131361905));
        if (v5_1 != null) {
            v1_0 = 2131361952;
            android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131361952));
            if (v6_1 != null) {
                v1_0 = 2131362217;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362217));
                if (v7_1 != null) {
                    v1_0 = 2131362346;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362346));
                    if (v8_1 != null) {
                        v1_0 = 2131362347;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362347));
                        if (v9_1 != null) {
                            v1_0 = 2131362440;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362440));
                            if (v10_1 != null) {
                                v1_0 = 2131362451;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362451));
                                if (v11_1 != null) {
                                    v1_0 = 2131362486;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362486));
                                    if (v12_1 != null) {
                                        v1_0 = 2131362507;
                                        androidx.constraintlayout.widget.ConstraintLayout v13_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362507));
                                        if (v13_1 != null) {
                                            v1_0 = 2131362651;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362651));
                                            if (v14_1 != null) {
                                                v1_0 = 2131362970;
                                                android.widget.EditText v15_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362970));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131362992;
                                                    android.widget.EditText v16_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362992));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131362994;
                                                        android.widget.EditText v17_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131362994));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131363245;
                                                            com.zhy.view.flowlayout.TagFlowLayout v18_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131363245));
                                                            if (v18_1 != null) {
                                                                v1_0 = 2131363530;
                                                                android.widget.ImageView v19_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131363530));
                                                                if (v19_1 != null) {
                                                                    v1_0 = 2131363533;
                                                                    android.widget.ImageView v20_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131363533));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = 2131363540;
                                                                        android.widget.ImageView v21_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131363540));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = 2131363597;
                                                                            android.widget.ImageView v22_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131363597));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = 2131363636;
                                                                                android.widget.ImageView v23_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131363636));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = 2131363771;
                                                                                    android.widget.ImageView v24_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131363771));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = 2131363866;
                                                                                        android.widget.RadioButton v25_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131363866));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = 2131364202;
                                                                                            com.yunke.view.OnlyScrollableScrollView v26_1 = ((com.yunke.view.OnlyScrollableScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364202));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = 2131364389;
                                                                                                androidx.recyclerview.widget.RecyclerView v27_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364389));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = 2131364390;
                                                                                                    androidx.recyclerview.widget.RecyclerView v28_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364390));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = 2131364405;
                                                                                                        androidx.recyclerview.widget.RecyclerView v29_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364405));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = 2131364577;
                                                                                                            com.lihang.ShadowLayout v30_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364577));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = 2131364660;
                                                                                                                com.lihang.ShadowLayout v31_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364660));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = 2131364787;
                                                                                                                    com.kyleduo.switchbutton.SwitchButton v32_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364787));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = 2131364875;
                                                                                                                        android.view.View v33 = androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364875);
                                                                                                                        if (v33 != null) {
                                                                                                                            v1_0 = 2131364887;
                                                                                                                            com.yunke.view.TitlebarUI v34_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364887));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = 2131364972;
                                                                                                                                android.widget.TextView v35_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364972));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = 2131364986;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131364986));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = 2131365268;
                                                                                                                                        android.widget.TextView v37_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365268));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = 2131365275;
                                                                                                                                            android.widget.TextView v38_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365275));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = 2131365308;
                                                                                                                                                android.widget.TextView v39_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365308));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    v1_0 = 2131365362;
                                                                                                                                                    android.widget.TextView v40_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365362));
                                                                                                                                                    if (v40_1 != null) {
                                                                                                                                                        v1_0 = 2131365441;
                                                                                                                                                        android.widget.TextView v41_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365441));
                                                                                                                                                        if (v41_1 != null) {
                                                                                                                                                            v1_0 = 2131365446;
                                                                                                                                                            android.widget.TextView v42_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365446));
                                                                                                                                                            if (v42_1 != null) {
                                                                                                                                                                v1_0 = 2131365456;
                                                                                                                                                                android.widget.TextView v43_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365456));
                                                                                                                                                                if (v43_1 != null) {
                                                                                                                                                                    v1_0 = 2131365517;
                                                                                                                                                                    android.widget.TextView v44_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365517));
                                                                                                                                                                    if (v44_1 != null) {
                                                                                                                                                                        v1_0 = 2131365546;
                                                                                                                                                                        android.widget.TextView v45_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365546));
                                                                                                                                                                        if (v45_1 != null) {
                                                                                                                                                                            v1_0 = 2131365704;
                                                                                                                                                                            android.widget.TextView v46_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365704));
                                                                                                                                                                            if (v46_1 != null) {
                                                                                                                                                                                v1_0 = 2131365930;
                                                                                                                                                                                android.widget.TextView v47_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365930));
                                                                                                                                                                                if (v47_1 != null) {
                                                                                                                                                                                    v1_0 = 2131365931;
                                                                                                                                                                                    android.widget.TextView v48_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365931));
                                                                                                                                                                                    if (v48_1 != null) {
                                                                                                                                                                                        v1_0 = 2131365932;
                                                                                                                                                                                        android.widget.TextView v49_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365932));
                                                                                                                                                                                        if (v49_1 != null) {
                                                                                                                                                                                            v1_0 = 2131365935;
                                                                                                                                                                                            android.widget.TextView v50_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365935));
                                                                                                                                                                                            if (v50_1 != null) {
                                                                                                                                                                                                v1_0 = 2131365948;
                                                                                                                                                                                                android.widget.TextView v51_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131365948));
                                                                                                                                                                                                if (v51_1 != null) {
                                                                                                                                                                                                    v1_0 = 2131366316;
                                                                                                                                                                                                    android.view.View v52 = androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131366316);
                                                                                                                                                                                                    if (v52 != null) {
                                                                                                                                                                                                        v1_0 = 2131366324;
                                                                                                                                                                                                        android.view.View v53 = androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131366324);
                                                                                                                                                                                                        if (v53 != null) {
                                                                                                                                                                                                            v1_0 = 2131366326;
                                                                                                                                                                                                            android.view.View v54 = androidx.viewbinding.ViewBindings.findChildViewById(p55, 2131366326);
                                                                                                                                                                                                            if (v54 != null) {
                                                                                                                                                                                                                return new com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p55), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v45_1, v46_1, v47_1, v48_1, v49_1, v50_1, v51_1, v52, v53, v54);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p55.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding v2_1 = p2.inflate(2131558459, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding.bind(v2_1);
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
