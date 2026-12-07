package com.yunke.auxiliary.databinding;
public final class ActivityAssistanceSettingsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibBack;
    public final android.widget.LinearLayout layoutAiRealtime;
    public final android.widget.LinearLayout layoutAutoSummary;
    public final android.widget.LinearLayout layoutExitPoints;
    public final android.widget.LinearLayout layoutKeywordHighlight;
    public final android.widget.LinearLayout layoutReplyRefine;
    private final android.widget.LinearLayout rootView;
    public final com.kyleduo.switchbutton.SwitchButton switchAiRealtime;
    public final com.kyleduo.switchbutton.SwitchButton switchAutoSummary;
    public final com.kyleduo.switchbutton.SwitchButton switchKeywordHighlight;
    public final android.widget.TextView tvExitPointsDesc;
    public final android.widget.TextView tvExitPointsEdit;
    public final android.widget.TextView tvReplyRefineDesc;
    public final android.widget.TextView tvReplyRefineEdit;
    public final android.widget.TextView tvResetDefault;
    public final android.widget.TextView tvSavePlan;
    public final android.widget.TextView tvTitle;

    private ActivityAssistanceSettingsBinding(android.widget.LinearLayout p1, android.widget.ImageButton p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, com.kyleduo.switchbutton.SwitchButton p8, com.kyleduo.switchbutton.SwitchButton p9, com.kyleduo.switchbutton.SwitchButton p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17)
    {
        this.rootView = p1;
        this.ibBack = p2;
        this.layoutAiRealtime = p3;
        this.layoutAutoSummary = p4;
        this.layoutExitPoints = p5;
        this.layoutKeywordHighlight = p6;
        this.layoutReplyRefine = p7;
        this.switchAiRealtime = p8;
        this.switchAutoSummary = p9;
        this.switchKeywordHighlight = p10;
        this.tvExitPointsDesc = p11;
        this.tvExitPointsEdit = p12;
        this.tvReplyRefineDesc = p13;
        this.tvReplyRefineEdit = p14;
        this.tvResetDefault = p15;
        this.tvSavePlan = p16;
        this.tvTitle = p17;
        return;
    }

    public static com.yunke.auxiliary.databinding.ActivityAssistanceSettingsBinding bind(android.view.View p21)
    {
        int v1_0 = com.yunke.auxiliary.R$id.ibBack;
        android.widget.ImageButton v5_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.auxiliary.R$id.layoutAiRealtime;
            android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.auxiliary.R$id.layoutAutoSummary;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.auxiliary.R$id.layoutExitPoints;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.auxiliary.R$id.layoutKeywordHighlight;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.auxiliary.R$id.layoutReplyRefine;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.auxiliary.R$id.switch_ai_realtime;
                                com.kyleduo.switchbutton.SwitchButton v11_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.auxiliary.R$id.switchAutoSummary;
                                    com.kyleduo.switchbutton.SwitchButton v12_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.auxiliary.R$id.switchKeywordHighlight;
                                        com.kyleduo.switchbutton.SwitchButton v13_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.auxiliary.R$id.tvExitPointsDesc;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.auxiliary.R$id.tvExitPointsEdit;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.auxiliary.R$id.tvReplyRefineDesc;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.auxiliary.R$id.tvReplyRefineEdit;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.auxiliary.R$id.tvResetDefault;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.auxiliary.R$id.tvSavePlan;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.auxiliary.R$id.tvTitle;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                    if (v20_1 != null) {
                                                                        return new com.yunke.auxiliary.databinding.ActivityAssistanceSettingsBinding(((android.widget.LinearLayout) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p21.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.auxiliary.databinding.ActivityAssistanceSettingsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.ActivityAssistanceSettingsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.ActivityAssistanceSettingsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.ActivityAssistanceSettingsBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.activity_assistance_settings, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.ActivityAssistanceSettingsBinding.bind(v2_1);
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
